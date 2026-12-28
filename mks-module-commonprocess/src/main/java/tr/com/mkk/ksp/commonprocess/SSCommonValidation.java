package tr.com.mkk.ksp.commonprocess;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COMM_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_DATA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_PHONE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_USED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CURR_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DISTRICT_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INVESTOR_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MAHSUP_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_FOR_APPROVE_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_FOR_ENTRY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_DEF_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_DELETE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_INSERT_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECTOR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECTOR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECTOR_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_SECTOR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_SECTOR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACCOUNT_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_APPROVE_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BANK_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BANK_OBJ_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CITY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CITY_OBJ_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CITY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COMM_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COMM_TYPE_OBJ_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COMM_TYPE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COUNTRY;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COUNTRY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COUNTRY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COUNTY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COUNTY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_COUNTY_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CURRENCY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_CURR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_DEPARTMENT_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ENDEKS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ENDEKS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ENTRY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_FIRST_STORAGE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GROUP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GROUP_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INSTITUTION;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_INST_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PERIOD;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PHONE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PORTFOLIO_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SECTOR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SECT_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_CLASS_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SEC_TYPE_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SOURCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_GROUP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_SECTOR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SUB_SECTOR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TAX_OFFICE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TAX_OFFICE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_TAX_OFF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_XMARKET_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_XMARKET_OID;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.hazelcast.internal.util.StringUtil;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFuncRelation;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.account.orm.AccountClass;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.DistrictPostPrices;
import tr.com.mkk.ksp.account.orm.NewAccountNotif;
import tr.com.mkk.ksp.account.orm.TaxOffice;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ExchangeRate;
import tr.com.mkk.ksp.common.process.orm.CpProcessEntry;
import tr.com.mkk.ksp.commonprocess.internal.CommonProcessUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.MsgFunctionModel;
import tr.com.mkk.ksp.ecommodity.orm.ECCommClass;
import tr.com.mkk.ksp.ecommodity.orm.ECCommGroup;
import tr.com.mkk.ksp.ecommodity.orm.ECCommStorageDate;
import tr.com.mkk.ksp.ecommodity.orm.ECCommSubGroup;
import tr.com.mkk.ksp.ecommodity.orm.ECCommodityType;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.member.orm.Bank;
import tr.com.mkk.ksp.member.orm.MbrPortfolio;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;
import tr.com.mkk.ksp.notification.orm.NotifExemption;
import tr.com.mkk.ksp.securities.orm.IsinEndeks;
import tr.com.mkk.ksp.securities.orm.Mic;
import tr.com.mkk.ksp.securities.orm.MicEndeks;
import tr.com.mkk.ksp.securities.orm.SecClasses;
import tr.com.mkk.ksp.securities.orm.SecType;
import tr.com.mkk.ksp.securities.orm.Xmarket;

@Component(name = MksComponent.CommonProcess)
public class SSCommonValidation implements ErrorConstants {

	private static final String HINT_ACCSINMBR_CSDACCID = "HINT_ACCSINMBR_CSDACCID";
	private static final String LOWER_REGEX  = "[a-z]";

	
	private static final String GUNCELLEMEK_ISTENEN_SEKTOR_KODU   = "Güncellenmek istenen sektör kodu tanımlı olmalıdır.";
	private static final String SILINMEK_ISTENEN_ALT_SEKTOR_KODU  = "Silinmek istenen alt sektör kodu diğer listelerde kullanılmamış olmalıdır.";
	private static final String ULKE_KODU_TANIMLI_OLMALIDIR       = "Ülke kodu tanımlı olmalıdır";
	private static final String PARA_BIRIM_KODU_SISTEMDE          = "Para birimi kodu sistemde diğer listelerde kullanılmamış olmalıdır";
	private static final String KIYMET_TURU_BAKIYE_LIMIT          = "Kıymet Türü + bakiye limiti'ne ait KIYMET TÜRÜ_BAKİYE LİMİTİ tablosunda kayıt olmalıdır.";
	private static final String SILMEK_ISTENEN_VERDI_DAIRESI      = "Silinmek istenen vergi dairesi kodu diğer listelerde kullanılmamış olmamalıdır.";
	private static final String MEMBER_MBRID                      = "member$mbrId";
	private static final String BRANCH_CODE                       = "branchCode";
	private static final String PROTFOLIO_DESC                    = "portfolioDesc";
	private static final String ACC_CLASS_DESC                    = "accClassDesc";
	private static final String BANK_CODE                         = "bankCode";
	private static final String BANK_NAME                         = "bankName";
	private static final String CURRENCY_DATE                     = "currencyDate";
	private static final String CLASS_CODE                        = "classCode";
	private static final String CLASS_DESC                        = "classDesc";
	private static final String SUB_GROUP_CODE                    = "subGroupCode";
	private static final String SUB_GROUP_DESC                    = "subGroupDesc";
	private static final String GROUP_CODE                        = "groupCode";
	private static final String GROUP_DESC                        = "groupDesc";
	
	
	@MksService(serviceName = MksServiceEnum.SS10_VALIDATION_SERVICE)
	public static SP validateSS10(SP spin) throws KSPException {
		
		try {
			String opType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String sectorCode = spin.getAsString(PARAM_KEY_SECTOR_CODE);
			String sectorDesc = spin.getAsString(PARAM_KEY_SECTOR_DESC);
			String sectorOid = spin.getAsStringNotFound(PARAM_KEY_OBJID);

			Session session = HibernateUtil.getSession();
			Query<?> query ;
			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Sektör kodu tanımlı olmamalıdır.
				session = HibernateUtil.getSession();
				 query = session.createQuery("select sect from Sector sect where sect.sectorCode = :sectorCode");
				query.setParameter(QUERY_PARAM_SECTOR_CODE, sectorCode);
				
				if (!query.list().isEmpty())
					throw new KSPException(TM209_errorCode, "Eklenmek istenen Sektör Kodu tanımlı olmamalıdır.");

				// Sektör kodu açıklaması başka bir Sektör kodu açıklaması ile aynı olmamalıdır.
				query = session.createQuery("select sect from Sector sect where sect.sectorDesc = :sectDesc");
				query.setParameter(QUERY_PARAM_SECT_DESC, sectorDesc);
			
				if (!query.list().isEmpty())
					throw new KSPException(TM210_errorCode, "Eklenmek istenen Sektör Kodu Açıklaması tanımlı olmamalıdır.");
			}
			else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Güncellenmek istenen sektör kodu tanımlı olmalıdır.
				query = session.createQuery("select sect from Sector sect where sect.objid = :objid");
				query.setParameter(QUERY_PARAM_OBJID, sectorOid);
			 
				if (query.list().isEmpty())
					throw new KSPException(TM211_errorCode, GUNCELLEMEK_ISTENEN_SEKTOR_KODU);

				// Sektör kodu açıklaması başka bir Sektör kodu açıklaması ile aynı olmamalıdır.
				query = session.createQuery("select sect from Sector sect where sect.sectorDesc = :sectDesc and objid <> :objid");
				query.setParameter(QUERY_PARAM_SECT_DESC, sectorDesc);
				query.setParameter(QUERY_PARAM_OBJID, sectorOid);
				 
				if (!query.list().isEmpty())
					throw new KSPException(TM210_errorCode, "Eklenmek istenen Sektör Kodu Açıklaması tanımlı olmamalıdır.");
			}
			else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// Silinmek istenen sektör kodu tanımlı olmalıdır.
				query = session.createQuery("select sect from Sector sect where sect.objid = :objid");
				query.setParameter(QUERY_PARAM_OBJID, sectorOid);
				 
				if (query.list().isEmpty())
					throw new KSPException(TM211_errorCode, "Silinmek istenen sektör kodu tanımlı olmalıdır.");

				// INVESTORS listesi
				Query<?> queryInv = session.createQuery("select inv.sector from Investor inv where inv.sector.objid = :objid ");
				queryInv.setParameter(QUERY_PARAM_OBJID, sectorOid);
				if (!queryInv.list().isEmpty())
					throw new KSPException(TM444_errorCode, "Silinmek  istenen sektör kodu diğer listelerde kullanılmamış olmalıdır.");

				// INVESTORS_UPDATE listesi
				StringBuilder queryInvUpBuilder = new StringBuilder();
				queryInvUpBuilder.append("select invUp.newSector, invUp.oldSector ");
				queryInvUpBuilder.append("  from InvestorUpdate invUp, Sector sect ");
				queryInvUpBuilder.append(" where sect.objid = :objid ");
				queryInvUpBuilder.append("   and (invUp.newSector.objid = sect.objid ");
				queryInvUpBuilder.append("    or invUp.oldSector.objid = sect.objid ) ");
				
				Query<?> queryInvUp = session.createQuery(queryInvUpBuilder.toString());
				queryInvUp.setParameter(QUERY_PARAM_OBJID, sectorOid);
				
				if (!queryInvUp.list().isEmpty())
					throw new KSPException(TM444_errorCode, "Silinmek istenen sektör kodu diğer listelerde kullanılmamış olmalıdır. ");

				// MEMBERS listesi
				Query<?> queryMem = session.createQuery("select mem.sector from Member mem where mem.sector.objid = :objid ");
				queryMem.setParameter(QUERY_PARAM_OBJID, sectorOid);
				
				if (!queryMem.list().isEmpty())
					throw new KSPException(TM444_errorCode, "Silinmek istenen sektör kodu diğer listelerde kullanılmamış olmalıdır.");

				// TEMP_INVESTORS listesi
				Query<?> queryTempInv = session.createQuery("select temp_inv.sector from TempInvestor temp_inv where temp_inv.sector.objid = :objid ");
				queryTempInv.setParameter(QUERY_PARAM_OBJID, sectorOid);
				
				if (!queryTempInv.list().isEmpty())
					throw new KSPException(TM444_errorCode, "Silinmek istenen sektör kodu diğer listelerde kullanılmamış olmalıdır.");

				// Sektör koduna bağlı altsektör olmamalıdır.
				Query<?> querySubsec = session.createQuery("select subSect.sector.sectorCode from SubSector as subSect where subSect.sector.objid = :objid ");
				querySubsec.setParameter(QUERY_PARAM_OBJID, sectorOid);
				
				if (!querySubsec.list().isEmpty())
					throw new KSPException(TM212_errorCode, "Silinmek istenen sektöre bağlı alt sektör olmamalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return null;
	}

 
	@MksService(serviceName = MksServiceEnum.SS12_VALIDATION_SERVICE)
	public static SP validateSS12(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String opType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String subSectorCode = spin.getAsString(PARAM_KEY_SUB_SECTOR_CODE);
			String subSectorDesc = spin.getAsString(PARAM_KEY_SUB_SECTOR_DESC);
			String sectorCodeOid = spin.getAsString(PARAM_KEY_SECTOR_OBJID);
			String subSectorObjid = spin.getAsStringNotFound(PARAM_KEY_OBJID);

			Sector sector;
			Query<?> query;
			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				sector = session.get(Sector.class, sectorCodeOid);
				if (sector == null)
					throw new KSPException(TM211_errorCode, GUNCELLEMEK_ISTENEN_SEKTOR_KODU);

				query = session.createQuery("select subsect from SubSector subsect where subsect.subSectorCode = :subSectorCode ");
				query.setParameter(QUERY_PARAM_SUB_SECTOR_CODE, Short.valueOf(subSectorCode));
			 
				if (!query.list().isEmpty())
					throw new KSPException(TM213_errorCode, "Eklenmek istenen Alt Sektör Kodu tanımlı olmamalıdır.");

				// Sektör kodu açıklaması başka bir Sektör kodu açıklaması ile aynı olmamalıdır.
				query = session.createQuery("select sect from SubSector sect where sect.subSectorDesc = :subSectorDesc");
				query.setParameter(QUERY_PARAM_SUB_SECTOR_DESC, subSectorDesc);
			 
				if (!query.list().isEmpty())
					throw new KSPException(TM214_errorCode, "Eklenmek istenen Alt Sektör Kodu Açıklaması tanımlı olmamalıdır.");
			}
			else {
				SubSector currentSubSector = null;
				if (StringUtils.isNotBlank(subSectorObjid))
					currentSubSector = session.get(SubSector.class, subSectorObjid);

				if (currentSubSector == null)
					throw new KSPException(TM215_errorCode, "İşlem yapmak istediğiniz alt sektör kodu tanımlı olmalıdır.");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					sector = session.get(Sector.class, sectorCodeOid);
					if (sector == null)
						throw new KSPException(TM211_errorCode, GUNCELLEMEK_ISTENEN_SEKTOR_KODU);

					// Sektör kodu açıklaması başka bir Sektör kodu açıklaması ile aynı olmamalıdır.
					if (!(currentSubSector.getSubSectorDesc().equals(subSectorDesc))) {
						query = session.createQuery("select sect from SubSector sect where sect.subSectorDesc = :subSectorDesc");
						query.setParameter(QUERY_PARAM_SUB_SECTOR_DESC, subSectorDesc);
						 
						if (!query.list().isEmpty())
							throw new KSPException(TM214_errorCode, "Yeni girilen alt sektör açıklaması başka bir alt sektör kodu açıklaması ile aynı olmamalıdır.");
					}

					Query<?> querySector = session.createQuery("select sect from Sector as sect where sect.sectorCode=:sectorCode");
					querySector.setParameter(QUERY_PARAM_SECTOR_CODE, currentSubSector.getSector().getSectorCode());
				 
					if (querySector.list().isEmpty())
						throw new KSPException(TM211_errorCode, GUNCELLEMEK_ISTENEN_SEKTOR_KODU);
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					// Alt Sektör Kodu diğer listelerde kullanılmamış olmalıdır.
					// INVESTORS listesi
				
					StringBuilder queryInvBuilder = new StringBuilder();
					queryInvBuilder.append("select inv.subSector ");
					queryInvBuilder.append("  from SubSector as subSect,Investor as inv ");
					queryInvBuilder.append(" where subSect.objid=:objid ");
					queryInvBuilder.append("   and inv.subSector=subSect.objid");
					
					Query<?> queryInv = session.createQuery(queryInvBuilder.toString());
					queryInv.setParameter(QUERY_PARAM_OBJID, subSectorObjid);

					if (!queryInv.list().isEmpty())
						throw new KSPException(TM445_errorCode, SILINMEK_ISTENEN_ALT_SEKTOR_KODU);

					// INVESTORS_UPDATE listesi
					StringBuilder queryInvUpBuilder = new StringBuilder();
					queryInvUpBuilder.append("select invUp.newSubSector, invUp.oldSubSector ");
					queryInvUpBuilder.append("  from SubSector as subsect,InvestorUpdate as invUp ");
					queryInvUpBuilder.append(" where subsect.objid=:objid ");
					queryInvUpBuilder.append("   and (invUp.newSubSector=subsect.objid ");
					queryInvUpBuilder.append("    or invUp.oldSubSector=subsect.objid)");
					queryInvUpBuilder.append("");
					
					Query<?> queryInvUp = session.createQuery(queryInvUpBuilder.toString());
					queryInvUp.setParameter(QUERY_PARAM_OBJID, subSectorObjid);
					 
					if (!queryInvUp.list().isEmpty())
						throw new KSPException(TM445_errorCode, SILINMEK_ISTENEN_ALT_SEKTOR_KODU);

					// MEMBERS listesi
					Query<?> queryMem = session.createQuery("select mem.subSector from Member mem where mem.subSector.objid = :objid");
					queryMem.setParameter(QUERY_PARAM_OBJID, subSectorObjid);
				 
					if (!queryMem.list().isEmpty())
						throw new KSPException(TM445_errorCode, SILINMEK_ISTENEN_ALT_SEKTOR_KODU);

					// TEMP_INVESTORS listesi
					Query<?> queryTempInv = session.createQuery("select temp_inv.subSector from TempInvestor temp_inv where temp_inv.subSector.objid = :objid");
					queryTempInv.setParameter(QUERY_PARAM_OBJID, subSectorObjid);
				 
					if (!queryTempInv.list().isEmpty())
						throw new KSPException(TM445_errorCode, SILINMEK_ISTENEN_ALT_SEKTOR_KODU);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS14_VALIDATION_SERVICE)
	public static SP validateSS14(SP spin) throws KSPException {
	 
		try {
			String opType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);

			String countryCode = spin.getAsString(PARAM_KEY_COUNTRY_CODE);
			String countryDesc = spin.getAsString(PARAM_KEY_COUNTRY_DESC);
			String phoneCode = spin.getAsString(PARAM_KEY_COUNTRY_PHONE_CODE);
			String objid = spin.getAsStringNotFound(PARAM_KEY_OBJID);
			String districtOid = spin.getAsStringNotFound(PARAM_KEY_DISTRICT_OBJID);
			Session session = HibernateUtil.getSession();

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				Query<?> query = session.createQuery("select ctry from Country ctry where ctry.countryCode = :countryCode ");
				query.setParameter(QUERY_PARAM_COUNTRY_CODE, countryCode);
				 
				if (!query.list().isEmpty()) {
					throw new KSPException(TM216_errorCode, "Ülke kodu COUNTRIES listesinde tanımlı olmamalıdır.");
				}
				else {
					query = session.createQuery("select ctry from Country ctry where ctry.countryDesc = :countryDesc ");
					query.setParameter(QUERY_PARAM_COUNTRY_DESC, countryDesc);
					 
					if (!query.list().isEmpty())
						throw new KSPException(TM217_errorCode, "Ülke tanımı başka bir ülke kodu tanımı ile aynı olmamalıdır.");

					query = session.createQuery("select ctry from Country ctry where ctry.countryPhoneCode = :phoneCode ");
					query.setParameter(QUERY_PARAM_PHONE_CODE, phoneCode);
					 
					if (!query.list().isEmpty())
						throw new KSPException(ErrorConstants.TM662_errorCode, "Ülke telefon kodu başka bir ülke telefon kodu ile aynı olmamalıdır.");
				}
			}
			else {
				Country ctry = session.get(Country.class, objid);
				if (null == ctry)
					throw new KSPException(TM218_errorCode, "Ülke kodu COUNTRIES listesinde tanımlı olmalıdır.");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {

					Query<?> query;
					if (StringUtils.isNotBlank(districtOid)) {
						DistrictPostPrices dist = session.get(DistrictPostPrices.class, districtOid);
						if (null == dist)
							throw new KSPException("Girdiğiniz bölge kodu tanımlı değildir.");
					}

					if (!ctry.getCountryDesc().trim().equals(countryDesc)) {
						// Ülke kodu açıklaması başka bir Ülke kodu açıklaması ile aynı olmamalıdır.
						query = session.createQuery("select ctry from Country ctry where ctry.countryDesc = :countryDesc ");
						query.setParameter(QUERY_PARAM_COUNTRY_DESC, countryDesc);
						 
						if (!query.list().isEmpty())
							throw new KSPException(TM217_errorCode, "Yeni girilen ülke tanımı başka bir ülke tanımı ile aynı olmamalıdır.");
					}
					if (!ctry.getCountryPhoneCode().trim().equals(phoneCode)) {
						// Ülke telefon kodu başka bir Ülke telefon kodu ile aynı
						// olmamalıdır.
						query = session.createQuery("select ctry from Country ctry where ctry.countryPhoneCode = :phoneCode ");
						query.setParameter(QUERY_PARAM_PHONE_CODE, phoneCode);
						
						if (!query.list().isEmpty())
							throw new KSPException(ErrorConstants.TM662_errorCode, "Yeni girilen ülke telefon kodu başka bir ülke telefon kodu ile aynı olmamalıdır.");
					}
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {

					// CURRENCIES listesi
					Query<?> queryCurrency = session.createQuery("select curr from Currency curr where curr.countryCodeOid = :countryOid ");
					queryCurrency.setParameter(QUERY_PARAM_COUNTRY_OID, ctry.getObjid());
					
					if (!queryCurrency.list().isEmpty()) {
						throw new KSPException(TM219_errorCode, "Ülke koduna bağlı Para Birimi olmamalıdır.");
					}
					else {
						// MICS listesi
						SP spMic = new SP();
						spMic.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
						spMic.put(PARAM_KEY_COUNTRY_CODE, ctry.getObjid());
						spMic = ServiceExecuter.execute(spMic);
						boolean exist = spMic.get(PARAM_KEY_COUNTRY_EXIST).toBoolean();

						// MBR_USERS listesi
						SP spMbrUsr = new SP();
						spMbrUsr.setServiceName(MksServiceEnum.ACCESS_CONTROL_IS_COUNTRY_USED);
						spMbrUsr.put(PARAM_KEY_COUNTRY_CODE_OID, ctry.getObjid());
						spMbrUsr = ServiceExecuter.execute(spMbrUsr);
						boolean used = spMbrUsr.get(PARAM_KEY_COUNTRY_USED).toBoolean();

						// INVESTORS listesi
						Query<?> queryInvestor = session.createQuery("select inv from Investor as inv where inv.country.objid = :countryOid");
						queryInvestor.setParameter(QUERY_PARAM_COUNTRY_OID, ctry.getObjid());
						
						boolean itInvestor = !queryInvestor.list().isEmpty();

						// INVESTORS_UPDATE listesi
						Query<?> queryInvestorUpdate = session.createQuery("select invUp.newCountry, invUp.oldCountry " +
								"from InvestorUpdate invUp " +
								"where (invUp.newCountry.objid = :countryOid " +
								"or invUp.oldCountry.objid = :countryOid ) ");
						queryInvestorUpdate.setParameter(QUERY_PARAM_COUNTRY_OID, ctry.getObjid());
						queryInvestorUpdate.setParameter(QUERY_PARAM_COUNTRY_OID, ctry.getObjid());
						
						boolean itInvUpdate = !queryInvestorUpdate.list().isEmpty();

						// MEMBERS listesi
						Query<?> queryMember = session.createQuery("select mem from Member mem where mem.countryCodeOid = :countryOid");
						queryMember.setParameter(QUERY_PARAM_COUNTRY_OID, ctry.getObjid());
						
						boolean itMember = !queryMember.list().isEmpty();

						// TEMP_INVESTORS listesi
						Query<?> queryTempInv = session.createQuery("select temp_inv from TempInvestor temp_inv where temp_inv.country.objid = :countryOid");
						queryTempInv.setParameter(QUERY_PARAM_COUNTRY_OID, ctry.getObjid());
						
						boolean itTempInvestor = !queryTempInv.list().isEmpty();

						// ADDRESSES listesi
						Query<?> queryAddress = session.createQuery("select add from Address add where add.countryCode = :countryOid");
						queryAddress.setParameter(QUERY_PARAM_COUNTRY_OID, ctry.getObjid());
						
						boolean itAddress = !queryAddress.list().isEmpty();

						// TEMP_ADDRESSES listesi
						Query<?> queryTempAddress = session.createQuery("select tempAdd from TempAddress tempAdd where tempAdd.countryCode = :countryOid ");
						queryTempAddress.setParameter(QUERY_PARAM_COUNTRY_OID, ctry.getObjid());
						
						boolean itTempAddress = !queryTempAddress.list().isEmpty();

						if (exist || used || itInvestor || itInvUpdate || itMember || itTempInvestor || itAddress || itTempAddress)
							throw new KSPException(TM220_errorCode, "Silinmek istenen ülke kodu diğer listelerde kullanılmamış olmamalıdır.");
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		
		return null;
		
	}
	
	@MksService(serviceName = MksServiceEnum.SS15_VALIDATION_SERVICE)
	public static SP validateSS15(SP spIn) throws KSPException {
		try { 
			String opType = spIn.getAsString(KSPConstants.SS_PROCESS_TYPE);

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) { 
				MsgFunction entryMsgFunction = new MsgFunctionModel().findByMsgFunction(spIn.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_FOR_ENTRY_MSG_FUNCTION));
				MsgFunction approveMsgFunction = new MsgFunctionModel().findByMsgFunction(spIn.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_FOR_APPROVE_MSG_FUNCTION));
				
				checkSS18(entryMsgFunction.getObjid(), approveMsgFunction.getObjid());
				
				checkSS22(entryMsgFunction.getMsgFunction(), approveMsgFunction.getMsgFunction(),spIn.getAsStringNotFound(PARAM_KEY_PROCESS_DEF_OID));
				
				if (entryMsgFunction.getMsgFunction().equals(approveMsgFunction.getMsgFunction()))
					throw new KSPException(ErrorConstants.SS19_errorCode, "Giriş ve onay mesaj fonksiyonları aynı olmamalıdır.");

				if (!entryMsgFunction.getMsgType().getMsgType().equals(approveMsgFunction.getMsgType().getMsgType()))
					throw new KSPException(ErrorConstants.SS20_errorCode, "Giriş ve onay mesaj fonksiyonlarının tipi aynı olmalıdır.");
			}
			else if( opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE))
				throw new KSPException(ErrorConstants.SS21_errorCode, "Bu tablo güncelleme işlevi içermemektedir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	@SuppressWarnings("unchecked")
	private static void checkSS18(String entryMsgFunctionOid, String approveMsgFunctionOid) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();
		
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select mf from MsgFuncRelation mf ");
		queryBuilder.append(" where mf.msgFunctionForEntry.objid   = :entryMsgFunctionOid   ");
		queryBuilder.append("   and mf.msgFunctionForApprove.objid = :approveMsgFunctionOid ");
		
		Query<MsgFuncRelation> msgFuncRelationQuery = session.createQuery(queryBuilder.toString());
		msgFuncRelationQuery.setParameter(QUERY_PARAM_ENTRY_MSG_FUNCTION_OID,   entryMsgFunctionOid);
		msgFuncRelationQuery.setParameter(QUERY_PARAM_APPROVE_MSG_FUNCTION_OID, approveMsgFunctionOid);
		
		if(!msgFuncRelationQuery.list().isEmpty())
			throw new KSPException(ErrorConstants.SS18_errorCode, "Aynı mesaj kodu listede tanımlı olmamalıdır.");
	}
	
	@SuppressWarnings("unchecked")
	private static void checkSS22(String entryMsgFunc, String approveMsgFunc,String processDefObjid) throws Exception {
		Session session = HibernateUtil.getSession();

		String query = "select c from CpProcessEntry c where c.opStat = 'GR' and c.stepDefinition.processDefinition.objid = :objid";

		Query<CpProcessEntry> cpProcessEntryQuery = session.createQuery(query);
		cpProcessEntryQuery.setParameter(QUERY_PARAM_OBJID, processDefObjid);

		SP tempSP = new SP();
		for (CpProcessEntry cpProcessEntry : cpProcessEntryQuery.list()) {
			tempSP.convertXmlToSP(cpProcessEntry.getXmlContent());

			if (entryMsgFunc.equals(tempSP.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_FOR_ENTRY_MSG_FUNCTION)) && approveMsgFunc.equals(tempSP.getAsStringNotFound(PARAM_KEY_MSG_FUNCTION_FOR_APPROVE_MSG_FUNCTION)))
				throw new KSPException(ErrorConstants.SS22_errorCode, "GR durumunda kayıt olmamalıdır.");
		}
	}
	
	@MksService(serviceName = MksServiceEnum.SS16_VALIDATION_SERVICE)
	public static SP validateSS16(SP spin) throws KSPException {
	
		try {
			String opType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String currencyCode = spin.getAsString("CURRENCY_CODE");
			String currencyDesc = spin.getAsString("CURRENCY_DESC");
			String countryOid = spin.getAsString(PARAM_KEY_COUNTRY_CODE_OID);
			String currencyOid = spin.getAsStringNotFound(PARAM_KEY_OBJID);

			Session session = HibernateUtil.getSession();
			Query<?> query;

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				query = session.createQuery("select currency from Currency currency where currency.currencyCode = :currencyCode");
				query.setParameter(QUERY_PARAM_CURRENCY_CODE, currencyCode);
				 
				if (!query.list().isEmpty())
					throw new KSPException(TM221_errorCode, "Para birimi tanımlı olmamalıdır");

				// Para birimi tanımı başka para birimi kodu tanımı ile aynı olmamalıdır.
				query = session.createQuery("select currency from Currency currency where currency.currencyDesc = :currencyDesc");
				query.setParameter(QUERY_PARAM_CURRENCY_DESC, currencyDesc);
				 
				if (!query.list().isEmpty())
					throw new KSPException(TM222_errorCode, "Para birimi tanımı başka bir para birimi kodu tanımı ile aynı olmamalıdır.");

				// Ülke kodu tanımlı olmalıdır.
				Country country = session.get(Country.class, countryOid);
				if (country == null)
					throw new KSPException(TM218_errorCode, ULKE_KODU_TANIMLI_OLMALIDIR);
			}
			else {
				Currency currentCurrency = null;
				if (StringUtils.isNotBlank(currencyOid))
					currentCurrency = session.get(Currency.class, currencyOid);

				if (currentCurrency == null)
					throw new KSPException(TM223_errorCode, "Para birimi tanımlı olmalıdır");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					if (!currentCurrency.getCurrencyDesc().trim().equals(currencyDesc)) {
						// Para Birimi kodu açıklaması başka bir Para Birimi kodu açıklaması ile aynı olmamalıdır.
						query = session.createQuery("select currency from Currency currency where currency.currencyDesc = :currencyDesc");
						query.setParameter(QUERY_PARAM_CURRENCY_DESC, currencyDesc);
					 
						if (!query.list().isEmpty())
							throw new KSPException(TM222_errorCode, "Para birimi tanımı başka bir para birimi kodu tanımı ile aynı olmamalıdır.");
					}

					// Ülke kodu tanımlı olmalıdır.
					Country country = session.get(Country.class, countryOid);
					if (country == null)
						throw new KSPException(TM218_errorCode, ULKE_KODU_TANIMLI_OLMALIDIR);
				}
				// Para birimi kodu sistemde diğer listelerde kullanılmamış olmalıdır.
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					// servis ismi: CASH_RETURN_CBB_BY_CURRCODE
					// method: returnCorrBankBalanceListByCurrCodeOid
					SP corrbankAccBalanceSP = new SP();
					corrbankAccBalanceSP.setServiceName(MksServiceEnum.CASH_RETURN_CBB_BY_CURRCODE);
					corrbankAccBalanceSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP corrbankAccBalanceSPOut = ServiceExecuter.execute(corrbankAccBalanceSP);
					corrbankAccBalanceSP.putAll(corrbankAccBalanceSPOut);

					if (corrbankAccBalanceSPOut.existsKey(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CURR_CODE_OID))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// servis ismi: CASH_RETURN_CBAT_BY_CURRCODE
					// method: returnCorrBankAccTransListByCurrCodeOid
					SP corrbankAccTransactionsSP = new SP();
					corrbankAccTransactionsSP.setServiceName(MksServiceEnum.CASH_RETURN_CBAT_BY_CURRCODE);
					corrbankAccTransactionsSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP corrbankAccTransactionsSPOut = ServiceExecuter.execute(corrbankAccTransactionsSP);
					corrbankAccTransactionsSP.putAll(corrbankAccTransactionsSPOut);

					if (corrbankAccBalanceSPOut.existsKey(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CURR_CODE_OID))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// servis ismi: CASH_RETURN_CBCE_BY_CURRCODE
					// method: returnCorrbankCashEntryListByCurrCodeOid
					SP corrbankCashEntrySP = new SP();
					corrbankCashEntrySP.setServiceName(MksServiceEnum.CASH_RETURN_CBCE_BY_CURRCODE);
					corrbankCashEntrySP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP corrbankCashEntrySPOut = ServiceExecuter.execute(corrbankCashEntrySP);
					corrbankCashEntrySP.putAll(corrbankCashEntrySPOut);

					if (corrbankCashEntrySPOut.existsKey(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CURR_CODE_OID))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					SP denominationSP = new SP();
					denominationSP.setServiceName(MksServiceEnum.SECURITIES_GET_DENOMINATION);
					denominationSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP denominationSPOut = ServiceExecuter.execute(denominationSP);
					denominationSP.putAll(denominationSPOut);

					if (denominationSPOut.existsKey(PARAM_KEY_LIST, 0, PARAM_KEY_CURR_CODE))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// servis ismi: SV_RETURN_DVPC_BY_CURRCODE
					// method: returnDVPContractListByCurrCodeOid
					SP dvpContractSP = new SP();
					dvpContractSP.setServiceName(MksServiceEnum.SV_RETURN_DVPC_BY_CURRCODE);
					dvpContractSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP dvpContractSPOut = ServiceExecuter.execute(dvpContractSP);
					dvpContractSP.putAll(dvpContractSPOut);

					if (dvpContractSPOut.existsKey(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CURR_CODE_OID))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// servis ismi:
					// INCOME_RETURN_INCOME_SEGMENT_LIST_BY_CURR_CODE_OID
					// method: returnIncomeSegmentListByCurrCodeOid
					// IncomeSegment listesi - Income
					SP getCurrOidSP = new SP();
					getCurrOidSP.setServiceName(MksServiceEnum.INCOME_RETURN_INCOME_SEGMENT_LIST_BY_CURR_CODE_OID);
					getCurrOidSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP getCurrOidOut = ServiceExecuter.execute(getCurrOidSP);
					getCurrOidSP.putAll(getCurrOidOut);

					if (getCurrOidOut.existsKey(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CURR_CODE_OID))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// servis ismi: SECURITY_RETURN_ISINSMIC_BY_CURRCODE
					// method: returnIsinsMicCurrCodeOid
					SP isinsMicSP = new SP();
					isinsMicSP.setServiceName(MksServiceEnum.SECURITY_RETURN_ISINSMIC_BY_CURRCODE);
					isinsMicSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP isinsMicSPOut = ServiceExecuter.execute(isinsMicSP);
					isinsMicSP.putAll(isinsMicSPOut);

					if (isinsMicSPOut.existsKey(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CURR_CODE))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// IsinsMicsLogs listesi - Securities
					// servis ismi: SECURITY_RETURN_ISINSMICSLOGS_BY_CURRCODE
					// method: returnIsinsMicsLogsCurrCodeOid
					SP isinsMicsLogsSP = new SP();
					isinsMicsLogsSP.setServiceName(MksServiceEnum.SECURITY_RETURN_ISINSMICSLOGS_BY_CURRCODE);
					isinsMicsLogsSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP isinsMicsLogsSPOut = ServiceExecuter.execute(isinsMicsLogsSP);
					isinsMicsLogsSP.putAll(isinsMicsLogsSPOut);

					if (isinsMicsLogsSPOut.existsKey(PARAM_KEY_LOG_OID))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// servis ismi: BP_GET_CURRENCIES_DATA
					// method: returnIncomeSegmentListByCurrCodeOid
					// SecDematerialEntries listesi - Unknown Share
					// #input:CURR_OID
					// output :
					SP unknownShareSP = new SP();
					unknownShareSP.setServiceName(MksServiceEnum.BP_GET_CURRENCIES_DATA);
					unknownShareSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP unknownShareSPOut = ServiceExecuter.execute(unknownShareSP);
					unknownShareSP.putAll(unknownShareSPOut);

					if (unknownShareSPOut.existsKey(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CURR_CODE_OID))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// SecurityPrice listesi - Common
					StringBuilder querySpBuilder = new StringBuilder();
					querySpBuilder.append("select sp ");
					querySpBuilder.append(" from SecurityPrice sp, ");
					querySpBuilder.append("      Currency curr ");
					querySpBuilder.append("where sp.currCode=curr.objid ");
					querySpBuilder.append("  and curr.currencyCode=:currCode");
					
					Query<?> querySp = session.createQuery(querySpBuilder.toString());
					querySp.setParameter(QUERY_PARAM_CURR_CODE, currentCurrency.getCurrencyCode());
					 
					if (!querySp.list().isEmpty())
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);

					// servis ismi: CASH_RETURN_UCO_BY_CURRCODE
					// method: returnUnusedCashOutputListByCurrCodeOid
					// UnusedCashOutput listesi - Cash
					SP unusedCashOutputSP = new SP();
					unusedCashOutputSP.setServiceName(MksServiceEnum.CASH_RETURN_UCO_BY_CURRCODE);
					unusedCashOutputSP.put(PARAM_KEY_CURR_CODE, currentCurrency.getCurrencyCode());
					SP unusedCashOutputSPOut = ServiceExecuter.execute(unusedCashOutputSP);
					unusedCashOutputSP.putAll(corrbankAccTransactionsSPOut);

					if (unusedCashOutputSPOut.existsKey(PARAM_KEY_CORE_DATA, 0, PARAM_KEY_CURR_CODE_OID))
						throw new KSPException(ErrorConstants.TM224_errorCode, PARA_BIRIM_KODU_SISTEMDE);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS18_VALIDATION_SERVICE)
	public static SP validateSS18(SP spin) throws KSPException {
	 
		try {
			String opType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String cityCode = spin.getAsString("CITY_CODE");
			String cityDesc = spin.getAsString("CITY_DESC");
			String phoneCode = spin.getAsString("CITY_PHONE_CODE");
			String cityObjid = spin.getAsStringNotFound(PARAM_KEY_OBJID);

			Session session = HibernateUtil.getSession();
			Query<?> query;

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				query = session.createQuery("select city from City city where city.cityCode = :cityCode ");
				query.setParameter(QUERY_PARAM_CITY_CODE, cityCode);
				 
				if (!query.list().isEmpty())
					throw new KSPException(TM225_errorCode, "Eklenmek istenen il Kodu tanımlı olmamalıdır.");

				query = session.createQuery("select city from City city where city.cityDesc = :cityDesc ");
				query.setParameter("cityDesc", cityDesc);
				 
				if (!query.list().isEmpty())
					throw new KSPException(TM226_errorCode, "Yeni girilen il tanımı başka bir il tanımı ile aynı olmamalıdır.");

				query = session.createQuery("select city from City city where city.cityPhoneCode = :phoneCode");
				query.setParameter(QUERY_PARAM_PHONE_CODE, phoneCode);
				 
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM665_errorCode, "Yeni girilen il telefon kodu başka bir il telefon kodu ile aynı olmamalıdır.");
			}
			else {
				City currentCity = null;
				if (StringUtils.isNotBlank(cityObjid))
					currentCity = session.get(City.class, cityObjid);

				if (currentCity == null)
					throw new KSPException(TM227_errorCode, "Güncellenmek istenen il kodu tanımlı olmalıdır.");

				if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
					if (!currentCity.getCityDesc().trim().equals(cityDesc)) {
						// İl kodu açıklaması başka bir İl kodu açıklaması ile aynı olmamalıdır.
						query = session.createQuery("select city from City city where city.cityDesc = :cityDesc ");
						query.setParameter("cityDesc", cityDesc);
						 
						if (!query.list().isEmpty())
							throw new KSPException(TM226_errorCode, "Yeni girilen il tanımı başka bir il tanımı ile aynı olmamalıdır.");
					}

					String phCode = currentCity.getCityPhoneCode() != null ? currentCity.getCityPhoneCode().trim() : "";
					if (!phCode.equals(phoneCode)) {
						// İl telefon kodu başka bir İl telefon kodu ile aynı olmamalıdır.
						query = session.createQuery("select city from City city where city.cityPhoneCode = :phoneCode");
						query.setParameter(QUERY_PARAM_PHONE_CODE, phoneCode);
						 
						if (!query.list().isEmpty())
							throw new KSPException(ErrorConstants.TM665_errorCode, "Yeni girilen il telefon kodu başka bir il telefon kodu ile aynı olmamalıdır.");
					}
				}
				else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
					
					// İl kodu + telefon alan koduna bağlı ilçe olmamalıdır.
					Query<?> queryCounty = session.createQuery("select county from County county where county.city.objid = :cityOid");
					queryCounty.setParameter(QUERY_PARAM_CITY_OID, cityObjid);
					 
					if (!queryCounty.list().isEmpty())
						throw new KSPException(TM228_errorCode, "İl kodu + telefon alan koduna bağlı ilçe olmamalıdır");

					// İl Kodu diğer listelerde kullanılmamış olmalıdır.

					// MICS listesi
					Query<?> queryMic = session.createQuery("select mic from Mic mic where mic.city = :cityCode");
					queryMic.setParameter(QUERY_PARAM_CITY_CODE, cityCode);
					 
					if (!queryMic.list().isEmpty())
						throw new KSPException(TM229_errorCode, "Silinmek istenen il kodu diğer  listelerde kullanılmamış olmamalıdır.");

					// INVESTORS listesi
					Query<?> queryInvestor = session.createQuery("select inv from Investor inv where inv.city.objid = :cityOid ");
					queryInvestor.setParameter(QUERY_PARAM_CITY_OID, cityObjid);
					 
					if (!queryInvestor.list().isEmpty())
						throw new KSPException(TM229_errorCode, "Silinmek  istenen il kodu diğer listelerde kullanılmamış olmamalıdır.");

					// MEMBERS listesi
					Query<?> queryMember = session.createQuery("select mem from Member mem where mem.cityCodeOid = :cityOid ");
					queryMember.setParameter(QUERY_PARAM_CITY_OID, cityObjid);
					 
					if (!queryMember.list().isEmpty())
						throw new KSPException(TM229_errorCode, "Silinmek istenen il  kodu diğer listelerde kullanılmamış olmamalıdır.");

					// ADDRESSES listesi
					Query<?> queryAddress = session.createQuery("select add from Address add where add.cityIdOId = :cityOid");
					queryAddress.setParameter(QUERY_PARAM_CITY_OID, cityObjid);
					 
					if (!queryAddress.list().isEmpty())
						throw new KSPException(TM229_errorCode, "Silinmek istenen il  kodu diğer listelerde kullanılmamış olmamalıdır.");

					// TEMP_ADDRESSES listesi
					Query<?> queryTempAddress = session.createQuery("select tempAdd from TempAddress tempAdd where tempAdd.cityIdOId = :cityOid ");
					queryTempAddress.setParameter(QUERY_PARAM_CITY_OID, cityObjid);
					 
					if (!queryTempAddress.list().isEmpty())
						throw new KSPException(TM229_errorCode, "Silinmek istenen il kodu diğer listelerde kullanılmamış olmamalıdır.");

					// TEMP_INVESTORS listesi
					Query<?> queryTempInvestor = session.createQuery("select temp_inv from TempInvestor temp_inv where temp_inv.city.objid = :cityOid");
					queryTempInvestor.setParameter(QUERY_PARAM_CITY_OID, cityObjid);
					 
					if (!queryTempInvestor.list().isEmpty())
						throw new KSPException(TM229_errorCode, "Silinmek istenen il kodu diğer listelerde kullanılmamış olmamalıdır.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 

		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS20_VALIDATION_SERVICE)
	public static SP validateSS20(SP spin) throws KSPException {
		try {
			String opType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			String countyCode = spin.getAsString("COUNTY_CODE");
			String countyDesc = spin.getAsString("COUNTY_DESC");
			String cityObjid = spin.getAsString("CITY_OBJID");
			String countyOid = spin.getAsStringNotFound(PARAM_KEY_OBJID);

			Session session = HibernateUtil.getSession();

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// İlçe kodu tanımlı olmamalıdır.
				session = HibernateUtil.getSession();
				Query<?> queryCounty = session.createQuery("select cnty from County cnty where cnty.countyCode = :countyCode ");
				queryCounty.setParameter(QUERY_PARAM_COUNTY_CODE, countyCode);
				 
				if (!queryCounty.list().isEmpty())
					throw new KSPException(TM230_errorCode, "Eklenmek istenen ilçe kodu tanımlı olmamalıdır.", new String[] { countyCode });

				queryCounty = session.createQuery("select cnty from County cnty where cnty.countyDesc = :countyDesc and cnty.city.objid = :cityObjid ");
				queryCounty.setParameter(QUERY_PARAM_COUNTY_DESC, countyDesc);
				queryCounty.setParameter(QUERY_PARAM_CITY_OBJ_ID, cityObjid);
				 
				if (!queryCounty.list().isEmpty())
					throw new KSPException(TM231_errorCode, "Yeni girilen ilçe kodu açıklaması başka bir ilçe kodu açıklaması ile aynı olmamalıdır.");

				Query<?> queryCity = session.createQuery("select cty from City cty where cty.objid = :cityObjid ");
				queryCity.setParameter(QUERY_PARAM_CITY_OBJ_ID, cityObjid);
				 
				if (queryCity.list().isEmpty())
					throw new KSPException(TM227_errorCode, "İl kodu sistemde tanımlı olmalıdır.");
			}
			else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				County updateCnty;
				boolean noChange = false;
				boolean noCityChange = false;

				Query<County> queryCounty = session.createQuery("select cnty from County cnty where cnty.objid = :objid ");
				queryCounty.setParameter(QUERY_PARAM_OBJID, countyOid);
				 List<County> list = queryCounty.list();
				if (list.isEmpty())
					throw new KSPException(TM232_errorCode, "Güncellenmek istenen ilçe kodu tanımlı olmalıdır.");

				updateCnty = list.get(0);
				if (updateCnty.getCountyDesc().trim().equals(countyCode))
					noChange = true;

				if (updateCnty.getCity().getCityCode().trim().equals(countyDesc))
					noCityChange = true;

				if (!noChange) {
					// İlçe kodu açıklaması başka bir İlçe kodu açıklaması ile aynı olmamalıdır.
				  queryCounty = session.createQuery("select cnty from County cnty where cnty.countyDesc = :countyDesc ");
				  queryCounty.setParameter(QUERY_PARAM_COUNTY_DESC, countyDesc);
				 
					if (!queryCounty.list().isEmpty())
						throw new KSPException(TM231_errorCode, "Yeni girilen ilçe kodu açıklaması başka bir ilçe kodu açıklaması ile aynı olmamalıdır.");
				}

				if (!noCityChange) {
					// İl kodu tanımlı olmalıdır.
					Query<?> queryCity = session.createQuery("select cty from City cty where cty.objid = :cityObjid ");
					queryCity.setParameter(QUERY_PARAM_CITY_OBJ_ID, cityObjid);
					 
					if (queryCity.list().isEmpty())
						throw new KSPException(TM227_errorCode, "İl kodu sistemde tanımlı olmalıdır.");
				}
			}
			else if (opType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				County delCnty;
				session = HibernateUtil.getSession();
				Query<County> queryCounty = session.createQuery("select cnty from County cnty where cnty.objid = :objid ");
				queryCounty.setParameter(QUERY_PARAM_OBJID, countyOid);
				List<County> list = queryCounty.list();
				if (list.isEmpty())
					throw new KSPException(TM232_errorCode, "Silinmek istenen ilçe kodu tanımlı olmalıdır.");

				delCnty = list.get(0);

				// MEMBERS listesi
				Query<?> queryMem = session.createQuery("select mem from Member mem where mem.countyCodeOid = :countyOid ");
				queryMem.setParameter(QUERY_PARAM_COUNTY_OID, delCnty.getObjid());

				if (!queryMem.list().isEmpty())
					throw new KSPException(TM233_errorCode, "Silinmek istenen ilçe kodu diğer listelerde kullanılmamış olmamalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS56_VALIDATION_SERVICE)
	public static SP validateSS56(SP spin) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {

				Member member = new MemberModel().findByMbrId(spin.getAsString(MEMBER_MBRID));
				if (null == member)
					throw new KSPException(U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { spin.getAsString(MEMBER_MBRID) });

				MbrPortfolio mbrPortfolio = CommonProcessUtil.getMbrPortfolio(member.getMbrId(), spin.getAsString(QUERY_PARAM_PORTFOLIO_CODE), "");
				if (null != mbrPortfolio)
					throw new KSPException(ErrorConstants.TM11_errorCode, "Eklenmek istenen Portföy Kodu tanımlı olmamalıdır.");

				mbrPortfolio = CommonProcessUtil.getMbrPortfolio(member.getMbrId(), "", spin.getAsString(PROTFOLIO_DESC));
				if (null != mbrPortfolio)
					throw new KSPException(TM13_errorCode, "Yeni girilen portföy açıklaması başka bir portföy kodu açıklaması ile aynı olmamalıdır.");
				if (spin.getAsString(PROTFOLIO_DESC).length() > 100)
					throw new KSPException("Portfolio açıklama alanı maksimum 100 karakter olmalıdır.");
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {

				Query<MbrPortfolio> queryMp = session.createQuery("select mp from MbrPortfolio mp where mp.objid =:objid ");
				queryMp.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));
				List<MbrPortfolio> listMp = queryMp.list();
				MbrPortfolio mp = null;
				if (!listMp.isEmpty()) {
					mp = listMp.get(0);
				}

				if (null == mp)
					throw new KSPException(ErrorConstants.TM692_errorCode, "Eklenmek istenen Portföy Kodu tanımlı olmamalıdır.");

				Member member = new MemberModel().findByMbrId(spin.getAsString(MEMBER_MBRID));
				if (null == member)
					throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { spin.getAsString(QUERY_PARAM_MBR_ID) });

				MbrPortfolio mbrPortfolio = CommonProcessUtil.getMbrPortfolio(member.getMbrId(), "", spin.getAsString(PROTFOLIO_DESC));
				if (null != mbrPortfolio && !mbrPortfolio.getObjid().equals(spin.getAsString(QUERY_PARAM_OBJID)))
					throw new KSPException(TM13_errorCode, "Yeni girilen portföy açıklaması başka bir portföy kodu açıklaması ile aynı olmamalıdır.");

				if (spin.getAsString(PROTFOLIO_DESC).length() > 100)
					throw new KSPException("Portfolio açıklama alanı maksimum 100 karakter girilmelidir.");

			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {

				MbrPortfolio mbrPortfolio = CommonProcessUtil.getMbrPortfolio(spin.getAsString(QUERY_PARAM_OBJID));
				if (null == mbrPortfolio)
					throw new KSPException(TM12_errorCode, "Portföy Kodu tanımlı olmalıdır.");

				Query<AccountClass> query = session.createQuery("select accClass from AccountClass accClass where accClass.accClass = :accClass");
				query.setParameter(QUERY_PARAM_ACC_CLASS, KSPConstants.PRTFY_YTRMC_SKLM_HSB);
				query.setMaxResults(1);
				
				List<AccountClass> list = query.list();
				
				AccountClass ac = list.get(0);

				CommonProcessUtil.ischMbrCodeHasAccount(mbrPortfolio.getMember().getObjid(), mbrPortfolio.getPortfolioCode(), KSPConstants.PRTFY_YTRMC_SKLM_HSB, ac.getObjid());

				Query<AccountClass> queryAccClass = session.createQuery("select accClass from AccountClass accClass where accClass.accClass = :accClass");
				queryAccClass.setParameter(QUERY_PARAM_ACC_CLASS, KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB);
				
				queryAccClass.setMaxResults(1);
				
				List<AccountClass> listAccClass = queryAccClass.list();
				ac = listAccClass.get(0);
				
				Member member = new MemberModel().findByMbrId(spin.getAsString(MEMBER_MBRID));

				CommonProcessUtil.ischMbrCodeHasAccount(member.getMbrId(), mbrPortfolio.getPortfolioCode(), KSPConstants.PRTFY_YNTM_ISLEMCI_SKLM_HSB, ac.getObjid());
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}


	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS58_VALIDATION_SERVICE)
	public static SP validateSS58(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			String processType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);

			if (processType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Kıymet Türü kodu tanımlı olmalıdır.
				session = HibernateUtil.getSession();
				
				Query<SecClasses> query = session.createQuery("select sc from SecClasses sc where sc.secClassCode = :secClassCode ");
				query.setParameter(QUERY_PARAM_SEC_CLASS_CODE, spin.getAsString(PARAM_KEY_SEC_CLASS_CODE));
				List<SecClasses> list = query.list(); 
				if (list.isEmpty()) {
					throw new KSPException(H089_errorCode, KIYMET_TURU_BAKIYE_LIMIT);
				}
				SecClasses newCs = list.get(0);
				if (newCs.getCommLimit() != null)
					throw new KSPException(ErrorConstants.H110_errorCode, "İlgili Kıymet Türüne ait limit tanımlanmamış olmalıdır.");

				BigDecimal limit = spin.get(PARAM_KEY_COMM_LIMIT).toBigDecimal();
				if (limit.compareTo(BigDecimal.ZERO) < 0)
					throw new KSPException(H087_errorCode, "Limit miktarı 0'dan büyük eşit olmalıdır.");
			}
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {

				Query<?> query = session.createQuery("select sc from SecClasses sc where sc.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));

				if (query.list().isEmpty()) {
					throw new KSPException(H089_errorCode, KIYMET_TURU_BAKIYE_LIMIT);
				}

				BigDecimal limit = spin.get(PARAM_KEY_COMM_LIMIT).toBigDecimal();
				if (limit.compareTo(BigDecimal.ZERO) < 0)
					throw new KSPException(H087_errorCode, "Limit miktarı 0'dan büyük eşit olmalıdır.");
			}
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// Kıymet Türü kodu tanımlı olmalıdır.
				SecClasses delSc;
				session = HibernateUtil.getSession();
				Query<SecClasses> query = session.createQuery("select sc from SecClasses sc where sc.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
				List<SecClasses> list = query.list();
				if (list.isEmpty()) {
					throw new KSPException(H089_errorCode, KIYMET_TURU_BAKIYE_LIMIT);
				}
				delSc = list.get(0);

				Query<?> querySecType = session.createQuery("select st from SecType st where st.secClassCodeOid = :secClassCodeOid ");
				querySecType.setParameter(QUERY_PARAM_SEC_CLASS_CODE_OID, delSc.getObjid());
				 
				if (!querySecType.list().isEmpty()) {
					throw new KSPException(ErrorConstants.H112_errorCode, "Kıymet Türü, Kıymet Tipi tablosunda kullanılmış olmamalıdır.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS54_VALIDATION_SERVICE)
	public static SP validateSS54(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query;
			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				if (spin.getAsString(BRANCH_CODE).length() != 5)
					throw new KSPException(ErrorConstants.TM534_errorCode, "Banka Şube Kodu bilgisi 4 karakter olmalıdır.");

			    query = session.createQuery("select bnk from Bank as bnk where bnk.objid=:objid");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString("bank" + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
			 
				if (query.list().isEmpty()) 
					throw new KSPException(TM536_errorCode, "Banka EFT kodu tanımlı olmalıdır.");
				
				query = session.createQuery("select branch from BankBranch as branch, Bank as bnk where bnk.objid=:objid and branch.bank=bnk.objid and trim(branch.branchCode)=:branchCode");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString("bank" + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				query.setParameter(BRANCH_CODE, spin.getAsString(BRANCH_CODE));
				 
				if (!query.list().isEmpty()) 
					throw new KSPException(TM278_errorCode, "Banka EFT SUBE kodu tanımlı olmamalıdır.");
				
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {

				query = session.createQuery("select 1 from BankBranch as branch where branch.branchCode=:branchCode and branch.objid in (select m.mkkBankBrach from Member as m)");
				query.setParameter(BRANCH_CODE, spin.getAsString(BRANCH_CODE));
				
				if (!query.list().isEmpty())
					throw new KSPException(TM888_errorCode, "Silinmek istenen şube kodu üye ile eşleşmiş olmamalıdır.");
				
				query = session.createQuery("select branch from BankBranch as branch where branch.bank.objid=:bankCodeOid and branch.branchCode=:branchCode");
				query.setParameter(QUERY_PARAM_BANK_CODE_OID, spin.getAsString(QUERY_PARAM_BANK_OBJ_ID));
				query.setParameter(BRANCH_CODE, spin.getAsString(BRANCH_CODE));
				 
				if (query.list().isEmpty()) 
					throw new KSPException(TM279_errorCode, "Banka EFT kodu + Banka EFT SUBE kod açıklamasına ait BANKA_EFT_SUBE_KOD listesinde kayıt olmalıdır.");

				query = session.createQuery("select mem.objid  from BankBranch as branch, MbrBankDetails as mem where branch.bank.objid=:bankCodeOid and branch.branchCode=:branchCode and mem.branch.objid = branch.objid");
				query.setParameter(QUERY_PARAM_BANK_CODE_OID, spin.getAsString(QUERY_PARAM_BANK_OBJ_ID));
				query.setParameter(BRANCH_CODE, spin.getAsString(BRANCH_CODE));

				if (!query.list().isEmpty()) 
					throw new KSPException(TM277_errorCode, "Sistemde.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS50_VALIDATION_SERVICE)
	public static SP validateSS50(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				Query<?> query ;
				// Uye tur kodu ve Uye tip kodu tanimli olmalidir.
				query = session.createQuery("select mbrType.objid from MemberType mbrType where mbrType.objid=:memberType" + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID);
				query.setParameter(QUERY_PARAM_MEMBER_TYPE + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_MEMBER_TYPE + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				
				if (query.list().isEmpty())
					throw new KSPException(ErrorConstants.U014_errorCode, "Üye Tip kodu tanımlı olmalıdır");

				query = session.createQuery("select mbrClass.objid from MemberClass mbrClass where mbrClass.objid=:memberClass" + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID);
				query.setParameter(QUERY_PARAM_MEMBER_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_MEMBER_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				
				if (query.list().isEmpty())
					throw new KSPException(ErrorConstants.U014_errorCode, "Üye Türü kodu tanımlı olmalıdır");

				// Uye tur ve Uye tipi MEMBER_TYPES_CLASSES tablosunda birbirleriyle
				// baglanmis olmalidir.
			    query = session.createQuery(
						"select mbrTypesClass.objid from MbrTypesClass mbrTypesClass where mbrTypesClass.mbrClassCodeOid=:memberClass" + KSPConstants.SS_OBJECT_KEY
								+ "objid and mbrTypesClass.mbrTypeCodeOid=:memberType" + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID);
				query.setParameter(QUERY_PARAM_MEMBER_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_MEMBER_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				query.setParameter(QUERY_PARAM_MEMBER_TYPE + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_MEMBER_TYPE + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				
				if (query.list().isEmpty())
					throw new KSPException(ErrorConstants.U046_errorCode, "Üye Tür ve Üye Tipi ilişkilendirilmiş olmalıdır");

				// Hesap sinifi tanimli olmalidir.
				query = session.createQuery("select accClass.objid from AccountClass accClass where accClass.objid=:accountClass" + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID);
				query.setParameter(QUERY_PARAM_ACCOUNT_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_ACCOUNT_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				
				if (query.list().isEmpty())
					throw new KSPException(ErrorConstants.Y170_errorCode, "Hesap Sınıfı tanımlı olmalıdır");

				// Uye turu+Uye tipi + Hesap Sinifi iliskilendirilmis olmamalidir.
				query = session.createQuery(
						"select mbrClass.mbrClassCode, mbrType.mbrTypeCode, accClass.accClass from MemberClass mbrClass, MemberType mbrType, AccountClass accClass, AccMbrClassRelation tmp where tmp.memberClass.objid = mbrClass.objid and tmp.memberType.objid = mbrType.objid and tmp.accountClass.objid = accClass.objid and mbrType.objid=:memberType"
								+ KSPConstants.SS_OBJECT_KEY + "objid and mbrClass.objid=:memberClass" + KSPConstants.SS_OBJECT_KEY + "objid and accClass.objid=:accountClass"
								+ KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID);
				query.setParameter(QUERY_PARAM_ACCOUNT_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_ACCOUNT_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				query.setParameter(QUERY_PARAM_MEMBER_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_MEMBER_CLASS + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				query.setParameter(QUERY_PARAM_MEMBER_TYPE + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_MEMBER_TYPE + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID));
				
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM207_errorCode, "Üye Türü + Üye Tipi + Hesap Sınıfı ilişkilendirilmiş olmamalıdır");

			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {

				if ("".equals(spin.getAsString(QUERY_PARAM_OBJID)))
					throw new KSPException(ErrorConstants.TM88_errorCode, "Üye Türü + Üye Tipi + Hesap Sınıfı ilişkilendirilmiş olmalıdır");

				StringBuilder sqlStr = new StringBuilder();

				sqlStr.append("SELECT ");
				sqlStr.append(
						"" + CacheUtil.getGeneralParamByKeyCode(HINT_ACCSINMBR_CSDACCID, "/*+ index(aim I_ACCSINMBR_CSDACCID) */").getKeyValue() + " ");
				sqlStr.append("AMC.OBJID , ACC.OBJID , M.OBJID  ");
				sqlStr.append("FROM ACC_MBR_CLASS_RELATIONS AMC, ");
				sqlStr.append("ACCOUNTS ACC, ");
				sqlStr.append("ACCS_IN_MBRS AIM, ");
				sqlStr.append("MEMBERS M, ");
				sqlStr.append("MBR_TYPES_CLASSES MTC ");
				sqlStr.append("WHERE ACC.RECORD_STATUS = 'A' ");
				sqlStr.append("AND AIM.RECORD_STATUS = 'A' ");
				sqlStr.append("AND M.RECORD_STATUS = 'A' ");
				sqlStr.append("AND AMC.RECORD_STATUS = 'A' ");
				sqlStr.append("AND MTC.RECORD_STATUS = 'A' ");
				sqlStr.append("AND AIM.CSD_ACC_ID_OID = ACC.OBJID ");
				sqlStr.append("AND AIM.MBR_ID_OID = M.OBJID ");
				sqlStr.append("AND MTC.MBR_CLASS_CODE_OID = M.MBR_CLASS_CODE_OID ");
				sqlStr.append("AND MTC.MBR_TYPE_CODE_OID = M.MBR_TYPE_CODE_OID ");
				sqlStr.append("AND AMC.ACC_CLASS_OID = ACC.ACC_CLASS_OID ");
				sqlStr.append("AND AMC.MBR_TYPE_OID = MTC.MBR_TYPE_CODE_OID ");
				sqlStr.append("AND AMC.MBR_CLASS_OID = MTC.MBR_CLASS_CODE_OID ");
				sqlStr.append("AND AMC.OBJID = ? ");

				Connection conn = null;
				PreparedStatement pstmt = null;
				ResultSet result = null;
				try {
					conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
					pstmt = conn.prepareStatement(sqlStr.toString());

					pstmt.setString(1, spin.getAsString(QUERY_PARAM_OBJID));
					result = pstmt.executeQuery();

					if (result.next())
						throw new KSPException(ErrorConstants.TM208_errorCode, "Sistemde Üye Türü + Üye Tipi + Hesap Sınıfında açık hesap olmamalıdır");
				}
				finally {
					JdbcUtil.closeAll(conn, pstmt, result);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS34_VALIDATION_SERVICE)
	public static SP validateSS34(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> queryErrorCode;
			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {

				queryErrorCode = session.createQuery("select err from ErrorCode as err where err.errorCode=:errorCode");
				queryErrorCode.setParameter(QUERY_PARAM_ERROR_CODE, spin.getAsString(QUERY_PARAM_ERROR_CODE));

				if (!queryErrorCode.list().isEmpty())
					throw new KSPException(ErrorConstants.TM254_errorCode, "Tanımlanmak istenen hata kodu tanımlı olmamalıdır.");

				queryErrorCode = session.createQuery("select err from ErrorCode as err where err.errorDesc=:errorDesc");
				queryErrorCode.setParameter(QUERY_PARAM_ERROR_DESC, spin.getAsString(QUERY_PARAM_ERROR_DESC));

				if (!queryErrorCode.list().isEmpty())
					throw new KSPException(ErrorConstants.TM255_errorCode, "Hata kodu tanımı başka bir hata kodu tanımı ile aynı olmamalıdır.");
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				queryErrorCode = session.createQuery("select err from ErrorCode as err where err.errorDesc=:errorDesc and err.errorCode <> :errorCode");
				queryErrorCode.setParameter(QUERY_PARAM_ERROR_DESC, spin.getAsString(QUERY_PARAM_ERROR_DESC));
				queryErrorCode.setParameter(QUERY_PARAM_ERROR_CODE, spin.getAsString(QUERY_PARAM_ERROR_CODE));

				if (!queryErrorCode.list().isEmpty())
					throw new KSPException(ErrorConstants.TM255_errorCode, "Hata kodu tanımı başka bir hata kodu tanımı ile aynı olmamalıdır.");

			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {

				queryErrorCode = session.createQuery("select err from ErrorCode as err where err.errorCode=:errorCode");

				queryErrorCode.setParameter(QUERY_PARAM_ERROR_CODE, spin.getAsString(QUERY_PARAM_ERROR_CODE));

				if (queryErrorCode.list().isEmpty())
					throw new KSPException(ErrorConstants.TM256_errorCode, "Silinmek istenen hata kodu tanımlı olmalıdır.");

				// CORRBANK_ACC_TRANSACTIONS listesi
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select cat.errorCodeOid from ErrorCode as err, CorrBankAccTrans as cat ");
				queryBuilder.append(" where err.errorCode=:errorCode ");
				queryBuilder.append("   and cat.errorCodeOid=err.objid");
			 
				Query<?> query = session.createQuery (queryBuilder.toString());
				query.setParameter(QUERY_PARAM_ERROR_CODE, spin.getAsString(QUERY_PARAM_ERROR_CODE));

				if (!query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.TM257_errorCode, "Hata kodu sistemde diğer listelerde kullanılmamış olmalıdır.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS36_VALIDATION_SERVICE)
	public static SP validateSS36(SP spin) throws KSPException {
		try {

			
			Session session = HibernateUtil.getSession();
			Query<?> query;

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				query = session.createQuery("select inst from InstructionCode inst where inst.instCode=:instCode");
				query.setParameter(QUERY_PARAM_INST_CODE, spin.getAsString(QUERY_PARAM_INST_CODE));
				if (!query.list().isEmpty())
					throw new KSPException(TM258_errorCode, "Tanımlanmak istenen talimat kodu tanımlı olmamalıdır.");

				query = session.createQuery("select inst from InstructionCode inst where inst.instCodeDesc=:instCodeDesc");
				query.setParameter(QUERY_PARAM_INST_CODE_DESC, spin.getAsString(QUERY_PARAM_INST_CODE_DESC));
				
				if (!query.list().isEmpty())
					throw new KSPException(TM259_errorCode, "Talimat tanımı başka bir talimat kodu tanımı ile aynı olmamalıdır.");
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				query = session.createQuery("select inst from InstructionCode inst where inst.instCodeDesc=:instCodeDesc");
				query.setParameter(QUERY_PARAM_INST_CODE_DESC, spin.getAsString(QUERY_PARAM_INST_CODE_DESC));
				
				if (!query.list().isEmpty())
					throw new KSPException(TM259_errorCode, "Talimat tanımı başka bir talimat kodu tanımı ile aynı olmamalıdır.");
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				query = session.createQuery("select inst from InstructionCode inst where inst.instCode=:instCode");
				query.setParameter(QUERY_PARAM_INST_CODE, spin.getAsString(QUERY_PARAM_INST_CODE));

				if (query.list().isEmpty())
					throw new KSPException(TM260_errorCode, "Silinmek istenen talimat kodu tanımlı olmalıdır.");

				// Talimat Kodu sistemde diğer listelerde kullanılmamış
				// olmalıdır.

				// INSTRUCTIONS listesi
				StringBuilder queryBuilderIns = new StringBuilder();
				queryBuilderIns.append("select ins.instCodeOid from Instruction ins, InstructionCode inst ");
				queryBuilderIns.append(" where inst.instCode=:instCode ");
				queryBuilderIns.append("   and ins.instCodeOid=inst.objid");
				Query<?> queryIns = session.createQuery(queryBuilderIns.toString());

				queryIns.setParameter(QUERY_PARAM_INST_CODE, spin.getAsString(QUERY_PARAM_INST_CODE));

				// INC_INSTCODE_RELATIONS listesi
				StringBuilder queryBuilderInc = new StringBuilder();
				queryBuilderInc.append("select inst.objid ");
				queryBuilderInc.append("  from IncomeDefInstCodeRelation inct, InstructionCode inst ");
				queryBuilderInc.append(" where inst.instCode=:instCode ");
				queryBuilderInc.append("   and inct.instCodeOid=inst.objid");
				Query<?> queryInc = session.createQuery(queryBuilderInc.toString());

				queryInc.setParameter(QUERY_PARAM_INST_CODE, spin.getAsString(QUERY_PARAM_INST_CODE));

				if (!queryIns.list().isEmpty() || !queryInc.list().isEmpty())
					throw new KSPException(TM261_errorCode, "Talimat kodu sistemde diğer listelerde kullanılmamış olmalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS42_VALIDATION_SERVICE)
	public static SP validateSS42(SP spin) throws KSPException {
		try {
			
			Session session = HibernateUtil.getSession();
			Query<?> query;
			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {

				// Endeks kodu ENDEKSLER listesinde tanımlı olmamalıdır.
				query = session.createQuery("select MicEndeks from MicEndeks as MicEndeks where MicEndeks.endeksCode=:endeksCode ");
				query.setParameter(QUERY_PARAM_ENDEKS_CODE, spin.getAsString(QUERY_PARAM_ENDEKS_CODE));
				
				if (!query.list().isEmpty()) {
					throw new KSPException(TM269_errorCode, "Endeks kodu ENDEKSLER listesinde tanımlı olmamalıdır.");
				}
				else {
					// Endeks Kodu açıklaması başka bir endeks kodu açıklaması ile
					// aynı olmamalıdır.
					query = session.createQuery("select MicEndeks  from MicEndeks as MicEndeks where MicEndeks.endeksDesc=:endeksDesc");
					query.setParameter(QUERY_PARAM_ENDEKS_DESC, spin.getAsString(QUERY_PARAM_ENDEKS_DESC));
					
					if (!query.list().isEmpty()) {
						throw new KSPException(ErrorConstants.TM270_errorCode,
								"Endeks Kodu açıklaması başka bir endeks kodu açıklaması ile aynı olmamalıdır.");
					}
				}
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				boolean noChange = false;

				Query<MicEndeks> queryMicEndeks  = session.createQuery("select MicEndeks from MicEndeks as MicEndeks where MicEndeks.endeksCode=:endeksCode");

				queryMicEndeks.setParameter(QUERY_PARAM_ENDEKS_CODE, spin.getAsString(QUERY_PARAM_ENDEKS_CODE));
				if (queryMicEndeks.list().isEmpty()) {
					throw new KSPException(ErrorConstants.TM271_errorCode, "Endeks kodu ENDEKSLER listesinde tanımlı olmalıdır.");
				}
				else {
					MicEndeks updateMicEndeks = queryMicEndeks.list().get(0);
					if (updateMicEndeks.getEndeksDesc().trim().equals(spin.getAsString(QUERY_PARAM_ENDEKS_DESC))) {
						noChange = true;
					}
					queryMicEndeks = session.createQuery("select micEndeks from MicEndeks micEndeks");
					List<MicEndeks> list = queryMicEndeks.list();
					for (int i = 0; i < list.size() && !noChange; i++) {
						MicEndeks record = list.get(i);
						if (record.getEndeksDesc().trim().equals(spin.getAsString(QUERY_PARAM_ENDEKS_DESC))) {
							throw new KSPException(ErrorConstants.TM270_errorCode,
									"Endeks Kodu açıklaması başka bir endeks kodu açıklaması ile aynı olmamalıdır.");
						}
					}
				}
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {

				// Endeks kodu ENDEKSLER listesinde tanımlı olmalıdır.
				query = session.createQuery("select MicEndeks from MicEndeks as MicEndeks where MicEndeks.endeksCode=:endeksCode");
				query.setParameter(QUERY_PARAM_ENDEKS_CODE, spin.getAsString(QUERY_PARAM_ENDEKS_CODE));

				if (query.list().isEmpty()) {
					throw new KSPException(ErrorConstants.TM271_errorCode, "Endeks kodu ENDEKSLER listesinde tanımlı olmamalıdır.");
				}
				else {
					List<IsinEndeks> itl = CommonProcessUtil.getIsinEndeksDefinedFromMicEndeksCode(spin.getAsString(QUERY_PARAM_ENDEKS_CODE));

					if (!itl.isEmpty())
						throw new KSPException(ErrorConstants.TM446_errorCode, "Endeks kodu sistemde diğer listelerde kullanılmamış olmalıdır.");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS40_VALIDATION_SERVICE)
	public static SP validateSS40(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Hesap sınıfı tanımlı olmamalıdır.
				Query<?> query = session.createQuery("select acc from AccountClass as acc where acc.accClass=:accClass");
				query.setParameter(QUERY_PARAM_ACC_CLASS, spin.getAsString(QUERY_PARAM_ACC_CLASS));
				
				if (!query.list().isEmpty()) {
					throw new KSPException(TM265_errorCode, "Sınıf kodu SINIFLAR listesinde tanımlı olmamalıdır.");
				}
				else {
					// Hesap sınıfı açıklaması başka bir sınıf kodu açıklaması ile aynı olmamalıdır.
					Query<AccountClass> queryAccClass = session.createQuery("select accClass from AccountClass accClass");
					List<AccountClass> list = queryAccClass.list();
					for (AccountClass record : list) {
						if (record.getAccClassDesc().trim().equals(spin.getAsString(ACC_CLASS_DESC))) {
							throw new KSPException(TM266_errorCode, "Yeni girilen sınıf açıklaması başka bir sınıf kodu açıklaması ile aynı olmamalıdır.");
						}
					}
				}
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Hesap sınıfı tanımlı olmalıdır.
				AccountClass updateAccClass;
				Query<AccountClass> queryAccountClass = session.createQuery("select acc from AccountClass as acc where acc.accClass=:accClass");
				queryAccountClass.setParameter(QUERY_PARAM_ACC_CLASS, spin.getAsString(QUERY_PARAM_ACC_CLASS));
				List<AccountClass> listAccountClass = queryAccountClass.list();
				if (listAccountClass.isEmpty()) {
					throw new KSPException(TM267_errorCode, "Güncellenmek istenen hesap sınıfı tanımlı olmalıdır.");
				}
				else {
					updateAccClass = listAccountClass.get(0);
					if (!updateAccClass.getAccClassDesc().trim().equals(spin.getAsString(ACC_CLASS_DESC))) {
						// Hesap sınıfı açıklaması başka bir sınıf kodu açıklaması ile aynı olmamalıdır.
						Query<AccountClass> queryAccClass = session.createQuery("select accClass from AccountClass accClass");
						List<AccountClass> list = queryAccClass.list();
						for (AccountClass record : list) {
							if (record.getAccClassDesc().trim().equals(spin.getAsString(ACC_CLASS_DESC))) {
								throw new KSPException(TM266_errorCode, "Yeni girilen sınıf açıklaması başka bir sınıf kodu açıklaması ile aynı olmamalıdır.");
							}
						}
					}
				}
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// Hesap sınıfı tanımlı olmalıdır.
				Query<?> query = session.createQuery("select acc from AccountClass as acc where acc.accClass=:accClass");
				query.setParameter(QUERY_PARAM_ACC_CLASS, spin.getAsString(QUERY_PARAM_ACC_CLASS));
				
				if (query.list().isEmpty()) {
					throw new KSPException(TM267_errorCode, "Silinmek istenen hesap sınıfı tanımlı olmalıdır.");
				}
				else {
					// Hesap sınıfı Diğer Listelerde kullanılmamış olmalıdır.
					// ACC_MBR_CLASS_RELATIONS listesi
					StringBuilder queryAccMemBuilder = new StringBuilder();
					queryAccMemBuilder.append("select accMem.accountClass ");
					queryAccMemBuilder.append("  from AccountClass as accClass,AccMbrClassRelation as accMem ");
					queryAccMemBuilder.append(" where accClass.accClass=:accClass ");
					queryAccMemBuilder.append("   and accMem.accountClass=accClass.objid ");
					
					Query<?> queryAccMem = session.createQuery(queryAccMemBuilder.toString());
					queryAccMem.setParameter(QUERY_PARAM_ACC_CLASS, spin.getAsString(QUERY_PARAM_ACC_CLASS));

					// ACCOUNTS listesi
					StringBuilder queryAccBuilder = new StringBuilder();
					queryAccBuilder.append("select acc.accountClass ");
					queryAccBuilder.append("  from AccountClass as accClass,Account as acc ");
					queryAccBuilder.append(" where accClass.accClass=:accClass ");
					queryAccBuilder.append("   and acc.accountClass=accClass.objid ");
				 
					Query<?> queryAcc = session.createQuery(queryAccBuilder.toString());
					queryAcc.setParameter(QUERY_PARAM_ACC_CLASS, spin.getAsString(QUERY_PARAM_ACC_CLASS));

					// INCEXP_ACCCLASS
					// TRADE_INSTRUCTION_VIEW
					if (!queryAccMem.list().isEmpty()|| !queryAcc.list().isEmpty()) {
						throw new KSPException(TM268_errorCode, "Silinmek istenen hesap sınıfı kodu diğer listelerde kullanılmamış olmamalıdır.");
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS52_VALIDATION_SERVICE)
	public static SP validateSS52(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {

				// Hesap sınıfı tanımlı olmamalıdır.
				if (spin.getAsString(BANK_CODE).length() != 4)
					throw new KSPException(ErrorConstants.TM535_errorCode, "Banka Kodu bilgisi 4 karakter olmalıdır.");

				// Banka EFT kodu tanımlı olmamalıdır.
				Query<?> query = session.createQuery( "select bnk from Bank as bnk where bnk.bankCode =:bankCode");
				query.setParameter(BANK_CODE, spin.getAsString(BANK_CODE));
				
				if (!query.list().isEmpty()) {
					throw new KSPException(TM273_errorCode, "Eklenmek istenen Banka EFT Kodu tanımlı olmamalıdır.");
				}
				else {
					// Banka EFT kodu açıklaması başka bir EFT kodu açıklaması ile aynı olmamalıdır.
					Query<Bank> queryBank = session.createQuery("select bank from Bank bank ");
					List<Bank> list = queryBank.list();
					for (int i = 0; i < list.size(); i++) {
						Bank record = list.get(i);
						if (record.getBankName().trim().equals(spin.getAsString(BANK_NAME))) {
							throw new KSPException(TM274_errorCode, "Eklenmek istenen Banka EFT Kodu Açıklaması tanımlı olmamalıdır.");
						}
					}

				}

			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {

				// Banka EFT kodu tanımlı olmalıdır.
				Query<?> query = session.createQuery("select bnk from Bank as bnk where bnk.bankCode=:bankCode and bnk.bankName=:bankName");
				query.setParameter(BANK_CODE, spin.getAsString(BANK_CODE));
				query.setParameter(BANK_NAME, spin.getAsString(BANK_NAME));

				if (query.list().isEmpty()) {
					throw new KSPException(TM275_errorCode, "Silinmek istenen Banka EFT Kodu tanımlı olmalıdır.");
				}
				else {
					Query<?> queryObject = session.createQuery("select branch from BankBranch as branch, Bank as bnk where branch.bank.objid=bnk.objid and bnk.bankCode=:bankCode");
					queryObject.setParameter(BANK_CODE, spin.getAsString(BANK_CODE));

					if (!queryObject.list().isEmpty()) {
						throw new KSPException(TM276_errorCode, "Sistemde kayıtlı şube mevcut");
					}

					else {
						// Banka EFT Kodu ÜYE listesinde kullanılmamış olmalıdır.
						// MbrBankDetails listesi
						StringBuilder queryObjectBuilder = new StringBuilder();
						queryObjectBuilder.append("select bnkBranch.bank ");
						queryObjectBuilder.append("  from BankBranch bnkBranch, ");
						queryObjectBuilder.append("       Bank bnk, ");
						queryObjectBuilder.append("       MbrBankDetails BankDet ");
						queryObjectBuilder.append(" where bnkBranch.objid = BankDet.branch.objid  ");
						queryObjectBuilder.append("   and bnk.bankCode=:bankCode ");
						queryObjectBuilder.append("   and bnkBranch.bank.objid=bnk.objid");	
						
						queryObject = session.createQuery(queryObjectBuilder.toString());
						queryObject.setParameter(BANK_CODE, spin.getAsString(BANK_CODE));

						// Banka EFT Şube Kodu tanımlı olmamalıdır.
						if (!queryObject.list().isEmpty()) {
							throw new KSPException(TM277_errorCode, "Sistemde, BANKA_EFT_ŞUBE_KOD listesinde ilişkilendirilmiş kayıt olmamalı.");
						}
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS60_VALIDATION_SERVICE)
	public static SP validateSS60(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {

				List<ExchangeRate> exchRateList = CommonProcessUtil.getExchangeRateList(spin.getAsString("currency" + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID), spin.getAsString(CURRENCY_DATE));

				if (!exchRateList.isEmpty())
					throw new KSPException(ErrorConstants.TM678_errorCode,
							"Aynı tarih ve para birimi için daha önce EXCHANGE_RATES tablosuna girilmiş bir kayıt olmamalıdır.");

				if (null == CacheHelper.getCacheByOid(spin.getAsString("currency" + KSPConstants.SS_OBJECT_KEY + QUERY_PARAM_OBJID), Currency.class))
					throw new KSPException(TM170_errorCode, "Para birimi tanımlı olmalıdır. Eksik para kodu : {0}", new String[] { "" });
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {

				Query<?> query = session.createQuery("select er from ExchangeRate er where er.objid = :objid");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));
				if (query.list().isEmpty())
					throw new KSPException(TM680_errorCode,
							"Aynı tarih ve para birimi için daha önce EXCHANGE_RATES tablosuna girilmiş bir kayıt olmalıdır.");

				query = session.createQuery("select er from ExchangeRate er where er.objid = :currencyObjid and trunc(currencyDate) = :currencyDate");
				query.setParameter(QUERY_PARAM_CURRENCY_OBJID, spin.getAsString(QUERY_PARAM_CURRENCY_OBJID));
				query.setParameter(CURRENCY_DATE, new MKKDateTime(spin.getAsString(CURRENCY_DATE)).getTime());

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM678_errorCode,
							"Aynı tarih ve para birimi için daha önce EXCHANGE_RATES tablosuna girilmiş bir kayıt olmamalıdır.");

				if (null == CacheHelper.getCacheByOid(spin.getAsString(QUERY_PARAM_CURRENCY_OBJID), Currency.class))
					throw new KSPException(TM170_errorCode, "Para birimi tanımlı olmalıdır. Eksik para kodu : {0}", new String[] { "" });
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {

				Query<ExchangeRate> query = session.createQuery("select er from ExchangeRate er where er.objid = :objid");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));
				List<ExchangeRate> list = query.list();
				ExchangeRate exchRate = null;
				if (list.size() == 1) {
					exchRate = list.get(0);
				}
				if (null == exchRate)
					throw new KSPException(TM680_errorCode,
							"Aynı tarih ve para birimi için daha önce EXCHANGE_RATES tablosuna girilmiş bir kayıt olmalıdır.");

				if (!KSPConstants.STATUS_ACTIVE.equals(exchRate.getCurrency().getRecordStatus()))
					throw new KSPException(TM170_errorCode, "Para birimi tanımlı olmalıdır. Eksik para kodu:{0}",
							new String[] { exchRate.getCurrency().toString() });
			}
			CommonProcessUtil.callNotification(spin, "1", ErrorConstants._0000_errorCode, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS22_VALIDATION_SERVICE)
	public static SP validateSS22(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query;

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Vergi Dairesi kodu tanımlı olmamalıdır.
				query = session.createQuery("select taxOff from TaxOffice as taxOff where taxOff.taxOfficeCode=:taxOffCode and taxOff.source=:source");
				query.setParameter(QUERY_PARAM_TAX_OFF_CODE, spin.getAsString(QUERY_PARAM_TAX_OFFICE_CODE));
				query.setParameter(QUERY_PARAM_SOURCE, spin.getAsString(QUERY_PARAM_SOURCE));
 
				if (!query.list().isEmpty()) {
					throw new KSPException(TM234_errorCode, "Eklenmek istenen Vergi Dairesi Kodu tanımlı olmamalıdır.");
				}
				else {
					// Vergi Daire açıklaması başka bir Vergi Daire adının açıklaması ile aynı olmamalıdır.
					query = session.createQuery("select taxOff from TaxOffice taxOff where taxOff.taxOfficeDesc = :taxOfficeDesc");
					query.setParameter(QUERY_PARAM_TAX_OFFICE_DESC, spin.getAsString(QUERY_PARAM_TAX_OFFICE_DESC));
					
					if (!query.list().isEmpty())
						throw new KSPException(TM235_errorCode, "Yeni girilen Vergi Kodu açıklaması başka bir açıklama ile aynı olmamalıdır.");
				}
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Vergi Dairesi kodu tanımlı olmalıdır.
				TaxOffice updateTaxOff = session.get(TaxOffice.class, spin.getAsString(QUERY_PARAM_OBJID));
				if (updateTaxOff == null)
					throw new KSPException(TM236_errorCode, "Güncellenmek istenen Vergi Dairesi kodu tanımlı olmalıdır.");

				// Vergi Daire açıklaması başka bir Vergi Daire adının açıklaması ile aynı olmamalıdır.
				if (!updateTaxOff.getTaxOfficeDesc().trim().equals(spin.getAsString(QUERY_PARAM_TAX_OFFICE_DESC))) {
					query = session.createQuery("select taxOff from TaxOffice taxOff where taxOff.taxOfficeDesc = :taxOfficeDesc");
					query.setParameter(QUERY_PARAM_TAX_OFFICE_DESC, spin.getAsString(QUERY_PARAM_TAX_OFFICE_DESC));
					if (!query.list().isEmpty())
						throw new KSPException(TM235_errorCode, "Yeni girilen Vergi Dairesi açıklaması başka bir açıklama ile aynı olmamalıdır.");
				}
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// vergi dairesi diğer listelerde kullanılmamış olmalıdır.
				// INVESTORS_UPDATE listesi
				String taxOfficeCode = spin.getAsString(QUERY_PARAM_TAX_OFFICE_CODE);

			    query = session.createQuery("select invUp.newTaxDept, invUp.oldTaxDept from TaxOffice as taxOff,InvestorUpdate as invUp where taxOff.taxOfficeCode=:taxOffCode and (invUp.newTaxDept=taxOff.objid or invUp.oldTaxDept=taxOff.objid)");
				query.setParameter(QUERY_PARAM_TAX_OFF_CODE, taxOfficeCode);
				
				if (!query.list().isEmpty())
					throw new KSPException(TM237_errorCode, SILMEK_ISTENEN_VERDI_DAIRESI);

				// TEMP_INVESTORS listesi
				query = session.createQuery("select temp_inv.taxDept from TaxOffice as taxOff,TempInvestor as temp_inv where taxOff.taxOfficeCode=:taxOffCode and temp_inv.taxDept=taxOff.objid");
				query.setParameter(QUERY_PARAM_TAX_OFF_CODE, taxOfficeCode);
				
				if (!query.list().isEmpty())
					throw new KSPException(TM237_errorCode, SILMEK_ISTENEN_VERDI_DAIRESI);

				// INVESTORS listesi
				query = session.createQuery("select inv.taxDept from TaxOffice as taxOff,Investor as inv where taxOff.taxOfficeCode=:taxOffCode and inv.taxDept=taxOff.objid");
				query.setParameter(QUERY_PARAM_TAX_OFF_CODE, taxOfficeCode);
				
				if (!query.list().isEmpty())
					throw new KSPException(TM237_errorCode, SILMEK_ISTENEN_VERDI_DAIRESI);

				// MEMBERS listesi
				query = session.createQuery("select mem.taxoffice from TaxOffice as taxOff,Member as mem where taxOff.taxOfficeCode=:taxOffCode and mem.taxoffice=taxOff.objid");
				query.setParameter(QUERY_PARAM_TAX_OFF_CODE, taxOfficeCode);
				
				if (!query.list().isEmpty())
					throw new KSPException(TM237_errorCode, SILMEK_ISTENEN_VERDI_DAIRESI);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS24_VALIDATION_SERVICE)
	public static SP validateSS24(SP spin) throws KSPException {
		try {
			Query<?> query;
			Session session = HibernateUtil.getSession();

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Mic kodu tanımlı olmamalıdır.
				query = session.createQuery("select mic from Mic as mic where mic.mic=:mic");
				query.setParameter(QUERY_PARAM_MIC, spin.getAsString(QUERY_PARAM_MIC));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM238_errorCode, "Eklenmek istenen Mic Kodu tanımlı olmamalıdır.");

				// Mic kodu açıklaması başka bir Mic kodu açıklaması ile aynı olmamalıdır.
				query = session.createQuery("select mic from Mic as mic where mic.institution=:institution");
				query.setParameter(QUERY_PARAM_INSTITUTION, spin.getAsString(QUERY_PARAM_INSTITUTION));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM239_errorCode, "Yeni girilen mic açıklaması başka bir mic kodu açıklaması ile aynı olmamalıdır.");

				// Ülke Kodu Tanımlı Olmalıdır.
				query = session.createQuery("select mic from Mic as mic where mic.country=:country");
				query.setParameter(QUERY_PARAM_COUNTRY, spin.getAsString(QUERY_PARAM_COUNTRY));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM218_errorCode, ULKE_KODU_TANIMLI_OLMALIDIR);
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Mic kodu tanımlı olmalıdır.
				Mic updatedMic = HibernateUtil.getSession().get(Mic.class, spin.getAsString(QUERY_PARAM_OBJID));
				if (updatedMic == null)
					throw new KSPException(ErrorConstants.TM240_errorCode, "Güncellenmek istenen Mic Kodu tanımlı olmalıdır");

				if (!updatedMic.getInstitution().trim().equals(spin.getAsString(QUERY_PARAM_INSTITUTION))) {
					// Yeni girilen mic açıklaması başka bir mic kodu açıklaması ile aynı olmamalıdır
					query = session.createQuery("select mic from Mic mic where mic.institution = :institution");
					query.setParameter(QUERY_PARAM_INSTITUTION, spin.getAsString(QUERY_PARAM_INSTITUTION));
					if (!query.list().isEmpty())
						throw new KSPException(ErrorConstants.TM239_errorCode, "Yeni girilen mic açıklaması başka bir mic kodu açıklaması ile aynı olmamalıdır");

					// Ülke kodu tanımlı olmalıdır
					query = session.createQuery("select mic from Mic as mic where mic.country=:country");
					query.setParameter(QUERY_PARAM_COUNTRY, spin.getAsString(QUERY_PARAM_COUNTRY));

					if (query.list().isEmpty())
						throw new KSPException(ErrorConstants.TM218_errorCode, ULKE_KODU_TANIMLI_OLMALIDIR);
				}

			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// Mic kodu tanımlı olmalıdır.
				Mic deletedMic = HibernateUtil.getSession().get(Mic.class, spin.getAsString(QUERY_PARAM_OBJID));
				if (deletedMic == null)
					throw new KSPException(ErrorConstants.TM240_errorCode, "Silinmek istenen mic kodu tanımlı olmalıdır.");

				String micOid = deletedMic.getObjid();
				String mic = deletedMic.getMic();

				// MIC kodu sistemde diğer listelerde kullanılmamış olmalıdır
				if (!isMicDeleteable(micOid))
					throw new KSPException(ErrorConstants.TM241_errorCode, "Silinmek istenen mic tanımına bağlı settlement calender olmamalıdır.");

				SP mbrMicDefsSP = new SP();
				mbrMicDefsSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBR_MIC_DEFS);
				mbrMicDefsSP.put(PARAM_KEY_MIC, mic);
				mbrMicDefsSP = ServiceExecuter.execute(mbrMicDefsSP);
				if (mbrMicDefsSP.get(PARAM_KEY_EXIST).toBoolean())
					throw new KSPException(ErrorConstants.TM241_errorCode, "Silinmek istenen mic tanımına bağlı settlement calender olmamalıdır.");

				// EndeksPriorityParams kontrolü
				// #input:MIC
				// output : RESULT(true,false)
				SP endeksPrioSP = new SP();
				SP endeksPrioSPout;
				endeksPrioSP.setServiceName(MksServiceEnum.MKK_HC_IS_ENDEKS_PRI_PARAM_EXIST);
				endeksPrioSP.put(PARAM_KEY_MIC, mic);

				endeksPrioSPout = ServiceExecuter.execute(endeksPrioSP);
				endeksPrioSP.putAll(endeksPrioSPout);

				if (endeksPrioSPout.get(PARAM_KEY_RESULT).toBoolean())
					throw new KSPException(ErrorConstants.TM241_errorCode, "Silinmek istenen mic tanımına bağlı endeks priority olmamalıdır.");

				// SecPriorityParams kontrolü
				// #input:MIC
				// output : RESULT(true,false)
				SP secPrioSP = new SP();
				SP secPrioSPout;
				secPrioSP.setServiceName(MksServiceEnum.MKK_HC_IS_SEC_PRI_PARAM_EXIST);
				secPrioSP.put(PARAM_KEY_MIC, mic);

				secPrioSPout = ServiceExecuter.execute(secPrioSP);
				secPrioSP.putAll(secPrioSPout);

				if (secPrioSPout.get(PARAM_KEY_RESULT).toBoolean())
					throw new KSPException(ErrorConstants.TM241_errorCode, "Silinmek istenen mic tanımına bağlı sec priority olmamalıdır.");

				// MahsupUwInvestor kontrolü
				// #input:MIC
				// output : MAHSUP_EXIST(true,false)
				SP mahsupSP = new SP();
				SP mahsupSPout;
				mahsupSP.setServiceName(MksServiceEnum.MKK_HK_IS_MAHSUP_UW_INVESTOR_EXIST);
				mahsupSP.put(PARAM_KEY_MIC, mic);

				mahsupSPout = ServiceExecuter.execute(mahsupSP);
				mahsupSP.putAll(mahsupSPout);

				if (mahsupSPout.get(PARAM_KEY_MAHSUP_EXIST).toBoolean())
					throw new KSPException(ErrorConstants.TM241_errorCode, "Silinmek istenen mic tanımına bağlı mahsupUW Investors olmamalıdır.");

				if (CommonProcessUtil.isMicEndeksExist(mic))
					throw new KSPException(ErrorConstants.TM241_errorCode, "Silinmek istenen mic tanımına bağlı mic endeks olmamalıdır.");

				if (CommonProcessUtil.isIsinMicExist(mic))
					throw new KSPException(ErrorConstants.TM241_errorCode, "Silinmek istenen mic tanımına bağlı isin mic olmamalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS26_VALIDATION_SERVICE)
	public static SP validateSS26(SP spin) throws KSPException {
		try {
			Query<?> query;
			Session session = HibernateUtil.getSession();

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Xmarket kodu tanımlı olmamalıdır.
				query = session.createQuery("select xmarket from Xmarket as xmarket where xmarket.xmarketCode=:xmarketCode");
				query.setParameter("xmarketCode", spin.getAsString("xmarketCode"));

				if (!query.list().isEmpty())
					throw new KSPException(TM242_errorCode, "Eklenmek istenen Xmarket Kodu tanımlı olmamalıdır.");

				// Xmarket kodu açıklaması başka bir Xmarket kodu açıklaması ile aynı olmamalıdır.
				query = session.createQuery("select xmarket from Xmarket as xmarket where xmarket.xmarketDesc=:xmarketDesc");
				query.setParameter(QUERY_PARAM_XMARKET_DESC, spin.getAsString(QUERY_PARAM_XMARKET_DESC));

				if (!query.list().isEmpty())
					throw new KSPException(TM243_errorCode, "Yeni girilen xmarket açıklaması başka bir xmarket kodu açıklaması ile aynı olmamalıdır.");
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Xmarket kodu tanımlı olmalıdır.
				Xmarket updatedXmarket = HibernateUtil.getSession().get(Xmarket.class, spin.getAsString(QUERY_PARAM_OBJID));
				if (updatedXmarket == null)
					throw new KSPException(TM244_errorCode, "Güncellenmek istenen Xmarket kodu tanımlı olmalıdır.");

				if (!updatedXmarket.getXmarketDesc().trim().equals(spin.getAsString(QUERY_PARAM_XMARKET_DESC))) {
					// Xmarket kodu açıklaması başka bir Xmarket kodu açıklaması ile aynı olmamalıdır.
					query = session.createQuery("select x from Xmarket x where x.xmarketDesc = :xmarketDesc");
					query.setParameter(QUERY_PARAM_XMARKET_DESC, spin.getAsString(QUERY_PARAM_XMARKET_DESC));
					if (!query.list().isEmpty())
						throw new KSPException(TM243_errorCode, "Yeni girilen xmarket açıklaması başka bir xmarket açıklaması ile aynı olmamalıdır.");
				}
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// Xmarket kodu tanımlı olmalıdır.
				Xmarket deletedXmarket =  HibernateUtil.getSession().get(Xmarket.class, spin.getAsString(QUERY_PARAM_OBJID));
				if (deletedXmarket == null)
					throw new KSPException(TM244_errorCode, "Güncellenmek istenen Xmarket kodu tanımlı olmalıdır.");

				String xmarketOid = deletedXmarket.getObjid();

				// Xmarket Kodu diğer listelerde kullanılmamış olmalıdır.
				if (!isXMarketDeleteable(xmarketOid))
					throw new KSPException(ErrorConstants.TM245_errorCode, "Silinmek istenen xmarket tanımına bağlı settlement calender olmamalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SS70_TYPE_VALIDATION_SERVICE)
	public static SP validateSS70CommType(SP spin) throws KSPException {
		try {
			
			Session session = HibernateUtil.getSession();
			Query<?> query ;
			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Tip kodu tanımlı olmamalıdır.
				query = session.createQuery("select ect from ECCommodityType ect where ect.commCode = :commCode");
				query.setParameter(QUERY_PARAM_COMM_CODE, spin.getAsString(QUERY_PARAM_COMM_CODE));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US53_errorCode);

			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Güncellenmek istenen tiple, aynı durumda kayıt olmamalıdır.
				query = session.createQuery("select ect from ECCommodityType ect where ect.commCode = :commCode and ect.commDesc = :commDesc and status = :status and origin = :origin");
				query.setParameter(QUERY_PARAM_COMM_CODE, spin.getAsString(QUERY_PARAM_COMM_CODE));
				query.setParameter("commDesc", spin.getAsString("commDesc"));
				query.setParameter(QUERY_PARAM_STATUS, spin.getAsString(QUERY_PARAM_STATUS));
				query.setParameter(QUERY_PARAM_ORIGIN, spin.getAsString(QUERY_PARAM_ORIGIN));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US53_errorCode);

			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				Query<ECCommodityType> queryECCommodityType = session.createQuery("select ect from ECCommodityType ect where ect.objid = :objid");
				queryECCommodityType.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));

				if (!queryECCommodityType.list().isEmpty()) {
					ECCommodityType ect = queryECCommodityType.list().get(0);
					Query<ECIsinDetail> queryECIsinDetail = session.createQuery("select ect from ECIsinDetail ect where ect.commType.objid = :objid");
					queryECIsinDetail.setParameter(QUERY_PARAM_OBJID, ect.getObjid());
					// Silinmek istenen kaydın bilgileriyle tanımlı kıymet bulunmaktadır.
					if (!queryECIsinDetail.list().isEmpty())
						throw new KSPException(ErrorConstants.US59_errorCode);

				}
				// Silinmek istenen kayıt aktif olmalıdır.
				else
					throw new KSPException(ErrorConstants.US54_errorCode);

				// Silinmek istenen kıymet tipine ait aktif grup bulunmamalıdır.
				Query<ECCommGroup> queryECCommGroup = session.createQuery("select ect from ECCommGroup ect where ect.commType.objid = :objid ");
				queryECCommGroup.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));

				if (!queryECCommGroup.list().isEmpty())
					throw new KSPException(ErrorConstants.US56_errorCode);

				// Silinmek istenen kıymet tipine ait aktif sınıf bulunmaktadır.
				Query<ECCommClass> queryECCommClass = session.createQuery("select ect from ECCommClass ect where ect.commType.objid = :objid ");
				queryECCommClass.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));

				if (!queryECCommClass.list().isEmpty())
					throw new KSPException(ErrorConstants.US57_errorCode);

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	
	@MksService(serviceName = MksServiceEnum.SS70_CLASS_VALIDATION_SERVICE)
	public static SP validateSS70Class(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query;
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ect from ECCommClass ect ");
			queryBuilder.append(" where ect.classCode      = :classCode   ");
			queryBuilder.append("   and ect.classDesc      = :classDesc   ");
			queryBuilder.append("   and ect.commType.objid = :commTypeOid ");
			
			String processType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			
			if (!processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// Check code and desc
				checkTextContainsLowerCharacter(spin.getAsString(CLASS_CODE));
				checkTextContainsLowerCharacter(spin.getAsString(CLASS_DESC));
			}
			
			if (processType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Sınıf kodu tanımlı olmamalıdır.
				query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_CLASS_CODE    , spin.getAsString(CLASS_CODE));
				query.setParameter(QUERY_PARAM_CLASS_DESC    , spin.getAsString(CLASS_DESC));
				query.setParameter(QUERY_PARAM_COMM_TYPE_OID , spin.getAsString("commType$objid"));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US53_errorCode);
			}
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Güncellenmek istenen sınıfla, aynı durumda kayıt olmamalıdır.

				// Append status clause
				queryBuilder.append(" and ect.status = :status ");

				query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_CLASS_CODE    , spin.getAsString(CLASS_CODE));
				query.setParameter(QUERY_PARAM_CLASS_DESC    , spin.getAsString(CLASS_DESC));
				query.setParameter(QUERY_PARAM_COMM_TYPE_OID , spin.getAsString(QUERY_PARAM_COMM_TYPE_OBJ_ID));
				query.setParameter(QUERY_PARAM_STATUS        , spin.getAsString(QUERY_PARAM_STATUS));

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US53_errorCode);
			}
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				ECCommClass commClass = session.get(ECCommClass.class, spin.getAsString(QUERY_PARAM_OBJID));

				// Silinmek istenen kayıt aktif olmalıdır.
				if (commClass == null)
					throw new KSPException(ErrorConstants.US54_errorCode);

				query = session.createQuery("select ect from ECIsinDetail ect where ect.commClass.objid = :objid");
				query.setParameter(QUERY_PARAM_OBJID, commClass.getObjid());
				// Silinmek istenen kaydın bilgileriyle tanımlı kıymet bulunmamalıdır.
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US59_errorCode);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}


	@MksService(serviceName = MksServiceEnum.SS70_GROUP_VALIDATION_SERVICE)
	public static SP validateSS70Group(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query;
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ecg from ECCommGroup ecg ");
			queryBuilder.append(" where ecg.groupCode      = :groupCode   ");
			queryBuilder.append("   and ecg.groupDesc      = :groupDesc   ");
			queryBuilder.append("   and ecg.commType.objid = :commTypeOid ");
			
			String processType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			
			if (!processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// Check code and desc
				checkTextContainsLowerCharacter(spin.getAsString(GROUP_CODE));
				checkTextContainsLowerCharacter(spin.getAsString(GROUP_DESC));
			}
			
			if (processType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Grup kodu tanımlı olmamalıdır.
				query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_GROUP_CODE    , spin.getAsString(GROUP_CODE));
				query.setParameter(QUERY_PARAM_GROUP_DESC    , spin.getAsString(GROUP_DESC));
				query.setParameter(QUERY_PARAM_COMM_TYPE_OID , spin.getAsString("commType$objid"));
				
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US53_errorCode);
			}
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Append status clause
				queryBuilder.append(" and ecg.status = :status ");

				query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_GROUP_CODE    , spin.getAsString(GROUP_CODE));
				query.setParameter(QUERY_PARAM_GROUP_DESC    , spin.getAsString(GROUP_DESC));
				query.setParameter(QUERY_PARAM_COMM_TYPE_OID , spin.getAsString(QUERY_PARAM_COMM_TYPE_OBJ_ID));
				query.setParameter(QUERY_PARAM_STATUS        , spin.getAsString(QUERY_PARAM_STATUS));
				
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US53_errorCode);
			}
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				ECCommGroup commGroup = session.get(ECCommGroup.class, spin.getAsString(QUERY_PARAM_OBJID));
				
				// Silinmek istenen kayıt aktif olmalıdır.
				if(commGroup == null)
					throw new KSPException(ErrorConstants.US54_errorCode);
				
				query = session.createQuery("select ect from ECIsinDetail ect where ect.commGroup.objid = :objid");
				query.setParameter(QUERY_PARAM_OBJID, commGroup.getObjid());
				// Silinmek istenen kaydın bilgileriyle tanımlı kıymet bulunmamalıdır.
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US59_errorCode);

				// Silinmek istenen gruba ait alt grup bulunmamalıdır.
				query = session.createQuery("select ect from ECCommSubGroup ect where ect.group.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US58_errorCode);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}


	@MksService(serviceName = MksServiceEnum.SS70_SUB_GROUP_VALIDATION_SERVICE)
	public static SP validateSS70SubGroup(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query;
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ecsg from ECCommSubGroup ecsg ");
			queryBuilder.append(" where ecsg.subGroupCode = :subGroupCode ");
			queryBuilder.append("   and ecsg.subGroupDesc = :subGroupDesc ");
			queryBuilder.append("   and ecsg.group.objid  = :groupOid     ");

			String processType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			
			if (!processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				// Check code and desc
				checkTextContainsLowerCharacter(spin.getAsString(SUB_GROUP_CODE));
				checkTextContainsLowerCharacter(spin.getAsString(SUB_GROUP_DESC));
			}
						
			if (processType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				// Alt Grup kodu tanımlı olmamalıdır.
				query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_SUB_GROUP_CODE , spin.getAsString(SUB_GROUP_CODE));
				query.setParameter(QUERY_PARAM_SUB_GROUP_DESC , spin.getAsString(SUB_GROUP_DESC));
				query.setParameter(QUERY_PARAM_GROUP_OID      , spin.getAsString("groupObjid"));
				
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US53_errorCode);

			}
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {
				// Append status clause
				queryBuilder.append(" and ecsg.status = :status ");

				query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_SUB_GROUP_CODE , spin.getAsString(SUB_GROUP_CODE));
				query.setParameter(QUERY_PARAM_SUB_GROUP_DESC , spin.getAsString(SUB_GROUP_DESC));
				query.setParameter(QUERY_PARAM_GROUP_OID      , spin.getAsString("groupObjid"));
				query.setParameter(QUERY_PARAM_STATUS         , spin.getAsString(QUERY_PARAM_STATUS));
				
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US53_errorCode);

			}
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				ECCommSubGroup commSubGroup = session.get(ECCommSubGroup.class, spin.getAsString(QUERY_PARAM_OBJID));
				
				// Silinmek istenen kayıt aktif olmalıdır.
				if(commSubGroup == null)
					throw new KSPException(ErrorConstants.US54_errorCode);
				
				query = session.createQuery("select ect from ECIsinDetail ect where ect.commSubGroup.objid = :objid");
				query.setParameter(QUERY_PARAM_OBJID, commSubGroup.getObjid());
				// Silinmek istenen kaydın bilgileriyle tanımlı kıymet bulunmamalıdır.
				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.US59_errorCode);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;

	}
	
	@MksService(serviceName = MksServiceEnum.SS70_STORAGE_DATE_VALIDATION_SERVICE)
	public static SP validateSS70StorageDate(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String processType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);
			 List<String> exceptionalSecTypeList = Arrays.asList(CacheUtil.getGeneralParamValue(KSPConstants.SS70_STORAGE_DATE_SEC_TYPE_EXCEPTION, "").split(","));	
					 
			if (!processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				String firstStorageDateStr = spin.getAsString(QUERY_PARAM_FIRST_STORAGE_DATE);
				String period = spin.getAsString(QUERY_PARAM_PERIOD);
				if(StringUtils.isNotEmpty(firstStorageDateStr)) {
					MKKDateTime firstStorageDate = new MKKDateTime(firstStorageDateStr);
					if(firstStorageDate.getYear() > Integer.parseInt(period))
						throw new KSPException(ErrorConstants.US207_errorCode, "Hasat dönemi Depolama başlangıç tarihinden küçük olamaz.");
				}
			}

			Query<?> query;
			if (processType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT) || processType.equals(KSPConstants.SS_PROCESS_TYPE_UPDATE)) {

				if (isECCommStorageDateExist(spin))
					throw new KSPException(ErrorConstants.US53_errorCode);

				if (exceptionalSecTypeList.contains((HibernateUtil.getSession().get(SecType.class, spin.getAsString(QUERY_PARAM_SEC_TYPE_CODE_OID)).getSecTypeCode())) && StringUtil.isNullOrEmpty(spin.getAsString("commTypeObjid")))
					throw new KSPException(ErrorConstants.US320_errorCode, "Seçilen Kıymet Tipi için Tip/Çeşit/Bölge alanının doldurulması zorunludur.");

			}
			
			else if (processType.equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				query = session.createQuery("select esd from ECCommStorageDate esd where esd.objid = :objid");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));

				// Silinmek istenen kayıt aktif olmalıdır.
				if (query.list().isEmpty())
					throw new KSPException(ErrorConstants.US54_errorCode);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS62_VALIDATION_SERVICE)
	public static SP validateSS62(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			String mbrId = spin.getAsStringNotFound(PARAM_KEY_MBR_ID);
			String objid = spin.getAsStringNotFound(PARAM_KEY_OBJID);
			String regNo = spin.getAsStringNotFound(PARAM_KEY_REG_NO);

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				SP mbr = CommonProcessUtil.getMemberSP(mbrId, "");
				if (!mbr.existsKey(PARAM_KEY_MBR_OID)) {
					throw new KSPException(SS10_errorCode, "Uye kodu sistemde tanımlı değildir");
				}
			
				SP reg = CommonProcessUtil.getInvestorSP(regNo, "");
				if (!reg.existsKey(PARAM_KEY_INV_OID)) {
					throw new KSPException(SS12_errorCode, "Sicil No sistemde tanımlı değildir");
				}				
			}
			else if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				NotifExemption exemption = session.get(NotifExemption.class, objid);
				if (!StringUtils.equals(exemption.getOpStat(), "ON") || !StringUtils.equals(exemption.getState(), "A"))
					throw new KSPException(TM722_errorCode, "ABS muafiyet listesinde ON durumunda Aktif kaydı olmalıdır..");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;

	}

	@MksService(serviceName = MksServiceEnum.SS_GROSS_ACCOUNT_NOTIF_VALIDATION_SERVICE)
	public static SP validateGrossAccountNotif(SP spin) throws KSPException {
		try {
			String opType = spin.getAsString(KSPConstants.SS_PROCESS_TYPE);

			if (opType.equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				String registryNo = spin.getAsStringNotFound(PARAM_KEY_INVESTOR_REGISTRY_NO);

				if (StringUtils.isNotBlank(registryNo)) {
					if (new NewAccountNotif().getInvestorByRegNo(registryNo) == null)
						throw new KSPException(YB02_errorCode, "Yatırımcı sicil no sistemde tanımlı olmalıdır.");

					Query<?> query = HibernateUtil.getSession().createQuery("select newAccountNotif from NewAccountNotif newAccountNotif where newAccountNotif.investor.registryNo = :registryNo ");
					query.setParameter(QUERY_PARAM_REGISTRY_NO, Integer.parseInt(registryNo));
					if (!query.list().isEmpty())
						throw new KSPException(X008_errorCode, "Bu tanımlama zaten vardı.");
				}

				String startDate = spin.getAsStringNotFound(PARAM_KEY_REGISTRY_INSERT_DATE);
				String endDate = spin.getAsStringNotFound(PARAM_KEY_REGISTRY_DELETE_DATE);
				if (StringUtils.isNotBlank(startDate) && StringUtils.isNotBlank(endDate) && MKKDateTimeUtil.isAfterDate(new MKKDateTime(startDate), new MKKDateTime(endDate)))
					throw new KSPException(US62_errorCode, "Bitiş tarihi, başlangıç tarihinden büyük olmalıdır.");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;

	}

	private static boolean isMicDeleteable(String micOid) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();
			String strQuery = "select calendar.settlementDate from SettlementCalender calendar where calendar.micOid = :micOid";
			Query<?> query = session.createQuery(strQuery);
			query.setParameter(QUERY_PARAM_MIC_OID, micOid);
			query.setMaxResults(1);
			
			return query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return true;
	}

	private static boolean isXMarketDeleteable(String xmarketOid) throws KSPException {
		try {

			Session session = HibernateUtil.getSession();
			String strQuery = "select calendar.settlementDate from SettlementCalender calendar where calendar.marketOid = :xmarketOid";
			Query<?> query= session.createQuery(strQuery);
			query.setParameter(QUERY_PARAM_XMARKET_OID, xmarketOid);
			query.setMaxResults(1);

			return query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return true;
	}

	/**
	 * Üye kodu aracılığıyla üyeyi bulur
	 * 
	 * @param session
	 * @param mbrId üye kodu
	 * @return üye nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	public static MbrPortfolio getMbrPortfolio(String mbrId, String portfolioCode, String portfolioDesc) throws KSPException {
		try {
			MbrPortfolio mbrPortfolio = null;

			Session session = HibernateUtil.getSession();

			String sqlStr = "from MbrPortfolio as mp where mp.member.mbrId = :mbrId ";
			if (!"".equals(portfolioCode))
				sqlStr += " and mp.portfolioCode = :portfolioCode ";

			if (!"".equals(portfolioDesc))
				sqlStr += " and mp.portfolioDesc = :portfolioDesc ";

			Query<MbrPortfolio> query = session.createQuery(sqlStr);

			query.setParameter(QUERY_PARAM_MBR_ID, mbrId);
			if (!"".equals(portfolioCode))
				query.setParameter(QUERY_PARAM_PORTFOLIO_CODE, portfolioCode);
			if (!"".equals(portfolioDesc))
				query.setParameter(PROTFOLIO_DESC, portfolioDesc);
			List<MbrPortfolio> list = query.list();
			
			if (!list.isEmpty()) {
				mbrPortfolio = list.get(0);
			}
			return mbrPortfolio;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@MksService(serviceName = MksServiceEnum.SS76_VALIDATION_SERVICE)
	public static SP validateSS76(SP spin) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query;

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_DELETE)) {
				query = session.createQuery("select dpt from Department dpt,DepartmentsMsgFuncDesc dmf where dpt.departmentCode = :departmentCode and dpt.objid = dmf.department.objid");

				query.setParameter(QUERY_PARAM_DEPARTMENT_CODE, spin.getAsString(QUERY_PARAM_DEPARTMENT_CODE));

				if (!query.list().isEmpty())
					throw new KSPException(YT92_errorCode);

				query = session.createQuery("select dpt from Department dpt, MbrUser mu where  dpt.departmentCode = :departmentCode and dpt.objid = mu.departmentInfo.objid");

				query.setParameter(QUERY_PARAM_DEPARTMENT_CODE, spin.getAsString(QUERY_PARAM_DEPARTMENT_CODE));

				if (!query.list().isEmpty())
					throw new KSPException(YT93_errorCode);
			}

			if (spin.getAsString(KSPConstants.SS_PROCESS_TYPE).equals(KSPConstants.SS_PROCESS_TYPE_INSERT)) {
				query = session.createQuery("select dpt from Department dpt where dpt.departmentCode = :departmentCode ");
				query.setParameter(QUERY_PARAM_DEPARTMENT_CODE, spin.getAsString(QUERY_PARAM_DEPARTMENT_CODE));

				if (!query.list().isEmpty())
					throw new KSPException(YT96_errorCode);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
	
	private static void checkTextContainsLowerCharacter(String incomingValue) throws KSPException {
		if(StringUtils.isNotBlank(incomingValue) && isContainLowerCharacter(incomingValue))
			throw new KSPException(TH353_errorCode, "Kod ve Kod Açıklama alanlarında küçük harf girişi yapılamaz.");
	}
	
	private static boolean isContainLowerCharacter(String incomingValue) {
		Pattern pattern = Pattern.compile(LOWER_REGEX);
		Matcher matcher = pattern.matcher(incomingValue);
		return matcher.find();
	}
	
	@SuppressWarnings("unchecked")
	private static boolean isECCommStorageDateExist(SP spin) throws KSPException, DaoException {
		
		Session session = HibernateUtil.getSession();
		StringBuilder queryBuilder = new StringBuilder();
		
		queryBuilder.append("select esd from ECCommStorageDate esd            ");
		queryBuilder.append(" where esd.secTypeCodeOid = :secTypeCodeOid      ");
		queryBuilder.append("   and esd.period = :period                      ");

		if (spin.existsAndNotBlank("subGroupObjid"))
			queryBuilder.append("   and esd.subGroup.objid = :subGroupObjid   ");

		if (spin.existsAndNotBlank("groupObjid"))
			queryBuilder.append("   and esd.group.objid = :groupObjid         ");

		if (spin.existsAndNotBlank("commClassObjid"))
			queryBuilder.append("   and esd.commClass.objid = :commClassObjid ");

		if (spin.existsAndNotBlank("commTypeObjid"))
			queryBuilder.append("   and esd.commType.objid = :commTypeObjid   ");
		
		if (spin.existsAndNotBlank(QUERY_PARAM_OBJID))
			queryBuilder.append("   and objid != :objid  ");

		Query<ECCommStorageDate> query = session.createQuery(queryBuilder.toString());
		
		query.setParameter(QUERY_PARAM_SEC_TYPE_CODE_OID, spin.getAsString(QUERY_PARAM_SEC_TYPE_CODE_OID));
		query.setParameter(QUERY_PARAM_PERIOD, spin.getAsString(QUERY_PARAM_PERIOD));
		
		if (spin.existsAndNotBlank("subGroupObjid"))
			query.setParameter("subGroupObjid", spin.getAsString("subGroupObjid"));

		if (spin.existsAndNotBlank("groupObjid"))
			query.setParameter("groupObjid", spin.getAsString("groupObjid"));

		if (spin.existsAndNotBlank("commClassObjid"))
			query.setParameter("commClassObjid", spin.getAsString("commClassObjid"));

		if (spin.existsAndNotBlank("commTypeObjid"))
			query.setParameter("commTypeObjid", spin.getAsString("commTypeObjid"));
		
		if (spin.existsAndNotBlank(QUERY_PARAM_OBJID))
			query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(QUERY_PARAM_OBJID));
		
		return !query.list().isEmpty();
		
	}
}