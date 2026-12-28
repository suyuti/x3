package tr.com.mkk.ksp.account.internal;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADDRESS_LOG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_COUNTRY_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHR_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INST_CODE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_PASS_ARRIVAL_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_PASS_PRINT_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_PASS_SEND_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_REG_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_STATUS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MERSIS_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MULK_MBR_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POSTAL_BARCODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_POST_PRICE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REGISTRY_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STOCK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAX_OFF_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TBRUT_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMETTU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TKULLANILAN_BAKIYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TNET_ORAN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TRANS_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VL_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YK_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YK_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PASS_ARRIVAL_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PASS_PRINT_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_REGISTRY_NO_OID;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.NativeQuery;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * 
 * Yatırımcı kimlik bilgileri ile ilgili yardımcı fonksiyonları içerir.
 * 
 * @author fseyhan
 */

@Component(name = MksComponent.Account)
public class InvestorUtil implements KSPConstants, ErrorConstants {

	public static final String FIELD_REGISTRY_NO = "REGISTRY_NO";
	public static final String FIELD_BIRTH_DATE = "BIRTH_DATE";
	public static final String FIELD_BIRTH_PLACE = "BIRTH_PLACE";
	public static final String FIELD_BLOOD_TYPE = "BLOOD_TYPE";
	public static final String FIELD_CH_MBR_CODE = "CH_MBR_CODE";
	public static final String FIELD_CITY = "CITY";
	public static final String FIELD_COUNTRY = "COUNTRY";
	public static final String FIELD_FAMILY_ROW_NO = "FAMILY_ROW_NO";
	public static final String FIELD_FATHER_NAME = "FATHER_NAME";
	public static final String FIELD_FIRST_NAME = "FIRST_NAME";
	public static final String FIELD_FOREIGN_FLAG = "FOREIGN_FLAG";
	public static final String FIELD_GENDER = "GENDER";
	public static final String FIELD_GERCEK_TUZEL = "GERCEK_TUZEL";
	public static final String FIELD_IDENTITY_TYPE = "IDENTITY_TYPE";
	public static final String FIELD_ID_SERIAL = "ID_SERIAL";
	public static final String FIELD_ID_SERIAL_NO = "ID_SERIAL_NO";
	public static final String FIELD_ISSUED_AT = "ISSUED_AT";
	public static final String FIELD_INV_STAT = "INV_STAT";
	public static final String FIELD_LAST_NAME = "LAST_NAME";
	public static final String FIELD_MAIDEN_LAST_NAME = "MAIDEN_LAST_NAME";
	public static final String FIELD_MARITAL_STATUS = "MARITAL_STATUS";
	public static final String FIELD_MERNIS = "MERNIS";
	public static final String FIELD_MOTHER_NAME = "MOTHER_NAME";
	public static final String FIELD_NUFUS_KAYIT_ILCE = "NUFUS_KAYIT_ILCE";
	public static final String FIELD_NUFUS_KAYIT_IL = "NUFUS_KAYIT_IL";
	public static final String FIELD_NUFUS_KAYIT_MAH_KOY = "NUFUS_KAYIT_MAH_KOY";
	public static final String FIELD_REASON_OF_ISSUE = "REASON_OF_ISSUE";
	public static final String FIELD_REG_CREATOR_MEMBER = "REGISTRY_CREATOR_MEMBER";
	public static final String FIELD_REG_NO_DATE = "REG_NO_DATE";
	public static final String FIELD_REG_NO_UPDATE_DATE = "REG_NO_UPDATE_DATE";
	public static final String FIELD_RELIGION = "RELIGION";
	public static final String FIELD_ROW_NO = "ROW_NO";
	public static final String FIELD_SECTOR = "SECTOR";
	public static final String FIELD_SUB_SECTOR = "SUB_SECTOR";
	public static final String FIELD_SWIFT = "LEI";
	public static final String FIELD_TAX_DEPT = "TAX_DEPT";
	public static final String FIELD_TAX_NO = "TAX_NO";
	public static final String FIELD_OLD_TAX_NO = "OLD_TAX_NO";
	public static final String FIELD_TAX_PAYER_TYPE = "TAX_PAYER_TYPE";
	public static final String FIELD_TITLE = "TITLE";
	public static final String FIELD_TRD_REG_DATE = "TRD_REG_DATE";
	public static final String FIELD_TRD_REG_DEPT = "TRD_REG_DEPT";
	public static final String FIELD_TRD_REG_NO = "TRD_REG_NO";
	public static final String FIELD_VERILIS_TARIHI = "VERILIS_TARIHI";
	public static final String FIELD_VOLUME_NO = "VOLUME_NO";
	public static final String FIELD_QUALIFICATION_STAT = "QUALIFICATION_STAT";
	public static final String FIELD_MK_FLAG = "MK_FLAG";
	public static final String FIELD_MERSIS = "MERSIS";
	public static final String FIELD_MERSIS_TITLE = "MERSIS_TITLE";

	private static HashMap hmOpStat = new HashMap();

	{
		hmOpStat.put("A", "Normal, İşlem Yapılabilir");
		hmOpStat.put("P", "Kapalı");
		hmOpStat.put("S", "Üyede Geçici İşlem Yapamaz");
	}

	public synchronized static final InvLogFieldMapping getInvLogFieldMapping(String keyCode, String defaultValue) {
		InvLogFieldMapping fieldMapping = new InvLogFieldMappingModel().findByKeyCode(keyCode);
		if (null == fieldMapping) {
			fieldMapping = new InvLogFieldMapping();
			fieldMapping.setKeyCode(keyCode);
			fieldMapping.setValue(defaultValue);
		}
		return fieldMapping;
	}

	/**
	 * Make numeric 10 digit Tax No validation
	 * 
	 * @param taxNo
	 * @return
	 */
	public static boolean checkTaxNo(String taxNo) {
		if (taxNo == null) {
			return false;
		}

		// 10 digit numeric
		if (taxNo.matches("[0-9]{10}+")) {
			return true;
		}

		return false;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_ACC_BY_INV_OID <br>
	 * <b>Amac: </b>OID'si verilen yatırımcıya ait hesapları verir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>INV_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ACC_OID,MBR_ID,MBR_ACC_NO,PARTNER_PCT
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_OID)
	public SP getAccByInvOid(SP spBag) throws KSPException {

		Session session = null;
		ListIterator iter = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();
			String invOid = spBag.get("INV_OID").toString();// MKK SICIL
															// NUMARASI
			Query<?> query = session.createQuery(
					"select aim.account.objid,aim.memberByMbrIdOid.objid,aim.memberByMbrIdOid.mbrId,aim.mbrAccNo,accIdentity.partnerPct " +
							"from AccsInMbr aim ,AccountIdentity accIdentity  " +
							"where aim.account.objid = accIdentity.account.objid and " +
							"accIdentity.investor.objid = :invOid ");
			query.setParameter("invOid", invOid);
			iter = query.list().listIterator();
			for (int i = 0; iter.hasNext(); ++i) {
				Object[] currentRow = (Object[]) iter.next();
				oBag.put("LIST", i, "ACC_OID", currentRow[0].toString());
				oBag.put("LIST", i, "MBR_OID", currentRow[1].toString());
				oBag.put("LIST", i, "MBR_ID", currentRow[2].toString());
				oBag.put("LIST", i, "MBR_ACC_NO", currentRow[3].toString());
				oBag.put("LIST", i, "MBR_ACC_NO", currentRow[3].toString());
				oBag.put("LIST", i, "PARTNER_PCT", Double.parseDouble(currentRow[4].toString()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_WEB_CHECK_LOGIN <br>
	 * <b>Amac: </b>Hesap No ve sifreye(ALO_MKK_PASSWORD) 'e gore Web icin login <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ACCOUNT_NO,PASSWORD <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>REGISTRY_NO
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_CHECK_LOGIN)
	public SP checkWebLogin(SP spBag) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String accountNo = spBag.getAsString("ACCOUNT_NO");
			String password = spBag.getAsString("PASSWORD");
			Query<?> query = session.createQuery("select acc  from Accounts acc"
					+ " where acc.accountNo = :accountNo and "
					+ " acc.aloMKKPassword = :password");
			query.setParameter("accountNo", accountNo);
			query.setParameter("password", password);
			List list = query.list();
			SP outBag = new SP();
			if (list.size() > 0) {
				outBag.put("REGISTRY_NO", ((AccountIdentity) list.get(0)).getInvestor().getRegistryNo());
			}
			return outBag;
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "checkWebLogin >> error but ignored: " + e.getMessage());
		}
		return null;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_UPDATE_INVESTOR <br>
	 * <b>Amac: </b>Yatırımcının işlem yapma yetkisini günceller <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CRI_REG_NO,INV_STAT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_INVESTOR)
	public void updateInvestor(SP spin) throws KSPException {
		Session session = null;
		try {
			if (spin.existsKey("CRI_REG_NO") && spin.existsKey("INV_STAT")) {
				session = HibernateUtil.getSession();

				Query<Investor> query = session.createQuery("select inv from Investor as inv  where inv.registryNo	=:criRegisterNumber ");
				int regNo = spin.get("CRI_REG_NO").toInteger();
				query.setParameter("criRegisterNumber", regNo);
				List<Investor> list = query.list();
				if (list.size() > 0) {
					Investor inv = list.get(0);
					inv.setInvStat(spin.getAsString("INV_STAT"));
					session.update(inv);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}


	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_INFO)
	public SP getInvestorInfo(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String registryNo = spIn.getAsStringNotFound("REGISTRY_NO");
			String mernis = spIn.getAsStringNotFound("MERNIS");
			String taxNo = spIn.getAsStringNotFound("TAX_NO");

			if (StringUtils.isEmpty(registryNo) && StringUtils.isEmpty(mernis) && StringUtils.isEmpty(taxNo))
				throw new KSPException(ErrorConstants.YT021_errorCode, "Sicil No, TCKN veya Vergi No parametrelerinden biri dolu olmalıdır");
			
			// Build queryString
			StringBuilder investorQueryBuilder = new StringBuilder();
			investorQueryBuilder.append("select investor from Investor as investor");
			investorQueryBuilder.append(" where 1 = 1");
			if (spIn.existsKey("INV_STAT"))
				investorQueryBuilder.append(" and investor.invStat = :invStat");

			if (StringUtils.isNotBlank(registryNo))
				investorQueryBuilder.append(" and investor.registryNo = :registryNo");

			if (StringUtils.isNotBlank(mernis))
				investorQueryBuilder.append(" and investor.mernis = :mernis");

			if (StringUtils.isNotBlank(taxNo))
				investorQueryBuilder.append(" and investor.taxNo = :taxNo");

			Query<Investor> investorInfoQuery = session.createQuery(investorQueryBuilder.toString());
			investorInfoQuery.setMaxResults(1);

			if (spIn.existsKey("INV_STAT"))
				investorInfoQuery.setParameter("invStat", spIn.getAsString("INV_STAT"));

			if (StringUtils.isNotBlank(registryNo))
				investorInfoQuery.setParameter("registryNo", Integer.parseInt(registryNo));

			if (StringUtils.isNotBlank(mernis))
				investorInfoQuery.setParameter("mernis", new BigDecimal(mernis));

			if (StringUtils.isNotBlank(taxNo))
				investorInfoQuery.setParameter("taxNo", taxNo);

			// Execute query and return
			List<Investor> investorInfoList = investorInfoQuery.list();
			if (investorInfoList != null && investorInfoList.size() > 0) {
				Investor investor = investorInfoList.get(0);
				spOut.put("INV_OID", investor.getObjid());
				spOut.put("REG_NO", investor.getRegistryNo());
				spOut.put("TAX_NO", investor.getTaxNo());
				spOut.put("TITLE", investor.getTitle());
				spOut.put("MERNIS", investor.getMernis() != null ? investor.getMernis().toString() : "");
				spOut.put("FIRST_NAME", investor.getFirstName() == null ? "" : investor.getFirstName());
				spOut.put("LAST_NAME", investor.getLastName() == null ? "" : investor.getLastName());
				spOut.put("BIRTH_DATE", investor.getBirthDate());
				spOut.put("GERCEK_TUZEL", investor.getGercekTuzel());
				spOut.put("FOREIGN_FLAG", investor.getForeignFlg());
				spOut.put("TAX_PAYER_TYPE", investor.getTaxpayerType());
				spOut.put("INV_STAT", investor.getInvStat());
				spOut.put("FATHER_NAME", investor.getFatherName());
				spOut.put("TAX_DEPARTMENT", investor.getTaxDept());
				spOut.put("QUALIFICATION_STAT", investor.getQualificationStat());
				spOut.put("COUNTRY_CODE", investor.getCountry() != null ? investor.getCountry().getCountryCode() : "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}



	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INVESTOR_BY_OID <br>
	 * <b>Amac: </b>OID'si verilen yatırımcı bilgisini döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>OID veya INV_STAT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>REG_NO,TAX_NO,MERNIS,TITLE,FIRST_NAME,LAST_NAME TAX_PAYER_TYPE,FATHER_NAME,FOREIGN_FLAG,GERCEK_TUZEL,BIRTH_DATE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID)
	public static SP getInvestorByOid(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			session = HibernateUtil.getSession();

			String invOid = spBag.get("OID").toString();
			String invStat = spBag.existsKey("INV_STAT") ? spBag.getAsString("INV_STAT") : KSPConstants.AKTIF;
			if (invStat.equals(KSPConstants.HEPSI)) {
				invStat = "";
			}

			Query<?> query = session.createQuery("select inv from Investor as inv " +
					"where inv.objid 	= :invOid and " +
					"inv.invStat 		like :invStat");
			query.setParameter("invOid", invOid);
			query.setParameter("invStat", invStat + "%");
			List list = query.list();
			if (list.size() > 0) {
				Investor investor = (Investor) list.get(0);
				oBag.put("REG_NO", investor.getRegistryNo());// MKK SİCİL NO
				oBag.put("TAX_NO", investor.getTaxNo());// VERGİ KİMLİK NO
				oBag.put("MERNIS", investor.getMernis() != null ? investor.getMernis().toString() : "");
				oBag.put("TITLE", investor.getTitle());
				oBag.put("FIRST_NAME", investor.getFirstName());
				oBag.put("LAST_NAME", investor.getLastName());
				oBag.put("TAX_PAYER_TYPE", investor.getTaxpayerType());// mükellef
																		// türü
				oBag.put("FATHER_NAME", investor.getFatherName());
				oBag.put("FOREIGN_FLAG", investor.getForeignFlg());// yerli,
																	// yabancı
				oBag.put("GERCEK_TUZEL", investor.getGercekTuzel());// kimlik
																	// tipi
				oBag.put("BIRTH_DATE", investor.getGercekTuzel().equals(KSPConstants.KIMLIK_GERCEK) ? investor.getBirthDate() : "");
				HibernateUtil.evict(investor);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INVESTOR_BY_MERNIS <br>
	 * <b>Amac: </b>Mernise göre yatırımcı bilgisi döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MERNIS veya (INV_STAT,EHACIZ) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>INV_OID,REG_NO,TAX_NO,TITLE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MERNIS)
	public static SP getInvestorByMernis(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			BigDecimal mernis = spBag.get("MERNIS").toBigDecimal();
			String invStat = spBag.existsKey("INV_STAT") ? spBag.getAsString("INV_STAT") : KSPConstants.AKTIF;
			String birthDate = spBag.getAsStringNotFound("BIRTH_DATE");
			
			if (spBag.existsKey("INV_STAT")) {
				invStat = spBag.getAsString("INV_STAT");
				if (invStat.equals(HEPSI)) {
					invStat = "";
				}
			}
			else {
				invStat = AKTIF;
			}
			session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select inv                        ");
			queryBuilder.append("   from Investor as inv            ");
			queryBuilder.append("  where inv.mernis =: mernis       ");
			queryBuilder.append("    and inv.invStat like :invStat  ");
			
			if(StringUtils.isNotEmpty(birthDate))
				queryBuilder.append("and inv.birthDate =: birthDate ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter("mernis", mernis);
			query.setParameter("invStat", invStat + "%");
			
			if(StringUtils.isNotEmpty(birthDate))
				query.setParameter("birthDate", birthDate);
			
			List list = query.list();
			
			if (spBag.existsKey("EHACIZ")) {
				for (int i = 0; i < list.size(); i++) {
					Investor investor = (Investor) list.get(i);
					oBag.put("TABLE", i, "INV_OID", investor.getObjid());
					oBag.put("TABLE", i, "REG_NO", investor.getRegistryNo());
					oBag.put("TABLE", i, "TAX_NO", investor.getTaxNo());
					oBag.put("TABLE", i, "TITLE", investor.getTitle());
					HibernateUtil.evict(investor);
				}
			}
			else {
				if (list.size() == 1) {
					Investor investor = (Investor) list.get(0);
					oBag.put("INV_OID", investor.getObjid());
					oBag.put("REG_NO", investor.getRegistryNo());// MKK SİCİL NO
					oBag.put("TAX_NO", investor.getTaxNo());// VERGİ KİMLİK NO
					oBag.put("TITLE", investor.getTitle());
					oBag.put("MERNIS", (investor.getMernis() != null) ? investor.getMernis().toString() : "");
					oBag.put("FIRST_NAME", investor.getFirstName() == null ? "" : investor.getFirstName());
					oBag.put("LAST_NAME", investor.getLastName() == null ? "" : investor.getLastName());
					oBag.put("BIRTH_DATE", investor.getBirthDate());
					oBag.put("GERCEK_TUZEL", investor.getGercekTuzel());
					oBag.put("FOREIGN_FLAG", investor.getForeignFlg());// yerli,
																		// yabancı
					oBag.put("TAX_PAYER_TYPE", investor.getTaxpayerType());
					oBag.put("INV_STAT", investor.getInvStat());
					oBag.put("FATHER_NAME", investor.getFatherName());
					oBag.put("MOTHER_NAME", investor.getMotherName());
					oBag.put("TAX_DEPARTMENT", investor.getTaxDept());
					oBag.put("QUALIFICATION_STAT", investor.getQualificationStat());
					oBag.put(FIELD_MK_FLAG, investor.getMkFlag());
					HibernateUtil.evict(investor);
				}
				else if (list.size() > 1) {
					throw new KSPException(TM497_errorCode, "Yatırımcıya ait Tc kimlik numarasına birden fazla sicil numarası tanımlı");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INVESTOR_BY_TAX_NO <br>
	 * <b>Amac: </b>Vergi noya göre yatırımcı bilgisi döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>TAX_NO veya (INV_STAT,EHACIZ) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>INV_OID,REG_NO,TAX_NO,TITLE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_TAX_NO)
	public static SP getInvestorByTaxNo(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			String taxNo = spBag.get("TAX_NO").toString();
			String invStat = spBag.existsKey("INV_STAT") ? spBag.getAsString("INV_STAT") : KSPConstants.AKTIF;
			if (spBag.existsKey("INV_STAT")) {
				invStat = spBag.getAsString("INV_STAT");
				if (invStat.equals(HEPSI)) {
					invStat = "";
				}
			}
			else {
				invStat = AKTIF;
			}

			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor as inv " +
					"where inv.taxNo 	= :taxNo and " +
					"inv.invStat 		like :invStat");
			query.setParameter("taxNo", taxNo);
			query.setParameter("invStat", invStat + "%");
			List list = query.list();
			if (spBag.existsKey("EHACIZ")) {
				for (int i = 0; i < list.size(); i++) {
					Investor investor = (Investor) list.get(i);
					oBag.put("TABLE", i, "INV_OID", investor.getObjid());
					oBag.put("TABLE", i, "REG_NO", investor.getRegistryNo());
					oBag.put("TABLE", i, "TAX_NO", investor.getTaxNo());
					oBag.put("TABLE", i, "TITLE", investor.getTitle());
					oBag.put("TABLE", i, "GERCEK_TUZEL", investor.getGercekTuzel());
					oBag.put("TABLE", i, "FOREIGN_FLAG", investor.getForeignFlg());
					HibernateUtil.evict(investor);
				}
			}
			else {
				if (list.size() > 0) {
					Investor investor = (Investor) list.get(0);
					oBag.put("INV_OID", investor.getObjid());
					oBag.put("REG_NO", investor.getRegistryNo());// MKK SİCİL NO
					oBag.put("TAX_NO", investor.getTaxNo());// VERGİ KİMLİK NO
					oBag.put("TITLE", investor.getTitle());
					oBag.put("MERNIS", (investor.getMernis() != null) ? investor.getMernis().toString() : "");
					oBag.put("FIRST_NAME", investor.getFirstName() == null ? "" : investor.getFirstName());
					oBag.put("LAST_NAME", investor.getLastName() == null ? "" : investor.getLastName());
					oBag.put("BIRTH_DATE", investor.getBirthDate());
					oBag.put("GERCEK_TUZEL", investor.getGercekTuzel());
					oBag.put("FOREIGN_FLAG", investor.getForeignFlg());// yerli,
																		// yabancı
					oBag.put("TAX_PAYER_TYPE", investor.getTaxpayerType());
					oBag.put("INV_STAT", investor.getInvStat());
					oBag.put("FATHER_NAME", investor.getFatherName());
					oBag.put("TAX_DEPARTMENT", investor.getTaxDept());
					oBag.put("QUALIFICATION_STAT", investor.getQualificationStat());
					HibernateUtil.evict(investor);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INVESTOR_BY_REGNO <br>
	 * <b>Amac: </b>MKK Sicil numarası verilen yatırımcıyı döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CRI_REG_NO veya INV_STAT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>INV_OID,TAX_NO,TITLE,FIRST_NAME,LAST_NAME, MERNIS,BIRTH_DATE,BIRTH_PLACE,GENDER,FATHER_NAME,MOTHER_NAME, IDENTITY_TYPE,
	 * VOLUME_NO,KUTUK,SIRA_NO,NUF_KAY_MAH_KOY,NUF_KAY_ILCE,NUF_KAY_IL,COUNTRY REGISTRY_NO,INV_STAT,GERCEK_TUZEL,FOREIGN_FLAG,TAX_PAYER_TYPE,TAX_DEPT, TAX_DEPT,SWIFT_BIC,COUNTRY_CODE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO)
	public static SP getInvestorByRegNo(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			int criRegisterNumber = spBag.get("CRI_REG_NO").toInteger();
			String invStat = spBag.existsKey("INV_STAT") ? spBag.getAsString("INV_STAT") : KSPConstants.AKTIF;
			String birthDate = spBag.getAsStringNotFound("BIRTH_DATE");
			
			if (spBag.existsKey("INV_STAT")) {
				invStat = spBag.getAsString("INV_STAT");
				if (invStat.equals(HEPSI)) {
					invStat = "";
				}
			}
			else {
				invStat = AKTIF;
			}
			session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select inv                                ");
			queryBuilder.append("from Investor as inv                      ");
			queryBuilder.append("where inv.registryNo = :criRegisterNumber ");
			queryBuilder.append("and inv.invStat like :invStat             ");
			
			if(StringUtils.isNotEmpty(birthDate))
				queryBuilder.append("and inv.birthDate = :birthDate        ");
			
			
			Query<?> query = session.createQuery(queryBuilder.toString());
					
			query.setParameter("criRegisterNumber", criRegisterNumber);
			query.setParameter("invStat", invStat + "%");
			
			if(StringUtils.isNotEmpty(birthDate))
				query.setParameter("birthDate", birthDate);
			
			List list = query.list();
			if (list.size() > 0) {
				Investor investor = (Investor) list.get(0);
				oBag.put("INV_OID", investor.getObjid());
				oBag.put("TAX_NO", investor.getTaxNo());
				oBag.put("TITLE", investor.getTitle() == null ? "" : investor.getTitle());
				oBag.put("FIRST_NAME", investor.getFirstName());
				oBag.put("LAST_NAME", investor.getLastName());
				oBag.put("MERNIS", investor.getMernis());
				oBag.put("BIRTH_DATE", investor.getBirthDate());
				oBag.put("BIRTH_PLACE", investor.getBirthPlace());
				oBag.put("GENDER", investor.getGender());
				oBag.put("FATHER_NAME", investor.getFatherName());
				oBag.put("MOTHER_NAME", investor.getMotherName());
				oBag.put("IDENTITY_TYPE", investor.getIdentityType());
				oBag.put("VOLUME_NO", investor.getVolumeNo());
				oBag.put("KUTUK", investor.getRowNo());
				oBag.put("SIRA_NO", investor.getFamilyRowNo());
				oBag.put("NUF_KAY_MAH_KOY", investor.getNufKayitMahKoy());
				oBag.put("NUF_KAY_ILCE", investor.getNufKayitIlce());
				oBag.put("NUF_KAY_IL", investor.getNufKayitIl());
				oBag.put("COUNTRY", (investor.getCountry() != null) ? investor.getCountry().getCountryCode() : "");
				oBag.put("REGISTRY_NO", investor.getRegistryNo());
				oBag.put("REG_NO", investor.getRegistryNo());
				oBag.put("INV_STAT", investor.getInvStat());
				oBag.put("GERCEK_TUZEL", investor.getGercekTuzel());
				oBag.put("FOREIGN_FLAG", investor.getForeignFlg());// yerli,
																	// yabancı
				oBag.put("TAX_PAYER_TYPE", investor.getTaxpayerType());
				oBag.put("TAX_DEPT", investor.getTaxDept());
				oBag.put("TAX_DEPT", investor.getTaxDept());
				oBag.put("SWIFT_BIC", investor.getLei());
				oBag.put("COUNTRY_CODE", investor.getCountry() != null ? investor.getCountry().getCountryCode() : "");
				oBag.put("MARITAL_STATUS", investor.getMaritalStat());
				oBag.put("QUALIFICATION_STAT", investor.getQualificationStat());
				HibernateUtil.evict(investor);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO <br>
	 * <b>Amac: </b>Hesaba ait yatırımcıları döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MEMBER_ID, ACC_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>INV_OID,FIRST_NAME,LAST_NAME,REG_NO,TITLE,GERCEK_TUZEL, FOREIGN_FLAG,TAX_PAYER_TYPE,PARTNER_PCT,ACC_PARTNERSHIP_TYPE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_MBR_ACCNO)
	public SP getInvestorsByMbrAccNo(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			String mbrId = spBag.get("MEMBER_ID").toString();
			String accNo = spBag.get("ACC_NO").toString();
			session = HibernateUtil.getSession();

			Account account = null;
			Query<?> query = session.createQuery("select aim.account from AccsInMbr aim, Member mbr " +
					"where 	 aim.mbrAccNo 	= :accNo and " +
					"aim.memberByMbrIdOid.objid	= mbr.objid and mbr.mbrId = :mbrId ");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrId", mbrId);

			List list = query.list();
			if (list.size() != 0) {
				account = (Account) list.get(0);
			}

			if (account != null) {
				query = session.createQuery("select accIdentity  from AccountIdentity as accIdentity " +
						"where accIdentity.account.objid = :accObjId order by accIdentity.investor.registryNo");
				query.setParameter("accObjId", account.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); ++i) {
					AccountIdentity accIdentity = (AccountIdentity) list.get(i);
					Investor investor = accIdentity.getInvestor();

					oBag.put("LIST", i, "INV_OID", investor.getObjid());
					oBag.put("LIST", i, "REG_NO", investor.getRegistryNo());
					oBag.put("LIST", i, "MERNIS", (investor.getMernis() != null) ? investor.getMernis().toString() : "");
					oBag.put("LIST", i, "TAX_NO", investor.getTaxNo());
					oBag.put("LIST", i, "FIRST_NAME", investor.getFirstName() == null ? "" : investor.getFirstName());
					oBag.put("LIST", i, "LAST_NAME", investor.getLastName() == null ? "" : investor.getLastName());
					oBag.put("LIST", i, "TITLE", investor.getTitle() == null ? "" : investor.getTitle());
					oBag.put("LIST", i, "BIRTH_DATE", investor.getBirthDate());
					oBag.put("LIST", i, "GERCEK_TUZEL", investor.getGercekTuzel());
					oBag.put("LIST", i, "FOREIGN_FLAG", investor.getForeignFlg());// yerli,
																					// yabancı
					oBag.put("LIST", i, "TAX_PAYER_TYPE", investor.getTaxpayerType());
					oBag.put("LIST", i, "PARTNER_PCT", accIdentity.getPartnerPct());
					oBag.put("LIST", i, "INV_STAT", investor.getInvStat());
					oBag.put("LIST", i, "ACC_PARTNERSHIP_TYPE", account.getAccPartnershipType());
					oBag.put("LIST", i, "ACC_TYPE", account.getAccType());
					if (account.getAccType() != null && account.getAccType().equals(HESAP_TIPI_NAMA))
						oBag.put("LIST", i, "JOINT_ACC", account.getJointAcc());
					oBag.put("LIST", i, "FATHER_NAME", investor.getFatherName());
					oBag.put("LIST", i, "TAX_DEPARTMENT", investor.getTaxDept());
					oBag.put("LIST", i, "QUALIFICATION_STAT", investor.getQualificationStat());
					HibernateUtil.evict(accIdentity);
					HibernateUtil.evict(investor);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INVESTOR_BY_ACC_OID <br>
	 * <b>Amac: </b>Hesaba ait yatırımcıları döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ACC_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>INV_OID,FIRST_NAME,LAST_NAME,REG_NO,MERNIS,TAX_NO,TITLE, GERCEK_TUZEL,TAX_PAYER_TYPE,FOREIGN_FLAG,PARTNER_PCT,TAX_DEPT,JOINT_ACC
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_ACC_OID)
	public static SP getInvestorsByAccOid(SP spBag) throws KSPException {
		SP oBag = new SP();
		try {
			String accOid = spBag.get("ACC_OID").toString();
			Session session = HibernateUtil.getSession();
			Query<AccountIdentity> query = session.createQuery("select accIdentity from AccountIdentity as accIdentity where accIdentity.account.objid = :accOid");
			query.setParameter("accOid", accOid);
			List<AccountIdentity> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				AccountIdentity ai = list.get(i);
				Investor investor = ai.getInvestor();
				oBag.put("LIST", i, "INV_OID", investor.getObjid());
				oBag.put("LIST", i, "FIRST_NAME", investor.getFirstName() == null ? "" : investor.getFirstName());
				oBag.put("LIST", i, "LAST_NAME", investor.getLastName() == null ? "" : investor.getLastName());
				oBag.put("LIST", i, "REG_NO", investor.getRegistryNo());
				oBag.put("LIST", i, "MERNIS", investor.getMernis() != null ? investor.getMernis().toString() : "");
				oBag.put("LIST", i, "TAX_NO", investor.getTaxNo());// VERGİ KİMLİK NO
				oBag.put("LIST", i, "ID_SERIAL_NO", investor.getIdSerialNo());// Kimlik Seri No
				oBag.put("LIST", i, "TITLE", investor.getTitle() == null ? "" : investor.getTitle());
				oBag.put("LIST", i, "GERCEK_TUZEL", investor.getGercekTuzel());
				oBag.put("LIST", i, "TAX_PAYER_TYPE", investor.getTaxpayerType());// mükellef türü
				oBag.put("LIST", i, "FOREIGN_FLAG", investor.getForeignFlg());// yerli, yabancı
				oBag.put("LIST", i, "PARTNER_PCT", ai.getPartnerPct());
				oBag.put("LIST", i, "TAX_DEPT", investor.getTaxDept());
				oBag.put("LIST", i, "JOINT_ACC", ai.getAccount().getJointAcc());
				oBag.put("LIST", i, "QUALIFICATION_STAT", investor.getQualificationStat());
				HibernateUtil.evict(investor);
				HibernateUtil.evict(ai);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return oBag;
	}

	/**
	 * <br>
	 * <b>Amac: </b>Hesaba ait yatırımcı sayısını döner <br>
	 * <b>Spect: </b>-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	public static int getInvestorsCount(String mbrId, String accNo) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			int count = 0;

			Account account = null;
			Query<?> query = session.createQuery("select aim.account from AccsInMbr aim, Member mbr " +
					"where 	 aim.mbrAccNo 	= :accNo and " +
					"aim.memberByMbrIdOid.objid	= mbr.objid and mbr.mbrId = :mbrId ");
			query.setParameter("accNo", accNo);
			query.setParameter("mbrId", mbrId);

			List list = query.list();

			if (list.size() > 0) {
				account = (Account) list.get(0);
			}

			if (account != null) {
				query = session.createQuery("select count(accIdentity.investor.objid) from AccountIdentity as accIdentity " +
						"where accIdentity.account.objid = :accObjId");
				query.setParameter("accObjId", account.getObjid());
				list = query.list();
				if (list.size() > 0) {
					count = Integer.parseInt(list.get(0).toString());
				}
			}

			return count;
		}
		catch (Exception e) {
			throw new KSPException(e);
		}
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_ACC_BY_INV_REGNO <br>
	 * <b>Amac: </b> MKK sicil numarası verilen yatırımcıya ait hesapları verir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>CRI_REG_NO, (MBR_ID, MBR_OID,MBR_CLASS_CODE,INV_STAT) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ACC_OID, PARTNER_PCT,MBR_OID,MBR_ID, JOINT_ACC,MBR_ACC_NO,MBR_IVR_CODE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO)
	public SP getAccByInvRegNo(SP spBag) throws KSPException {

		Session session = null;
		SP oBag = new SP();
		try {
			Query<?> query = null;

			String sqlStr = "";

			int criRegisterNumber = spBag.get("CRI_REG_NO").toInteger();// MKK
																			// SICIL
																			// NUMARASI
			String mbrId = spBag.existsKey("MBR_ID") ? spBag.get("MBR_ID").toString() : "";
			String mbrOid = spBag.existsKey("MBR_OID") ? spBag.get("MBR_OID").toString() : "";
			String mbrClassCode = spBag.existsKey("MBR_CLASS_CODE") ? spBag.get("MBR_CLASS_CODE").toString() : "";
			String invStat = spBag.existsKey("INV_STAT") ? spBag.getAsString("INV_STAT") : KSPConstants.AKTIF;
			if (spBag.existsKey("INV_STAT")) {
				invStat = spBag.getAsString("INV_STAT");
				if (invStat.equals(HEPSI)) {
					invStat = "";
				}
			}
			else {
				invStat = AKTIF;
			}
			session = HibernateUtil.getSession();

			sqlStr = "select accIdentity.account.objid ,accIdentity.partnerPct, " +
					"aim.memberByMbrIdOid.objid, aim.memberByMbrIdOid.mbrId, " +
					"accIdentity.account.jointAcc,aim.mbrAccNo, aim.memberByMbrIdOid.ivrCode, aim.memberByMbrIdOid.title " +
					"from AccountIdentity as accIdentity, AccsInMbr as aim " +
					"where accIdentity.investor.registryNo = :criRegisterNumber " +
					"and accIdentity.investor.invStat like :invStat " +
					"and accIdentity.account.objid = aim.account.objid " +
					"and accIdentity.member.objid =aim.memberByMbrIdOid.objid ";

			if (!"".equals(mbrId))
				sqlStr += "and aim.memberByMbrIdOid.mbrId=:mbrId ";
			if (!"".equals(mbrOid))
				sqlStr += "and aim.memberByMbrIdOid.objid=:mbrOid ";
			if (!"".equals(mbrClassCode))
				sqlStr += "and aim.memberByMbrIdOid.memberClass.mbrClassCode =:mbrClassCode ";

			sqlStr += "order by aim.memberByMbrIdOid.mbrId,aim.mbrAccNo ";

			query = session.createQuery(sqlStr);
			query.setParameter("criRegisterNumber", criRegisterNumber);
			query.setParameter("invStat", invStat + "%");
			if (!"".equals(mbrId))
				query.setParameter("mbrId", mbrId);
			if (!"".equals(mbrOid))
				query.setParameter("mbrOid", mbrOid);
			if (!"".equals(mbrClassCode))
				query.setParameter("mbrClassCode", mbrClassCode);

			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Object[] row = (Object[]) list.get(i);
				oBag.put("LIST", i, "ACC_OID", (String) row[0]);
				oBag.put("LIST", i, "PARTNER_PCT", Double.parseDouble(row[1].toString()));
				oBag.put("LIST", i, "MBR_OID", (String) row[2]);
				oBag.put("LIST", i, "MBR_ID", (String) row[3]);
				oBag.put("LIST", i, "JOINT_ACC", (String) row[4]);
				oBag.put("LIST", i, "MBR_ACC_NO", (String) row[5]);
				oBag.put("LIST", i, "MBR_IVR_CODE", (String) row[6]);
				oBag.put("LIST", i, "MBR_TITLE", (String) row[7]);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_WEB_GET_ACC_BY_INV_REGNO_AND_MBR_ID <br>
	 * <b>Amac: </b>MKK sicil numarası, üye kodu verilen yatırımcıya ait hesapları verir <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO, MBR_ID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>ACC_NO
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_WEB_GET_ACC_BY_INV_REGNO_AND_MBR_ID)
	public SP getAccByInvRegNoForWEB(SP spBag) throws KSPException {

		Session session = null;
		SP oBag = new SP();
		try {
			Query<?> query = null;
			String criRegisterNumber = spBag.get("REGISTRY_NO").toString();// MKK
																			// SICIL
																			// NUMARASI
			String mbrId = spBag.existsKey("MBR_ID") ? spBag.get("MBR_ID").toString() : "";

			String invStat = spBag.existsKey("INV_STAT") ? spBag.getAsString("INV_STAT") : KSPConstants.AKTIF;
			if (spBag.existsKey("INV_STAT")) {
				invStat = spBag.getAsString("INV_STAT");
				if (invStat.equals(HEPSI)) {
					invStat = "";
				}
			}
			else {
				invStat = AKTIF;
			}

			session = HibernateUtil.getSession();
			query = session.createQuery("select aim.memberByMbrIdOid.mbrId, aim.memberByMbrIdOid.objid , aim.account.objid , " +
					" aim.mbrAccNo,  accIdentity.account.openingDate,accIdentity.account.accBannedStat, " +
					" accIdentity.account.accOpStat, accIdentity.account.jointAcc, accIdentity.account.accPartnershipType, " +
					" aim.memberByMbrIdOid.memberStatus.mbrStatusCode, aim.memberByMbrIdOid.title " +
					" from AccountIdentity as accIdentity, AccsInMbr as aim " +
					" where accIdentity.investor.registryNo = :criRegisterNumber and " +
					" accIdentity.investor.invStat like :invStat and " +
					" accIdentity.account.objid = aim.account.objid and " +
					" aim.memberByMbrIdOid.mbrId like :mbrId ");
			query.setParameter("criRegisterNumber", Integer.parseInt(criRegisterNumber));
			query.setParameter("mbrId", mbrId + "%");
			query.setParameter("invStat", invStat + "%");
			List list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Object[] row = (Object[]) list.get(i);
				oBag.put("LIST", i, "MBR_ID", (String) row[0]);
				oBag.put("LIST", i, "MBR_OID", (String) row[1]);
				oBag.put("LIST", i, "MBR_ACC_NO_OID", (String) row[2]);
				oBag.put("LIST", i, "MBR_ACC_NO", (String) row[3]);
				oBag.put("LIST", i, "OPENING_DATE", (String) row[4]);
				oBag.put("LIST", i, "ACC_BANNED_STAT", (String) row[5]);
				oBag.put("LIST", i, "ACC_OP_STAT", (String) row[6]);
				oBag.put("LIST", i, "JOINT_ACC", (String) row[7]);
				oBag.put("LIST", i, "ACC_PARTNERSHIP_TYPE", (String) row[8]);
				oBag.put("LIST", i, "MBR_STATUS_CODE", (String) row[9]);
				oBag.put("LIST", i, "MBR_TITLE", (String) row[10]);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_UPDATE_INV_PASSWD_REQ <br>
	 * <b>Amac: </b>MKK sicil sifre talep objid'isini alır. InvRegPasswdReq döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>INV_REG_OID, INV_PASS_PRINT_STAT(ops), INV_PASS_SEND_STAT(ops), INV_PASS_ARRIVAL_STAT(ops), POSTAL_BARCODE(ops) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_UPDATE_INV_PASSWD_REQ)
	public SP updateInvRegPasswdReq(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String passPrintStat   = spin.getAsStringNotFound(PARAM_KEY_INV_PASS_PRINT_STAT);
			String passSendStat    = spin.getAsStringNotFound(PARAM_KEY_INV_PASS_SEND_STAT);
			String passArrivalStat = spin.getAsStringNotFound(PARAM_KEY_INV_PASS_ARRIVAL_STAT);
			String postalBarcode   = spin.getAsStringNotFound(PARAM_KEY_POSTAL_BARCODE);
			String invRegOid       = spin.getAsString(PARAM_KEY_INV_REG_OID);
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select irpr from InvRegPasswdReq irpr              ");
			queryBuilder.append(" where irpr.RegistryNoOid.objid = :registryNoOid   ");
			queryBuilder.append("   and irpr.OpStat              = :opStat          ");
			queryBuilder.append("   and irpr.PassPrintStat       = :passPrintStat   ");
			queryBuilder.append("   and irpr.PassArrivalStat     = :passArrivalStat ");
			queryBuilder.append(" order by irpr.ReqDate desc                        ");
			
			Query<InvRegPasswdReq> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_REGISTRY_NO_OID   , invRegOid);
			query.setParameter(QUERY_PARAM_OP_STAT           , OP_STAT_AKTIF);
			query.setParameter(QUERY_PARAM_PASS_PRINT_STAT   , STAT_HAYIR);
			query.setParameter(QUERY_PARAM_PASS_ARRIVAL_STAT , STAT_HAYIR);
			List<InvRegPasswdReq> list = query.list();
			
			InvRegPasswdReq invRegPasswdReq = null;
			if (!list.isEmpty())
				invRegPasswdReq = list.get(0);

			if (invRegPasswdReq != null) {
				if (StringUtils.isNotEmpty(passPrintStat)) {
					invRegPasswdReq.setPassPrintStat(passPrintStat);
					invRegPasswdReq.setPassPrintDate(new MKKDateTime(true).toDateString());
					
					SP temp = new SP();
					String addressLogOid = "";
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_LOGS_OF_INVESTOR);
					temp.put(PARAM_KEY_INV_OID, invRegPasswdReq.getRegistryNoOid().getObjid());
					temp = ServiceExecuter.execute(temp);
					if (temp.existsKey(PARAM_KEY_OID))
						addressLogOid = temp.getAsString(PARAM_KEY_OID);
					else
						throw new KSPException(ErrorConstants.Y322_errorCode, "Adres log kaydı bulunamadı.");
					
					SP postPriceSP = getPostCommPriceofInvestorAddressLog(new SP().put(PARAM_KEY_ADDRESS_LOG_OID, addressLogOid));
					if (postPriceSP.getAsString(PARAM_KEY_COUNTRY_CODE).equals(KSPConstants.TURKIYE)) {
						invRegPasswdReq.setPostPrice(new BigDecimal(postPriceSP.getAsString(PARAM_KEY_POST_PRICE)));
						invRegPasswdReq.setCommAmount(new BigDecimal(postPriceSP.getAsString(PARAM_KEY_POST_PRICE)));
					}
					else {
						invRegPasswdReq.setPostPrice(new BigDecimal(postPriceSP.getAsString(PARAM_KEY_POST_PRICE)));
						Country c = new CountryModel().findByCountryCode(KSPConstants.TURKIYE);
						double dPrice = c.getDistrict().getPostPrice().doubleValue() / 2;
						invRegPasswdReq.setCommAmount(postPriceSP.get(PARAM_KEY_POST_PRICE).toBigDecimal().add(BigDecimal.valueOf(dPrice)));
					}
					
					invRegPasswdReq.setAddressLogOid(addressLogOid);
					invRegPasswdReq.setPostalBarcode(postalBarcode);
				}
				
				if (StringUtils.isNotEmpty(passSendStat)) {
					invRegPasswdReq.setPassSendStat(passSendStat);
					invRegPasswdReq.setPassSendDate(new MKKDateTime(true).toDateString());
				}
				
				if (StringUtils.isNotEmpty(passArrivalStat)) {
					invRegPasswdReq.setPassArrivalStat(passArrivalStat);
				}

				session.update(invRegPasswdReq);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_ACCOUNT_IDENTITY_INFO <br>
	 * <b>Amac: </b>IVR icin, Verilen uye ve hesap no veya sicil no ya ait hesap kimlik bilgilerini döndürür. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>(MBR_ID, ACC_NO) | (REGISTRY_NO [,MBR_ID, ACC_NO]) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>MBR_ID,ACC_NO,ACC_OPENING_DATE,ACC_JOINT_TYPE,ACC_CLASS, ACC_OP_STAT,ACC_PARTNERSHIP_TYPE,INV_REGISTRY_NO, INV_FIRST_NAME,INV_LAST_NAME,INV_PARTNER_PCT,ACC_CLOSING_DATE,INV_TITLE
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_ACCOUNT_IDENTITY_INFO)
	public SP getAccIdentityInfo(SP spBag) throws KSPException {

		Session session = null;
		SP oBag = new SP();
		try {

			Query<Object[]> query = null;
			String regNo = spBag.existsKey("REGISTRY_NO") ? spBag.get("REGISTRY_NO").toString() : "";
			String mbrId = spBag.existsKey("MBR_ID") ? spBag.get("MBR_ID").toString() : "";
			String accNo = spBag.existsKey("ACC_NO") ? spBag.get("ACC_NO").toString() : "";
			BigDecimal mernisNo = spBag.existsKey("MERNIS_NO") ? spBag.get("MERNIS_NO").toBigDecimal() : null;

			String strQuery = "select aim.memberByMbrIdOid.mbrId, aim.mbrAccNo, " +
					"aim.account.openingDate, aim.account.jointAcc, " +
					"aim.account.accountClass.accClass, aim.account.accOpStat, " +
					"aim.account.accPartnershipType, ai.investor.registryNo, " +
					"ai.investor.firstName, ai.investor.lastName, " +
					"ai.partnerPct, aim.account.closingDate, ai.investor.title " +
					"from AccountIdentity as ai, AccsInMbr as aim " +
					"where " +
					"ai.account.objid = aim.account.objid ";
			// sicil no gelmedigi durum (MBR_ID ve ACC_NO) beraber gelmek
			// zorunda
			if (!StringUtils.isEmpty(mbrId) && !StringUtils.isEmpty(accNo)) {
				strQuery += "and aim.mbrAccNo = :accNo " +
						"and aim.memberByMbrIdOid.mbrId = :mbrId ";
			}
			else if (mernisNo != null) {
				strQuery += "and ai.investor.mernis = :mernisNo ";
			}
			else if (StringUtils.isNotBlank(regNo)) {
				// sicil no gonderilmis
				strQuery += "and ai.investor.registryNo = :regNo ";
			}

			session = HibernateUtil.getSession();
			query = session.createQuery(strQuery);
			if (!StringUtils.isEmpty(mbrId) && !StringUtils.isEmpty(accNo)) {
				query.setParameter("accNo", accNo);
				query.setParameter("mbrId", mbrId);
			}
			else if (mernisNo != null) {
				query.setParameter("mernisNo", mernisNo);
			}
			else if (StringUtils.isNotBlank(regNo)) {
				query.setParameter("regNo", Integer.parseInt(regNo));
			}

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); ++i) {
				Object[] row = list.get(i);
				oBag.put("ACCOUNT_TABLE", i, "MBR_ID", (String) row[0]);
				oBag.put("ACCOUNT_TABLE", i, "ACC_NO", (String) row[1]);
				oBag.put("ACCOUNT_TABLE", i, "ACC_OPENING_DATE", (String) row[2]);
				oBag.put("ACCOUNT_TABLE", i, "ACC_JOINT_TYPE", (String) row[3]);
				oBag.put("ACCOUNT_TABLE", i, "ACC_CLASS", (String) row[4]);
				oBag.put("ACCOUNT_TABLE", i, "ACC_OP_STAT", (String) row[5]);
				oBag.put("ACCOUNT_TABLE", i, "ACC_OP_STAT_DESC", hmOpStat.get((String) row[5]).toString());
				if (row[6] != null)
					oBag.put("ACCOUNT_TABLE", i, "ACC_PARTNERSHIP_TYPE", (String) row[6]);
				regNo = row[7].toString();
				oBag.put("ACCOUNT_TABLE", i, "INV_REGISTRY_NO", regNo);
				if (row[8] != null)
					oBag.put("ACCOUNT_TABLE", i, "INV_FIRST_NAME", (String) row[8]);
				if (row[9] != null)
					oBag.put("ACCOUNT_TABLE", i, "INV_LAST_NAME", (String) row[9]);
				oBag.put("ACCOUNT_TABLE", i, "INV_PARTNER_PCT", Double.parseDouble(row[10].toString()));
				if (row[11] != null)
					oBag.put("ACCOUNT_TABLE", i, "ACC_CLOSING_DATE", (String) row[11]);
				if (row[12] != null) {
					oBag.put("ACCOUNT_TABLE", i, "INV_TITLE", (String) row[12]);
				}
				SP invSP = new SP();
				invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				invSP.put("CRI_REG_NO", regNo);
				invSP.put("INV_STAT", KSPConstants.HEPSI);
				invSP = ServiceExecuter.execute(invSP);

				oBag.put("ACCOUNT_TABLE", i, "TAX_NO", invSP.getAsString("TAX_NO"));
				oBag.put("ACCOUNT_TABLE", i, "TITLE", invSP.getAsString("TITLE"));
				oBag.put("ACCOUNT_TABLE", i, "FIRST_NAME", invSP.getAsString("FIRST_NAME"));
				oBag.put("ACCOUNT_TABLE", i, "LAST_NAME", invSP.getAsString("LAST_NAME"));
				oBag.put("ACCOUNT_TABLE", i, "MERNIS", invSP.getAsString("MERNIS"));
				oBag.put("ACCOUNT_TABLE", i, "BIRTH_DATE", invSP.getAsString("BIRTH_DATE"));
				oBag.put("ACCOUNT_TABLE", i, "BIRTH_PLACE", invSP.getAsString("BIRTH_PLACE"));
				oBag.put("ACCOUNT_TABLE", i, "GENDER", invSP.getAsString("GENDER"));
				oBag.put("ACCOUNT_TABLE", i, "FATHER_NAME", invSP.getAsString("FATHER_NAME"));
				oBag.put("ACCOUNT_TABLE", i, "MOTHER_NAME", invSP.getAsString("MOTHER_NAME"));
				oBag.put("ACCOUNT_TABLE", i, "IDENTITY_TYPE", invSP.getAsString("IDENTITY_TYPE"));
				oBag.put("ACCOUNT_TABLE", i, "VOLUME_NO", invSP.getAsString("VOLUME_NO"));
				oBag.put("ACCOUNT_TABLE", i, "KUTUK", invSP.getAsString("KUTUK"));
				oBag.put("ACCOUNT_TABLE", i, "SIRA_NO", invSP.getAsString("SIRA_NO"));
				oBag.put("ACCOUNT_TABLE", i, "NUF_KAY_MAH_KOY", invSP.getAsString("NUF_KAY_MAH_KOY"));
				oBag.put("ACCOUNT_TABLE", i, "NUF_KAY_ILCE", invSP.getAsString("NUF_KAY_ILCE"));
				oBag.put("ACCOUNT_TABLE", i, "NUF_KAY_IL", invSP.getAsString("NUF_KAY_IL"));
				oBag.put("ACCOUNT_TABLE", i, "COUNTRY", invSP.getAsString("COUNTRY"));
				oBag.put("ACCOUNT_TABLE", i, "INV_STAT", invSP.getAsString("INV_STAT"));
				oBag.put("ACCOUNT_TABLE", i, "GERCEK_TUZEL", invSP.getAsString("GERCEK_TUZEL"));
				oBag.put("ACCOUNT_TABLE", i, "FOREIGN_FLAG", invSP.getAsString("FOREIGN_FLAG"));// yerli, // yabancı
				oBag.put("ACCOUNT_TABLE", i, "TAX_PAYER_TYPE", invSP.getAsString("TAX_PAYER_TYPE"));
				oBag.put("ACCOUNT_TABLE", i, "TAX_DEPT", invSP.getAsString("TAX_DEPT"));
				oBag.put("ACCOUNT_TABLE", i, "TAX_DEPT", invSP.getAsString("TAX_DEPT"));
				oBag.put("ACCOUNT_TABLE", i, "SWIFT_BIC", invSP.getAsString("SWIFT_BIC"));
				oBag.put("ACCOUNT_TABLE", i, "COUNTRY_CODE", invSP.getAsString("COUNTRY_CODE"));
				oBag.put("ACCOUNT_TABLE", i, "MARITAL_STATUS", invSP.getAsString("MARITAL_STATUS"));
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>IS_INVESTOR_DEFINED_IN_MBR <br>
	 * <b>Amac: </b>Yatırımcının ilgili üyede tanımlı olup olmadığını kontrol eden servis <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO, MBR_ID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>RESULT (TRUE | FALSE)
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_IS_INVESTOR_DEFINED_IN_MBR)
	public SP isInvestorDefinedInMbr(SP spBag) throws KSPException {
		String registryNo = spBag.getAsString("REGISTRY_NO");
		String mbrId = spBag.getAsString("MBR_ID");
		SP spOut = new SP();
		if (InvestorUtil.isInvestorDefinedInMbr(registryNo, mbrId))
			spOut.put("RESULT", "TRUE");
		else
			spOut.put("RESULT", "FALSE");

		return spOut;
	}

	/**
	 * <b>Servis adi: </b>IS_INVESTOR_DEFINED_IN_MBR_BY_OID <br>
	 * <b>Amac: </b>Yatırımcının ilgili üyede tanımlı olup olmadığını kontrol eden servis <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO_OID, MBR_ID_OID, ACC_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>RESULT (TRUE | FALSE)
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IS_INVESTOR_DEFINED_IN_MBR_BY_OID)
	public SP isInvestorDefinedInMbrByOid(SP spBag) throws KSPException {
		String registryNoOid = spBag.getAsString("REGISTRY_NO_OID");
		String mbrIdOid = spBag.getAsString("MBR_ID_OID");
		String accOid = spBag.getAsString("ACC_OID");
		SP spOut = new SP();
		if (isInvestorDefinedInMbrByOid(registryNoOid, mbrIdOid, accOid))
			spOut.put("RESULT", "TRUE");
		else
			spOut.put("RESULT", "FALSE");
		return spOut;
	}

	/**
	 * Yatırımcının ilgili üyede tanımlı olup olmadığını kontrol eder
	 * 
	 * @param criRegNoOid yatırımcı sicil numarası
	 * @param mbrIdOid üye kodu
	 * @return yatırımcı üye altında tanımlı ise <code>true</code> ; aksi taktirde <code>false</code>>
	 * @throws KSPException
	 */
	static boolean isInvestorDefinedInMbrByOid(String criRegNoOid, String mbrIdOid, String accOid) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select accIdentity.objid " +
					"from AccsInMbr aim ,AccountIdentity accIdentity  " +
					"where aim.account.objid = accIdentity.account.objid and " +
					"accIdentity.investor.objid = :criRegNoOid and " +
					"aim.memberByMbrIdOid.objid = :mbrIdOid and " +
					"aim.account.objid = :accOid ");
			query.setParameter("criRegNoOid", criRegNoOid);
			query.setParameter("mbrIdOid", mbrIdOid);
			query.setParameter("accOid", accOid);
			List list = query.list();
			if (list.size() > 0) {
				return true;
			}
			else {
				return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INV_PASSWD_REQ_BY_CRITERIA <br>
	 * <b>Amac: </b>Kriterlere göre sicil şifre basılacak yatırmcı ad, adres bilgilerini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>TABLE(INV_REG_NO) or START_DATE, END_DATE or COUNTRY_CODE, CITY_CODE(ops), COUNTY_CODE(ops) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TABLE(INV_REG_OID, INV_REG_NO,FIRST_NAME,LAST_NAME,TITLE,ADDRESS1,ADDRESS2,ADDRESS3, PROVINCE,POSTAL_CODE,COUNTRY_DESC,CITY_DESC,COUNTY_DESC,DISTRICT)
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INV_PASSWD_REQ_BY_CRITERIA)
	public SP getInvRegPasswdReqByCriteria(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			String querySelectStr = "";
			String queryFromStr = "";
			String queryWhereStr = "";
			String queryStr = "";

			querySelectStr = " select " +
					"irpr.RegistryNoOid.objid, " +
					"irpr.RegistryNoOid.registryNo, ";

			queryFromStr = "from " +
					"Address adress, " +
					"Country country, " +
					"InvRegPasswdReq irpr ";

			queryWhereStr = "where " +
					"adress.registryNoOid = irpr.RegistryNoOid " +
					"and adress.countryCode = country.countryCode " +
					"and irpr.OpStat = 'A' " +
					"and adress.addressClass = :addressClass " +
					"and irpr.PassSendStat = :passSendStat " +
					"and irpr.PassArrivalStat = :passArrivalStat ";

			if (spin.existsKey("START_DATE") && spin.existsKey("END_DATE")) {
				String startDate = spin.getAsString("START_DATE");
				String endDate = spin.getAsString("END_DATE");

				queryWhereStr += "and irpr.ReqDate >= to_date('" + startDate + "', 'yyyymmdd') and irpr.ReqDate <= to_date('" + endDate
						+ "', 'yyyymmdd') " +
						"and adress.cityIdOId = county.city.objid " +
						"and adress.township = county.countyCode ";

				querySelectStr += "county.city.cityDesc, " +
						"county.countyDesc, ";

				queryFromStr += "County county ";

			}
			else if (spin.existsKey("COUNTRY_CODE") && spin.getAsString("COUNTRY_CODE").equals("TR")) {

				String countryCode = spin.getAsString("COUNTRY_CODE");
				String cityCode = spin.existsKey("CITY_CODE") ? spin.getAsString("CITY_CODE") : "%";
				String countyCode = spin.existsKey("COUNTY_CODE") ? spin.getAsString("COUNTY_CODE") : "%";

				querySelectStr += "county.city.cityDesc, " +
						"county.countyDesc, ";

				queryFromStr += ",County county ";

				queryWhereStr += "and country.countryCode = '" + countryCode + "' " +
						"and county.city.cityCode like '" + cityCode + "' " +
						"and county.countyCode like '" + countyCode + "' " +
						"and adress.cityIdOId = county.city.objid " +
						"and adress.township = county.countyCode ";
			}
			else if (spin.existsKey("COUNTRY_CODE") && !spin.getAsString("COUNTRY_CODE").equals("TR")) {

				String countryCode = "TR";

				querySelectStr += "adress.ward, " +
						"adress.cityName, ";

				queryWhereStr += "and country.countryCode <> '" + countryCode + "' ";
			}

			querySelectStr += "adress.district, " +
					"irpr.ReqDate ";

			queryStr = querySelectStr + queryFromStr + queryWhereStr;

			queryStr += "order by " +
					"country.countryDesc, ";

			if (spin.existsKey("START_DATE") && spin.existsKey("END_DATE")) {

				queryStr += "county.city.cityDesc, " +
						"county.countyDesc, ";

			}
			else if (spin.existsKey("COUNTRY_CODE") && spin.getAsString("COUNTRY_CODE").equals("TR")) {

				queryStr += "county.city.cityDesc, " +
						"county.countyDesc, ";
			}

			queryStr += "adress.district, " +
					"irpr.RegistryNoOid.objid, " +
					"irpr.ReqDate desc";

			Query<?> query = session.createQuery(queryStr);

			query.setParameter("addressClass", ADRES_IRTIBAT);
			query.setParameter("passSendStat", STAT_HAYIR);
			query.setParameter("passArrivalStat", STAT_HAYIR);

			List list = query.list();

			int count = 0;
			String invRegOidOld = "";
			for (int i = 0; i < list.size(); i++) {
				Object[] row = (Object[]) list.get(i);

				String invRegOid = row[0].toString();

				if (invRegOid.equals(invRegOidOld)) {
					continue;

				}
				else {
					spout.put("TABLE", count, "INV_REG_OID", row[0].toString());
					spout.put("TABLE", count, "INV_REG_NO", row[1].toString());

					count++;
					invRegOidOld = invRegOid;
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INV_PASSWD_REQ_BY_REGISTRY_NO <br>
	 * <b>Amac: </b>Kriterlere göre sicil şifre basılacak yatırmcı ad, adres bilgilerini döner. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>TABLE(INV_REG_NO) or START_DATE, END_DATE or COUNTRY_CODE, CITY_CODE(ops), COUNTY_CODE(ops) <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>TABLE(INV_REG_OID, INV_REG_NO,FIRST_NAME,LAST_NAME,TITLE,ADDRESS1,ADDRESS2,ADDRESS3, PROVINCE,POSTAL_CODE,COUNTRY_DESC,CITY_DESC,COUNTY_DESC,DISTRICT)
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INV_PASSWD_REQ_BY_REGISTRY_NO_FOR_TR)
	public SP getInvRegPasswdReqByRegistryNoForTr(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();

			String invRegNo = spin.getAsString("INV_REG_NO");

			String sqlStr = "";

			sqlStr = " select " +
					"irpr.RegistryNoOid.objid, " +
					"irpr.RegistryNoOid.registryNo, " +
					"irpr.RegistryNoOid.firstName, " +
					"irpr.RegistryNoOid.lastName, " +
					"irpr.RegistryNoOid.title, " +
					"adress.address1, " +
					"adress.address2, " +
					"adress.address3, " +
					"adress.province, " +
					"adress.postalCode, " +
					"country.countryDesc, " +
					"county.city.cityDesc , " +
					"county.countyDesc, " +
					"adress.district, " +
					"irpr.ConRecPerson " +
					"from " +
					"Address adress, " +
					"Country country, " +
					"InvRegPasswdReq irpr, " +
					"County county " +
					"where " +
					"adress.registryNoOid = irpr.RegistryNoOid " +
					"and adress.countryCode = country.countryCode " +
					"and irpr.OpStat = 'A' " +
					"and adress.addressClass = :addressClass " +
					"and irpr.PassSendStat = :passSendStat " +
					"and irpr.PassArrivalStat = :passArrivalStat " +
					"and irpr.PassPrintStat = :passPrintStat " +
					"and irpr.RegistryNoOid.registryNo= :invRegNo " +
					"and adress.cityIdOId = county.city.objid " +
					"and adress.township = county.countyCode " +
					"and country.countryCode = 'TR'";

			Query<?> query = session.createQuery(sqlStr);

			query.setParameter("addressClass", ADRES_IRTIBAT);
			query.setParameter("passSendStat", STAT_HAYIR);
			query.setParameter("passArrivalStat", STAT_HAYIR);
			query.setParameter("passPrintStat", STAT_HAYIR);
			query.setParameter("invRegNo", Integer.parseInt(invRegNo));
			query.setMaxResults(1);

			List list = query.list();

			if (list.size() > 0) {
				Object[] row = (Object[]) list.get(0);

				spout.put("INV_REG_OID", row[0].toString());
				spout.put("INV_REG_NO", row[1].toString());
				spout.put("FIRST_NAME", (row[2] == null ? "" : row[2].toString()));
				spout.put("LAST_NAME", (row[3] == null ? "" : row[3].toString()));
				spout.put("TITLE", (row[4] == null ? "" : row[4].toString()));
				spout.put("ADDRESS1", (row[5] == null ? "" : row[5].toString()));
				spout.put("ADDRESS2", (row[6] == null ? "" : row[6].toString()));
				spout.put("ADDRESS3", (row[7] == null ? "" : row[7].toString()));
				spout.put("PROVINCE", (row[8] == null ? "" : row[8].toString()));
				spout.put("POSTAL_CODE", (row[9] == null ? "" : row[9].toString()));
				spout.put("COUNTRY_DESC", (row[10] == null ? "" : row[10].toString()));
				spout.put("CITY_DESC", (row[11] == null ? "" : row[11].toString()));
				spout.put("COUNTY_DESC", (row[12] == null ? "" : row[12].toString()));
				spout.put("DISTRICT", (row[13] == null ? "" : row[13].toString()));
				spout.put("CON_REC_PERSON", (row[14] == null ? "" : row[14].toString()));

			}
			else {

				sqlStr = "";

				sqlStr = " select " +
						"irpr.RegistryNoOid.objid, " +
						"irpr.RegistryNoOid.registryNo, " +
						"irpr.RegistryNoOid.firstName, " +
						"irpr.RegistryNoOid.lastName, " +
						"irpr.RegistryNoOid.title, " +
						"adress.address1, " +
						"adress.address2, " +
						"adress.address3, " +
						"adress.province, " +
						"adress.postalCode, " +
						"country.countryDesc, " +
						"adress.ward, " +
						"adress.cityName, " +
						"adress.district, " +
						"irpr.ReqDate, " +
						"irpr.ConRecPerson " +
						"from " +
						"Address adress, " +
						"Country country, " +
						"InvRegPasswdReq irpr " +
						"where " +
						"adress.registryNoOid = irpr.RegistryNoOid " +
						"and adress.countryCode = country.countryCode " +
						"and irpr.OpStat = 'A' " +
						"and adress.addressClass = :addressClass " +
						"and irpr.PassSendStat = :passSendStat " +
						"and irpr.PassArrivalStat = :passArrivalStat " +
						"and irpr.PassPrintStat = :passPrintStat " +
						"and irpr.RegistryNoOid.registryNo= :invRegNo " +
						"and country.countryCode<>'TR' ";

				query = session.createQuery(sqlStr);

				query.setParameter("addressClass", ADRES_IRTIBAT);
				query.setParameter("passSendStat", STAT_HAYIR);
				query.setParameter("passArrivalStat", STAT_HAYIR);
				query.setParameter("passPrintStat", STAT_HAYIR);
				query.setParameter("invRegNo", Integer.parseInt(invRegNo));
				query.setMaxResults(1);

				list = query.list();

				if (list.size() > 0) {
					Object[] row = (Object[]) list.get(0);

					spout.put("INV_REG_OID", row[0].toString());
					spout.put("INV_REG_NO", row[1].toString());
					spout.put("FIRST_NAME", (row[2] == null ? "" : row[2].toString()));
					spout.put("LAST_NAME", (row[3] == null ? "" : row[3].toString()));
					spout.put("TITLE", (row[4] == null ? "" : row[4].toString()));
					spout.put("ADDRESS1", (row[5] == null ? "" : row[5].toString()));
					spout.put("ADDRESS2", (row[6] == null ? "" : row[6].toString()));
					spout.put("ADDRESS3", (row[7] == null ? "" : row[7].toString()));
					spout.put("PROVINCE", (row[8] == null ? "" : row[8].toString()));
					spout.put("POSTAL_CODE", (row[9] == null ? "" : row[9].toString()));
					spout.put("COUNTRY_DESC", (row[10] == null ? "" : row[10].toString()));
					spout.put("CITY_DESC", (row[11] == null ? "" : row[11].toString()));
					spout.put("COUNTY_DESC", (row[12] == null ? "" : row[12].toString()));
					spout.put("DISTRICT", (row[13] == null ? "" : row[13].toString()));
					spout.put("CON_REC_PERSON", (row[14] == null ? "" : row[14].toString()));

				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_INVESTOR_BY_PHONE_NUMBER <br>
	 * <b>Amac: </b>Telefon numarası verilen yatırımcıyı döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>PHONE_NUMBER,CSD_ACC_ID_OID veya INV_STAT <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>INV_OID
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_PHONE_NUMBER)
	public SP getInvestorByPhoneNumber(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			String phoneNumber = spBag.get("PHONE_NUMBER").toString();
			String csdAccIdOid = spBag.getAsString("CSD_ACC_ID_OID");
			String invStat = spBag.existsKey("INV_STAT") ? spBag.getAsString("INV_STAT") : KSPConstants.AKTIF;
			if (spBag.existsKey("INV_STAT")) {
				invStat = spBag.getAsString("INV_STAT");
				if (invStat.equals(HEPSI)) {
					invStat = "";
				}
			}
			else {
				invStat = AKTIF;
			}
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select ai.investor " +
					"from Address as adr, AccountIdentity ai " +
					"where adr.mobile = :phoneNumber " +
					"and ai.investor.invStat like :invStat " +
					"and adr.addressClass = 'W' " +
					"and ai.investor.objid = adr.registryNoOid " +
					"and ai.account.objid = :csdAccIdOid ");

			query.setParameter("phoneNumber", phoneNumber);
			query.setParameter("invStat", invStat + "%");
			query.setParameter("csdAccIdOid", csdAccIdOid);

			List list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Investor investor = (Investor) list.get(i);
				oBag.put("INV_LIST", i, "INV_OID", investor.getObjid());
				HibernateUtil.evict(investor);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CONTROL_INV_UPDATE_WITH_STATUS_GR <br>
	 * <b>Amac: </b>GR durumundaki yatırımcı güncelleme kontrolü <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONTROL_INV_UPDATE_WITH_STATUS_GR)
	public SP controlInvUpdateWithStatusGr(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String registryNoOid = spin.getAsString("REGISTRY_NO_OID");

			Query<?> query = session.createQuery("select invUpdate " +
					"from InvestorUpdate as invUpdate " +
					"where invUpdate.statusCode in (:statusCodeIG, :statusCodeGR) " +
					"and invUpdate.regNoOid.objid=:registryNoOid ");

			query.setParameter("registryNoOid", registryNoOid);
			query.setParameter("statusCodeGR", DEGISIKLIK_GIRIS);
			query.setParameter("statusCodeIG", DEGISIKLIK_ILK_GIRIS);
			List list = query.list();
			if (list.size() > 0) {
				throw new KSPException(TM568_errorCode, "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CONTROL_INV_MKK_UPDATE_WITH_STATUS_GR <br>
	 * <b>Amac: </b>GR durumundaki MKK yatırımcı güncelleme kontrolü <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONTROL_INV_MKK_UPDATE_WITH_STATUS_GR)
	public SP controlInvMkkUpdateWithStatusGr(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String registryNoOid = spin.getAsString("REGISTRY_NO_OID");

			Query<?> query = session.createQuery("select invMkkUpdate " +
					"from InvestorMkkUpdate as invMkkUpdate " +
					"where invMkkUpdate.opStat=:opStat " +
					"and invMkkUpdate.investor.objid=:registryNoOid ");

			query.setParameter("registryNoOid", registryNoOid);
			query.setParameter("opStat", DEGISIKLIK_GIRIS);
			List list = query.list();
			if (list.size() > 0) {
				throw new KSPException(TM569_errorCode, "");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CONTROL_INV_MERGE_REGISTERY_WITH_STATUS_GR <br>
	 * <b>Amac: </b>InvMergeRegistry listesini Gr durumuna göre kontrol eder <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO_OID <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CONTROL_INV_MERGE_REGISTERY_WITH_STATUS_GR)
	public SP controlInvMergeRegistryWithStatusGr(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String registryNoOid = spin.getAsString("REGISTRY_NO_OID");

			Query<?> query = session.createQuery("select invMergeRegistry " +
					"from InvMergeRegistry as invMergeRegistry " +
					"where invMergeRegistry.opStat=:opStat " +
					"and invMergeRegistry.oldInvestor.objid=:registryNoOid ");

			query.setParameter("registryNoOid", registryNoOid);
			query.setParameter("opStat", SICIL_BIRLESTIRME_GIRIS);
			List list = query.list();
			if (list.size() > 0) {
				throw new KSPException(TM570_errorCode, "");
			}

			query = session.createQuery("select invMergeRegistry " +
					"from InvMergeRegistry as invMergeRegistry " +
					"where invMergeRegistry.opStat=:opStat " +
					"and invMergeRegistry.newInvestor.objid=:registryNoOid ");

			query.setParameter("registryNoOid", registryNoOid);
			query.setParameter("opStat", SICIL_BIRLESTIRME_GIRIS);
			list = query.list();
			if (list.size() > 0) {
				throw new KSPException(TM570_errorCode, "");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_GET_CSDACCIDOIDLIST_BY_REGISTRY_NO <br>
	 * <b>Amac: </b>Sicil numarasına göre csdAccOid listesini döner <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>REGISTRY_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>CSD_ACC_ID_OID_LIST,CSD_ACC_ID_OID_COUNT
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_CSDACCIDOIDLIST_BY_REGISTRY_NO)
	public SP getCsdAccIdOidByRegistryNo(SP spin) throws KSPException {

		SP spout = new SP();
		String sqlStr = "";
		StringBuilder hesaplar = new StringBuilder();
		String strHesaplar = "";
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;
		String registryNo = spin.getAsString("REGISTRY_NO");
		int accCount = 0;

		sqlStr = "SELECT " +
				"AI.CSD_ACC_ID_OID HESAP " +
				"FROM " +
				"ACCOUNT_IDENTITIES AI, " +
				"INVESTORS INVS " +
				"WHERE " +
				"    AI.RECORD_STATUS='A' " +
				"AND AI.REGISTRY_NO_OID=INVS.OBJID " +
				"AND INVS.RECORD_STATUS='A' " +
				"AND INVS.REGISTRY_NO = ? ";
		try {
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
			stmt = conn.prepareStatement(sqlStr);
			stmt.setString(1, registryNo);
			result = stmt.executeQuery();

			while (result.next()) {
				if (!strHesaplar.equals(""))
					hesaplar.append(hesaplar + ",");
				StringBuilder tmpHesap = new StringBuilder();
				tmpHesap.append("'" + result.getString("HESAP") + "'");
				hesaplar.append(tmpHesap.toString());
				accCount++;
				strHesaplar = hesaplar.toString();
			}

		}
		catch (SQLException e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		finally {
			JdbcUtil.close(result);
			JdbcUtil.close(stmt);
			JdbcUtil.close(conn);
		}
		spout.put("CSD_ACC_ID_OID_LIST", strHesaplar);
		spout.put("CSD_ACC_ID_OID_COUNT", accCount);
		return spout;
	}

	public static SP getPostCommPriceofInvestorAddressLog(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();
		try {
			session = HibernateUtil.getSession();
			String addressLogOid = spin.getAsString("ADDRESS_LOG_OID");
			Query<?> query = session.createQuery("select c from AddressLog al,Country c where al.countryCode = c.countryCode and al.objid = :objid");
			query.setParameter("objid", addressLogOid);
			List list = query.list();
			if (list.size() > 0) {
				Country c = (Country) list.get(0);
				try {
					spout.put("POST_PRICE", c.getDistrict().getPostPrice());
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.YT52_errorCode, "Bölgeye ait fiyat bulunamadı.");
				}
				spout.put("COUNTRY_CODE", c.getCountryCode());
			}
			else {
				throw new KSPException(ErrorConstants.YT52_errorCode, "Bölgeye ait fiyat bulunamadı.");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	public static SP getInvestorByTitle(SP spBag) throws KSPException {
		Session session = null;
		SP oBag = new SP();
		try {
			String title = spBag.getAsString("TITLE");
			String invStat = spBag.existsKey("INV_STAT") ? spBag.getAsString("INV_STAT") : KSPConstants.AKTIF;
			if (spBag.existsKey("INV_STAT")) {
				invStat = spBag.getAsString("INV_STAT");
				if (invStat.equals(HEPSI)) {
					invStat = "";
				}
			}
			else {
				invStat = AKTIF;
			}
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor as inv " +
					"where inv.title 	= :title and " +
					"inv.invStat 		like :invStat");
			query.setParameter("title", title);
			query.setParameter("invStat", invStat + "%");
			List list = query.list();
			if (spBag.existsKey("EHACIZ")) {
				for (int i = 0; i < list.size(); i++) {
					Investor investor = (Investor) list.get(i);
					oBag.put("TABLE", i, "INV_OID", investor.getObjid());
					oBag.put("TABLE", i, "REG_NO", investor.getRegistryNo());
					oBag.put("TABLE", i, "TAX_NO", investor.getTaxNo());
					oBag.put("TABLE", i, "TITLE", investor.getTitle());
				}
			}
			else {
				if (list.size() == 1) {
					Investor investor = (Investor) list.get(0);
					oBag.put("INV_OID", investor.getObjid());
					oBag.put("REG_NO", investor.getRegistryNo());// MKK SİCİL NO
					oBag.put("TAX_NO", investor.getTaxNo());// VERGİ KİMLİK NO
					oBag.put("TITLE", investor.getTitle());
				}
				else if (list.size() > 1) {
					throw new KSPException(TM497_errorCode, "Yatırımcıya ait Tc kimlik numarasına birden fazla sicil numarası tanımlı");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return oBag;
	}

	/**
	 * Yatırımcının ilgili üyede tanımlı olup olmadığını kontrol eder
	 * 
	 * @param criRegNo yatırımcı sicil numarası
	 * @param mbrId üye kodu
	 * @return yatırımcı üye altında tanımlı ise <code>true</code> ; aksi taktirde <code>false</code>>
	 * @throws KSPException
	 */
	public static boolean isInvestorDefinedInMbr(String criRegNo, String mbrId) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select accIdentity.objid " +
					"from AccsInMbr aim ,AccountIdentity accIdentity  " +
					"where aim.account.objid = accIdentity.account.objid and " +
					"accIdentity.investor.registryNo = :criRegNo and " +
					"aim.memberByMbrIdOid.mbrId = :mbrId");
			query.setParameter("criRegNo", Integer.parseInt(criRegNo));
			query.setParameter("mbrId", mbrId);
			List list = query.list();
			if (list.size() > 0) {
				return true;
			}
			else {
				return false;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return false;
	}
	/**
	 * MKS3-4276 issue kapsamında : HPKS uygulaması için MKS'de tanımlı Pay ihraçcı statüsünde ve AKtif payları bulunan kayıtları listelemekedir.
	 *
	 * @param MERSIS_NO
	 * @param TAX_NO
	 * @return list
	 * @throws KSPException
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.QUALIFIED_INVESTORS_LIST_HPKS)
	public SP getInvestor(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String mersisNo = spIn.getAsStringNotFound("MERSIS_NO");
			String taxNo = spIn.getAsStringNotFound("TAX_NO");

			StringBuilder stringQuery = new StringBuilder();

			stringQuery.append("SELECT");
			stringQuery.append("    mc.MBR_CLASS_CODE,");
			stringQuery.append("    mc.MBR_CLASS_DESC,");
			stringQuery.append("    ms.MBR_STATUS_DESC,");
			stringQuery.append("    mic.STOCK,");
			stringQuery.append("    m.TAX_NO,");
			stringQuery.append("    m.MERSIS,");
			stringQuery.append("    ms.MBR_STATUS_CODE");
			stringQuery.append(" FROM");
			stringQuery.append("    MEMBERS m,");
			stringQuery.append("    member_classes mc,");
			stringQuery.append("    mbr_issue_class mic,");
			stringQuery.append("    MEMBER_STATUSES ms");
			stringQuery.append(" WHERE");
			stringQuery.append("    m.RECORD_STATUS = 'A'");
			stringQuery.append("    AND mc.RECORD_STATUS = 'A'");
			stringQuery.append("    AND mic.RECORD_STATUS = 'A'");
			stringQuery.append("    AND ms.RECORD_STATUS = 'A'");
			stringQuery.append("    AND m.OBJID = mic.MBR_ID_OID");
			stringQuery.append("    AND m.MBR_CLASS_CODE_OID = mc.objid");
			stringQuery.append("    AND ms.OBJID = m.MBR_STATUS_CODE_OID");
			stringQuery.append("    AND ms.MBR_STATUS_CODE NOT IN ('10', '25')");
			stringQuery.append("    AND mc.MBR_CLASS_CODE = 'IH'");
			stringQuery.append("    AND mic.STOCK = 'Y'");

			if (StringUtils.isNotBlank(mersisNo))
				stringQuery.append("    AND m.MERSIS = :mersisNo");

			if (StringUtils.isNotBlank(taxNo))
				stringQuery.append("    AND m.TAX_NO = :taxNo");

			NativeQuery<Object[]> querylist = session.createNativeQuery(stringQuery.toString());

			if(StringUtils.isNotBlank(mersisNo))
				querylist.setParameter("mersisNo", spIn.getAsString(PARAM_KEY_MERSIS_NO));

			if(StringUtils.isNotBlank(taxNo))
				querylist.setParameter("taxNo", spIn.getAsString(PARAM_KEY_TAX_NO));

			List<Object[]> list = querylist.list();

			if (list.isEmpty()) {
				throw new KSPException(ErrorConstants.YF92_errorCode, "Kayıt bulunamadı.");
			} else {
				int index = 0;
				for (Object[] rows : list) {
					spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MEMBER_CLASS_CODE	, Tools.defaultEmptyIfNull(rows[0]));
					spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MEMBER_CLASS_DESC	, Tools.defaultEmptyIfNull(rows[1]));
					spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_STATUS_DESC		, Tools.defaultEmptyIfNull(rows[2]));
					spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_STOCK 				, Tools.defaultEmptyIfNull(rows[3]));
					spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_TAX_NO 				, Tools.defaultEmptyIfNull(rows[4]));
					spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MERSIS_NO			, Tools.defaultEmptyIfNull(rows[5]));
					spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_STATUS_CODE		, Tools.defaultEmptyIfNull(rows[6]));

					index++;
				}
			}

		}catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;
	}

	/**
	 * MKS3-1927 issue kapsamında yapılan geliştirme ile e-YATIRIMCI Bekleyen Alım
	 * Satım Talimatlarım sayfası için gerekli verilerin dönüldüğü servistir.
	 * 
	 * @param spin - SP tipinde parametre alır.
	 * @return SP tipinde veri döner.
	 * @exception KSPException tipinde hata atar.
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_PENDING_TRADING_INSTRUCTIONS)
	public SP getPendingTradingInstructionsInfoByRegistryNo(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {

			if (!spin.existsAndNotBlank(PARAM_KEY_MSG_CHANNEL)) {
				// channel boş olamaz.
				throw new KSPException(ErrorConstants.TM017_errorCode, "Kanal bilgisi boş olamaz.");
			}
			if (!(spin.getAsString(PARAM_KEY_MSG_CHANNEL)).equals(String.valueOf(BaseConstants.CHANNEL_EYATIRIMCI))) {
				// sadece eyatirimci(26) kanalı ile gelenler
				throw new KSPException(ErrorConstants.TM018_errorCode, "İletilen mesaj kanalı ile işlem yapılamamaktadır.");
			}
			if (!spin.existsAndNotBlank(PARAM_KEY_REGISTRY_NO)) {
				// registry no boş olamaz
				throw new KSPException(ErrorConstants.TM016_errorCode, "Sicil bilgisi girilmelidir.");
			} else {

				int maxRowCount = Integer.parseInt(CacheUtil
						.getGeneralParamByKeyCode(
								AccountConstants.EYATIRIMCI_PENDING_TRADING_INSTRUCTIONS_MAX_ROW_COUNT, "1000")
						.getKeyValue());

				session = HibernateUtil.getSession();

				StringBuilder stringQuery = new StringBuilder();
				
				stringQuery.append("SELECT");
				stringQuery.append(" vl_end_date AS VL_END_DATE,");
				stringQuery.append(" mbr_id AS MBR_ID,");
				stringQuery.append(" title AS TITLE,");
				stringQuery.append(" mbr_acc_no AS MBR_ACC_NO,");
				stringQuery.append(" EXCH_CODE AS EXCH_CODE,");
				stringQuery.append(" GROUP_CODE AS GROUP_CODE,");
				stringQuery.append(" isin AS ISIN,");
				stringQuery.append(" ISIN_DESC AS ISIN_DESC,");
				stringQuery.append(" AMOUNT AS AMOUNT,");
				stringQuery.append(
						" DECODE (inst_code, 'BTSAC', 'Brüt Satış', 'YBSAC', 'Satış', 'YBALC', 'Alış', 'Brüt Alış')");
				stringQuery.append(" AS INST_CODE_DESC");
				stringQuery.append(" FROM (SELECT");
				stringQuery.append(" i.vl_end_date,");
				stringQuery.append(" m.mbr_id,");
				stringQuery.append(" m.title,");
				stringQuery.append(" aim.mbr_acc_no,");
				stringQuery.append(" im.EXCH_CODE,");
				stringQuery.append(" im.GROUP_CODE,");
				stringQuery.append(" isi.isin,");
				stringQuery.append(" isi.ISIN_DESC,");
				stringQuery.append(" i.AMOUNT,");
				stringQuery.append(" inst_code");
				stringQuery.append(" FROM INSTRUCTIONS i,");
				stringQuery.append(" INST_CODES ic,");
				stringQuery.append(" MEMBERS m,");
				stringQuery.append(" ACCS_IN_MBRS aim,");
				stringQuery.append(" ACCOUNT_IDENTITIES ai,");
				stringQuery.append(" INVESTORS inv,");
				stringQuery.append(" ISINS isi,");
				stringQuery.append(" ISINS_MICS im");
				stringQuery.append(" WHERE vl_end_date > TRUNC (SYSDATE)");
				stringQuery.append(" AND inst_stat IN ('GO','BB','BH','BK')");
				stringQuery.append(" AND AIM.CSD_ACC_ID_OID = AI.CSD_ACC_ID_OID");
				stringQuery.append(" AND AI.REGISTRY_NO_OID = INV.OBJID");
				stringQuery.append(" AND ic.objid = inst_code_oid");
				stringQuery.append(" AND inst_code IN ('BTSAC', 'YBSAC')");
				stringQuery.append(" AND from_csd_acc_id_oid= AIM.CSD_ACC_ID_OID");
				stringQuery.append(" AND m.objid = aim.mbr_id_oid");
				stringQuery.append(" AND im.isin_oid = isi.objid");
				stringQuery.append(" AND im.objid = i.isin_mic_oid");
				stringQuery.append(" AND inv.REGISTRY_NO =:registryNo");
				stringQuery.append(" UNION ALL SELECT");
				stringQuery.append(" i.vl_end_date,");
				stringQuery.append(" m.mbr_id,");
				stringQuery.append(" m.title,");
				stringQuery.append(" aim.mbr_acc_no,");
				stringQuery.append(" im.EXCH_CODE,");
				stringQuery.append(" im.GROUP_CODE,");
				stringQuery.append(" isi.isin,");
				stringQuery.append(" isi.ISIN_DESC,");
				stringQuery.append(" i.AMOUNT,");
				stringQuery.append(" inst_code");
				stringQuery.append(" FROM INSTRUCTIONS i,");
				stringQuery.append(" INST_CODES ic,");
				stringQuery.append(" MEMBERS m,");
				stringQuery.append(" ACCS_IN_MBRS aim,");
				stringQuery.append(" ACCOUNT_IDENTITIES ai,");
				stringQuery.append(" INVESTORS inv,");
				stringQuery.append(" ISINS isi,");
				stringQuery.append(" ISINS_MICS im");
				stringQuery.append(" WHERE vl_end_date > TRUNC (SYSDATE)");
				stringQuery.append(" AND inst_stat IN ('GO','BB','BH','BK')");
				stringQuery.append(" AND aim.CSD_ACC_ID_OID = ai.CSD_ACC_ID_OID");
				stringQuery.append(" AND ai.REGISTRY_NO_OID = inv.OBJID");
				stringQuery.append(" AND ic.objid = inst_code_oid");
				stringQuery.append(" AND inst_code IN ('BTALC', 'YBALC')");
				stringQuery.append(" AND to_csd_acc_id_oid= aim.CSD_ACC_ID_OID");
				stringQuery.append(" AND m.objid = aim.mbr_id_oid");
				stringQuery.append(" AND im.isin_oid = isi.objid");
				stringQuery.append(" AND im.objid = i.isin_mic_oid");
				stringQuery.append(" AND inv.REGISTRY_NO =:registryNo)");
				stringQuery.append(" ORDER BY 1,2,3,4,8,7");

				NativeQuery<Object[]> querylist = session.createNativeQuery(stringQuery.toString());
				querylist.setMaxResults(maxRowCount);

				querylist.setParameter("registryNo", spin.getAsString(PARAM_KEY_REGISTRY_NO));
				List<Object[]> list = querylist.list();

				if (list.isEmpty()) {
					throw new KSPException(ErrorConstants.YF92_errorCode, "Kayıt bulunamadı.");
				} else {
					int index = 0;
					for (Object[] rows : list) {
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_VL_END_DATE, Tools.defaultEmptyIfNull(rows[0]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_ID, Tools.defaultEmptyIfNull(rows[1]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_TITLE, Tools.defaultEmptyIfNull(rows[2]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_MBR_ACC_NO, Tools.defaultEmptyIfNull(rows[3]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_EXCH_CODE, Tools.defaultEmptyIfNull(rows[4]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_GROUP_CODE, Tools.defaultEmptyIfNull(rows[5]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(rows[6]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_ISIN_DESC, Tools.defaultEmptyIfNull(rows[7]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_AMOUNT, Tools.defaultEmptyIfNull(rows[8]));
						spOut.put(PARAM_KEY_LIST, index, PARAM_KEY_INST_CODE_DESC, Tools.defaultEmptyIfNull(rows[9]));
						index++;
					}
				}
			}
		} catch (Exception e) {
			ExceptionHandler.throwException(e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return spOut;
	}
	
	@SuppressWarnings("unchecked")
	@RemoteService
	@MksService(serviceName = MksServiceEnum.EYATIRIMCI_REGISTRY_DIVIDEND_INFO)
	public SP investorRegistryDivindenInfo(SP spBag) throws KSPException {
		
		Session session = null;
		SP oBag = new SP();
					
		try
		{
				
		if (!spBag.existsAndNotBlank(PARAM_KEY_MSG_CHANNEL)) {
			throw new KSPException(ErrorConstants.TM017_errorCode, "Kanal bilgisi boş olamaz.");
		}

		if (!spBag.existsAndNotBlank(PARAM_KEY_REGISTRY_NO)) {
			throw new KSPException(ErrorConstants.TM016_errorCode, "Sicil bilgisi girilmelidir.");
		}	
			
		String  registryNo 		= spBag.getAsString(PARAM_KEY_REGISTRY_NO);
		String  transStartDate 	= spBag.getAsString(PARAM_KEY_TRANS_START_DATE);
		String  transEndDate 	= spBag.getAsString(PARAM_KEY_TRANS_END_DATE);
		String  channel			= spBag.getAsString(PARAM_KEY_MSG_CHANNEL);	

		int maxRowCount =  Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(AccountConstants.EYATIRIMCI_REGISTRY_DIVIDEND_INFO_MAX_LMT, "5000").getKeyValue());
		
		if (!channel.equals(String.valueOf(BaseConstants.CHANNEL_EYATIRIMCI))) {
			throw new KSPException(ErrorConstants.TM018_errorCode, "İletilen mesaj kanalı ile işlem yapılamamaktadır.");
		}
		
		if (!spBag.existsAndNotBlank(PARAM_KEY_REGISTRY_NO)) {
			throw new KSPException(ErrorConstants.TM016_errorCode, "Sicil bilgisi girilmelidir.");
		}	
		if (StringUtils.isBlank(transStartDate) || StringUtils.isBlank(transEndDate)) {
			throw new KSPException(ErrorConstants.US212_errorCode, "Başlangıç ve bitiş  tarih ve saat bilgileri girilmelidir  ");
		}

		if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(transEndDate), new MKKDateTime(transStartDate))) {
			throw new KSPException(ErrorConstants.OI22_errorCode, "Başlangıç tarihi bitiş tarihinden küçük olmalıdır.");
		}
	
		session 	= HibernateUtil.getSession();	
		StringBuilder sqlStr 	= new StringBuilder();			
				
		sqlStr.append("SELECT MIHR.MBR_ID IHRACCI_UYE_KOD, ");
		sqlStr.append("       MIHR.TITLE IHRACCI_UNVAN, ");
		sqlStr.append("       MIHR.TAX_NO VKN,");
		sqlStr.append("       TAX_OFF_DESC VERGI_DAIRESI,");  
		sqlStr.append("       I.ISIN, ");
		sqlStr.append("       I.ISIN_DESC, ");
		sqlStr.append("       IM.EXCH_CODE, ");
		sqlStr.append("       IM.GROUP_CODE, ");
		sqlStr.append("       SAD.ADD_DEF_CODE, ");
		sqlStr.append("       MAK.MBR_ID YK_KODU, ");
		sqlStr.append("       MAK.TITLE YK_UNVAN, ");
		sqlStr.append("       AIM.MBR_ACC_NO MULKIYET_HESAP_NO, ");
		sqlStr.append("       SUM(TEMETTU.KULLANILAN_BAKIYE) TKULLANILAN_BAKIYE, ");
		sqlStr.append("       TEMETTU.BRUT_ORAN, ");
		sqlStr.append("       TEMETTU.NET_ORAN, ");
		sqlStr.append("       SUM(TEMETTU.NB_TEMETTU) TEMETTU,");
		sqlStr.append("       TEMETTU.ODEME_TARIHI ");
		sqlStr.append("  FROM MEMBERS MIHR, ");
		sqlStr.append("       TAX_OFFICES VERGI_D,");
		sqlStr.append("       ISINS I, ");
		sqlStr.append("       ISINS_MICS IM, ");
		sqlStr.append("       SEC_ADDITIONAL_DEFS SAD, ");
		sqlStr.append("       MEMBERS MAK, ");
		sqlStr.append("       ACCS_IN_MBRS AIM, ");
		sqlStr.append("        ( SELECT SRU.MBR_ID_OID, ");
		sqlStr.append("                 SRU.ACC_ID_OID, ");
		sqlStr.append("                 SRU.SUB_ACC_CODE_OID, ");
		sqlStr.append("                 SRU.ISIN_MIC_OID, ");
		sqlStr.append("                 SRU.ADD_DEF_CODE_OID, ");
		sqlStr.append("                 (SRU.BAL_SUBJECT_TO_RU * NVL (AI.PARTNER_PCT,100) / 100) AS KULLANILAN_BAKIYE, ");
		sqlStr.append("                 TO_CHAR(SRU.RU_PROCESS_DATE, 'DD/MM/YYYY') AS ODEME_TARIHI,");
		sqlStr.append("                 SRID.DIVIDENT_BRUT_RATIO AS BRUT_ORAN, ");
		sqlStr.append("                 SRID.DIVIDENT_RATIO AS NET_ORAN, ");
		sqlStr.append("                 (SRU.AMOUNT * NVL (AI.PARTNER_PCT, 100) / 100) AS NB_TEMETTU");
		sqlStr.append("           FROM  SEC_RU_INFO_DIVIDENT SRID, ");
		sqlStr.append("                 SEC_RU_INFOS SRI, ");
		sqlStr.append("                 CORRBANK_ACC_TRANSACTIONS cat, ");
		sqlStr.append("                 SEC_RIGHT_USERS SRU, ");
		sqlStr.append("                 ACCOUNT_IDENTITIES AI, ");
		sqlStr.append("                 INVESTORS I ");
		sqlStr.append("           WHERE SRID.RECORD_STATUS = 'A' ");
		sqlStr.append("             AND SRI.RECORD_STATUS = 'A' ");
		sqlStr.append("             AND SRU.RECORD_STATUS = 'A' ");
		sqlStr.append("             AND CAT.RECORD_STATUS (+) = 'A' ");
		sqlStr.append("             AND SRU.CORR_BANK_TRANS_OID = CAT.OBJID (+) ");
		sqlStr.append("             AND SRI.OBJID = SRID.RU_INFOS_OID ");
		sqlStr.append("             AND SRID.RU_INFOS_OID = SRU.RU_INFOS_OID ");
		sqlStr.append("             AND SRU.RU_TYPE IN ('15', '16', '17') ");
		sqlStr.append("             AND SRU.RU_INFOS_OID = SRI.OBJID ");
		sqlStr.append("             AND AI.REGISTRY_NO_OID = I.OBJID ");
		sqlStr.append("             AND AI.CSD_ACC_ID_OID = SRU.ACC_ID_OID ");
		sqlStr.append("             AND AI.MBR_ID_OID = SRU.MBR_ID_OID ");
		sqlStr.append("             AND SRU.SUB_ACC_CODE_OID != 'RHNA' ");
		sqlStr.append("             AND SRU.OP_STAT IN ('OK', 'OL') ");
		sqlStr.append("             AND I.REGISTRY_NO = :registryNo ");
		sqlStr.append("             AND SRI.TRANS_DATE BETWEEN TO_DATE(:transStartDate, 'YYYYMMDD') AND TO_DATE(:transEndDate, 'YYYYMMDD') ");
		sqlStr.append("    UNION ALL ");
		sqlStr.append("     SELECT PL.SDR_MBR_ID_OID, ");
		sqlStr.append("          PL.SDR_ACC_ID_OID, ");
		sqlStr.append("          SRU.SUB_ACC_CODE_OID, ");
		sqlStr.append("          SRU.ISIN_MIC_OID, ");
		sqlStr.append("          SRU.ADD_DEF_CODE_OID, ");
		sqlStr.append("          (SRU.BAL_SUBJECT_TO_RU * NVL (AI.PARTNER_PCT,100) / 100) AS KULLANILAN_BAKIYE,");
		sqlStr.append("          TO_CHAR(SRU.RU_PROCESS_DATE, 'DD/MM/YYYY') AS ODEME_TARIHI,");
		sqlStr.append("          SRID.DIVIDENT_BRUT_RATIO AS BRUT_ORAN, ");
		sqlStr.append("          SRID.DIVIDENT_RATIO AS NET_ORAN, ");
		sqlStr.append("          (SRU.AMOUNT * NVL (AI.PARTNER_PCT, 100) / 100) AS NB_TEMETTU");
		sqlStr.append("     FROM SEC_RU_INFO_DIVIDENT SRID, ");
		sqlStr.append("          SEC_RU_INFOS SRI, ");
		sqlStr.append("          CORRBANK_ACC_TRANSACTIONS CAT, ");
		sqlStr.append("          SEC_RIGHT_USERS SRU, ");
		sqlStr.append("          ACCOUNT_IDENTITIES AI, ");
		sqlStr.append("          INVESTORS I, ");
		sqlStr.append("          PL_LIST PL ");
		sqlStr.append("    WHERE SRID.RECORD_STATUS = 'A' ");
		sqlStr.append("      AND SRI.RECORD_STATUS = 'A' ");
		sqlStr.append("      AND SRU.RECORD_STATUS = 'A' ");
		sqlStr.append("      AND CAT.RECORD_STATUS (+) = 'A' ");
		sqlStr.append("      AND SRU.CORR_BANK_TRANS_OID = CAT.OBJID (+) ");
		sqlStr.append("      AND SRI.OBJID = SRID.RU_INFOS_OID ");
		sqlStr.append("      AND SRID.RU_INFOS_OID = SRU.RU_INFOS_OID ");
		sqlStr.append("      AND SRU.RU_TYPE IN ('15', '16', '17') ");
		sqlStr.append("      AND SRU.RU_INFOS_OID = SRI.OBJID ");
		sqlStr.append("      AND AI.REGISTRY_NO_OID = I.OBJID ");
		sqlStr.append("      AND SRU.PL_LIST_OID IS NOT NULL ");
		sqlStr.append("      AND SRU.PL_LIST_OID = PL.OBJID ");
		sqlStr.append("      AND AI.CSD_ACC_ID_OID = PL.SDR_ACC_ID_OID ");
		sqlStr.append("      AND SRU.SUB_ACC_CODE_OID = 'RHNA' ");
		sqlStr.append("      AND PL.RCV_SUBACC_NO_OID = SRU.SUB_ACC_CODE_OID ");
		sqlStr.append("      AND PL.RCV_ACC_ID_OID = SRU.ACC_ID_OID ");
		sqlStr.append("      AND PL.RCV_MBR_ID_OID = SRU.MBR_ID_OID ");
		sqlStr.append("      AND SRU.OP_STAT IN ('OK', 'OL') ");
		sqlStr.append("      AND SRI.TRANS_DATE BETWEEN TO_DATE(:transStartDate, 'YYYYMMDD') AND TO_DATE(:transEndDate, 'YYYYMMDD') ");
		sqlStr.append("      AND I.REGISTRY_NO = :registryNo) TEMETTU ");
		sqlStr.append("  WHERE MIHR.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND I.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND IM.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND SAD.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND MAK.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND AIM.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND VERGI_D.RECORD_STATUS = 'A' ");
		sqlStr.append("    AND MIHR.OBJID = I.MBR_ID_OID ");
		sqlStr.append("    AND IM.OBJID = TEMETTU.ISIN_MIC_OID ");
		sqlStr.append("    AND I.OBJID = IM.ISIN_OID ");
		sqlStr.append("    AND SAD.OBJID = TEMETTU.ADD_DEF_CODE_OID ");
		sqlStr.append("    AND AIM.CSD_ACC_ID_OID = TEMETTU.ACC_ID_OID ");
		sqlStr.append("    AND MAK.OBJID = AIM.MBR_ID_OID ");
		sqlStr.append("    AND VERGI_D.TAX_OFF_CODE = MIHR.TAXOFFICE ");
		sqlStr.append(" GROUP BY  MIHR.MBR_ID, ");
		sqlStr.append("           MIHR.TITLE, ");
		sqlStr.append("           MIHR.TAX_NO,");
		sqlStr.append("           VERGI_D.TAX_OFF_DESC,");
		sqlStr.append("           I.ISIN, ");
		sqlStr.append("           I.ISIN_DESC, ");
		sqlStr.append("           IM.EXCH_CODE, ");
		sqlStr.append("           IM.GROUP_CODE, ");
		sqlStr.append("           SAD.ADD_DEF_CODE, ");
		sqlStr.append("           MAK.MBR_ID, ");
		sqlStr.append("           MAK.TITLE, ");
		sqlStr.append("           AIM.MBR_ACC_NO, ");
		sqlStr.append("           TEMETTU.BRUT_ORAN, ");
		sqlStr.append("           TEMETTU.NET_ORAN, ");
		sqlStr.append("           TEMETTU.ODEME_TARIHI ");
		sqlStr.append(" ORDER BY  MIHR.MBR_ID, TEMETTU.ODEME_TARIHI,SAD.ADD_DEF_CODE, MAK.MBR_ID,AIM.MBR_ACC_NO");

	
		Query<Object> queryList = session.createSQLQuery(sqlStr.toString());		
		queryList.setMaxResults(maxRowCount);
		queryList.setParameter("registryNo", registryNo);
		queryList.setParameter("transStartDate", transStartDate);
		queryList.setParameter("transEndDate", transEndDate);
		
		List<Object> list = queryList.list();
		
		if (list.isEmpty()) {
			throw new KSPException(ErrorConstants.YF92_errorCode, "Kayıt bulunamadı.");
		}else{			
			Object[] rows = null;
			for (int i = 0; i < list.size(); i++) {
				rows = (Object[]) list.get(i);
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_IHR_MBR_ID, Tools.defaultEmptyIfNull(rows[0]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_IHR_TITLE, Tools.defaultEmptyIfNull(rows[1]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TAX_NO, Tools.defaultEmptyIfNull(rows[2]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TAX_OFF_DESC, Tools.defaultEmptyIfNull(rows[3]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN, Tools.defaultEmptyIfNull(rows[4]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ISIN_DESC, Tools.defaultEmptyIfNull(rows[5]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_EXCH_CODE, Tools.defaultEmptyIfNull(rows[6]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_GROUP_CODE, Tools.defaultEmptyIfNull(rows[7]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_ADD_DEF_CODE, Tools.defaultEmptyIfNull(rows[8]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_YK_MBR_ID, Tools.defaultEmptyIfNull(rows[9]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_YK_TITLE, Tools.defaultEmptyIfNull(rows[10]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_MULK_MBR_ACC_NO, Tools.defaultEmptyIfNull(rows[11]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TKULLANILAN_BAKIYE, Tools.defaultEmptyIfNull(rows[12]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TBRUT_ORAN, Tools.defaultEmptyIfNull(rows[13]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TNET_ORAN, Tools.defaultEmptyIfNull(rows[14]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TEMETTU, Tools.defaultEmptyIfNull(rows[15]));
				oBag.put(PARAM_KEY_LIST, i, PARAM_KEY_TODEME_TARIHI, Tools.defaultEmptyIfNull(rows[16]));
				
			}
		}
	}
	catch (Exception e) {
		ExceptionHandler.throwException(e);
	}
	finally {
		if (session != null) {
			session.close();
		}
	}
	return oBag;
}
	
}// end class