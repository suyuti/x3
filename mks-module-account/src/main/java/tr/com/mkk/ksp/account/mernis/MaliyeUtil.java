package tr.com.mkk.ksp.account.mernis;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.google.gson.Gson;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo.AddressInfo;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo.JobInfo;
import tr.com.mkk.ksp.account.orm.Maliye;
import tr.com.mkk.ksp.account.orm.MaliyeInquiryLog;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RemoteService;
import tr.com.mkk.ksp.core.conf.ConfigurationFacade;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Maliye işlemlerinde kullanılan fonksiyonları içerir.
 * 
 * @author merden
 */
@Component(name = MksComponent.Account)
public class MaliyeUtil implements KSPConstants {

	private static int ERR_SUCCESS = 0;
	private static int ERR_SYSTEM = 9999;
	private static int SORGU_TIPI_MALIYE = 1;

	public static Maliye getMaliye(String taxNo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select mly from Maliye mly where " +
					"mly.taxNo=:taxNo");
			query.setParameter("taxNo", taxNo);
			List list = query.list();
			if (list.size() > 0) {
				return (Maliye) list.get(0);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * ACCOUNT_CREATE_MALIYE_INQUIRY_LOG
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CREATE_MALIYE_INQUIRY_LOG, queueName = "MERNIS_MALIYE_LOG_QUEUE")
	public SP createMaliyeInquryLog(SP spIn) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();
			MaliyeInquiryLog maliyeLog = new MaliyeInquiryLog();
			try {
				if (spIn.get("TAX_NO").toString().length() > 11)
					throw new KSPException(ErrorConstants.TM934_errorCode, "Mernis bilgisi 11 karakterden büyük olamaz.");
				else
					maliyeLog.setTaxNo(spIn.get("TAX_NO").toString());
			}
			catch (NullPointerException e) {
				MkkLogger.log(MkkLevel.ERROR, e.getMessage());
				return new SP();
			}

			if (spIn.existsKey("MERSIS_NO"))
				maliyeLog.setMersisNo(spIn.getAsString("MERSIS_NO"));

			String platform = ConfigurationFacade.getInstance().getProperty("mernisQueryEnvironment", "Unknown");
			maliyeLog.setEnvironment(platform.toUpperCase());
			maliyeLog.setMsgIdOid(spIn.getAsString("MSG_ID_OID"));
			Date date = MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString());
			maliyeLog.setOpDate(date);
			maliyeLog.setMbrId(spIn.getAsString("MBR_ID"));
			if (spIn.getAsString("OP_STAT").length() > 25)
				throw new KSPException(ErrorConstants.TM932_errorCode, "Durum kodu bilgisi 25 karakterden büyük olamaz.");
			else
				maliyeLog.setOpStat(spIn.getAsString("OP_STAT"));

			if (spIn.existsKey("ERROR_REASON")) {
				maliyeLog.setErrorReason((spIn.getAsString("ERROR_REASON").length() > 250) ? spIn.getAsString("ERROR_REASON").substring(0, 249)
						: spIn.getAsString("ERROR_REASON"));
			}

			if (spIn.existsKey("ORDER_COUNT"))
				maliyeLog.setOrderCount(spIn.get("ORDER_COUNT").toInteger());
			else
				maliyeLog.setOrderCount(1);

			if (spIn.existsKey("QUERY_TYPE"))
				maliyeLog.setQueryType(spIn.getAsString("QUERY_TYPE"));

			if (spIn.existsKey("QUERY_RESPONSE"))
				maliyeLog.setQueryResponse(HibernateUtil.stringToClob(spIn.getAsString("QUERY_RESPONSE")));
			else {
				maliyeLog.setQueryResponse(HibernateUtil.stringToClob(""));
			}

			session.save(maliyeLog);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_VALIDATE_MALIYE MAliyeye sorgu yaparak ilgili VKN için bilgileri bulur.(PRT-12281)
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_VALIDATE_MALIYE)
	public final static SP validateMaliye(SP spIn) throws KSPException {

		try {
			SP spOut = new SP();
			TaxIdentityInfo maliyeVkn = getMaliyeTaxInfo(spIn.getAsString("VKN"), spIn.existsAndNotBlank("SENDER_MEMBER") ? spIn.getAsString("SENDER_MEMBER") : KSPConstants.MKK_CODE,
					spIn.existsAndNotBlank("MESSAGE_OID") ? spIn.getAsString("MESSAGE_OID") : "0");
			if (StringUtils.isEmpty(maliyeVkn.getErrDesc())) {
				// Save Maliye to Maliye table
				insertMaliye(maliyeVkn);

				spOut.put("NAME", maliyeVkn.getFirstName());
				spOut.put("LASTNAME", StringUtils.isEmpty(maliyeVkn.getFirstName()) ? "" : maliyeVkn.getLastName());
				spOut.put("BIRTH_DATE", "");
				spOut.put("TITLE", maliyeVkn.getTitle());
				spOut.put("MOTHER_NAME", "");
				spOut.put("FATHER_NAME", maliyeVkn.getFatherName());
				spOut.put("COMPANY_TYPE", maliyeVkn.getCommpanyType());
				spOut.put("FAAL_TERK_BILGISI", maliyeVkn.getFaalTerkBilgisi());
				spOut.put("ISE_BASLAMA_TARIHI", maliyeVkn.getIseBaslamaTarihi());
				spOut.put("ISI_BIRAKMA_TARIHI", maliyeVkn.getIsiBirakmaTarihi());
				spOut.put("POTANSIYEL_MI", maliyeVkn.getPotansiyelMi());
				spOut.put("TAX_CODE", maliyeVkn.getTaxCode());
				spOut.put("TAX_NO", maliyeVkn.getTaxNo());
				spOut.put("TAX_OFFICE_NAME", maliyeVkn.getTaxOfficeName());
				spOut.put("ONAY", true);
			}
			else {
				spOut.put("ERROR_DESC", maliyeVkn.getErrDesc());
			}
			return spOut;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_VALIDATE_MALIYE MAliyeye sorgu yaparak ilgili VKN için bilgileri bulur.(PRT-12281)
	 */
	@RemoteService
	@MksService(serviceName = MksServiceEnum.ACCOUNT_VALIDATE_MALIYE_WITH_CACHE)
	public final static SP validateMaliyeWithCache(SP spIn) throws KSPException {
		try {
			// First check cache
			String taxNo = spIn.getAsString("VKN");
			Maliye maliyeInfo = getMaliye(taxNo);
			if (maliyeInfo != null) {

				SP spOut = new SP();
				spOut.put("NAME", maliyeInfo.getFirstName());
				spOut.put("LASTNAME", StringUtils.isEmpty(maliyeInfo.getFirstName()) ? "" : maliyeInfo.getLastName());
				spOut.put("BIRTH_DATE", "");
				spOut.put("TITLE", maliyeInfo.getTitle());
				spOut.put("MOTHER_NAME", "");
				spOut.put("FATHER_NAME", maliyeInfo.getFatherName());
				spOut.put("COMPANY_TYPE", maliyeInfo.getCompanyType());
				spOut.put("FAAL_TERK_BILGISI", maliyeInfo.getActiveAbandonmentInfo());
				spOut.put("ISE_BASLAMA_TARIHI", MKKDateTimeUtil.formatAsMKKDate(maliyeInfo.getWorkStartDate()));
				spOut.put("ISI_BIRAKMA_TARIHI", MKKDateTimeUtil.formatAsMKKDate(maliyeInfo.getWorkEndDate()));
				spOut.put("POTANSIYEL_MI", StringUtils.equals(maliyeInfo.getPotantialMi(), "1") ? "true" : "false");
				spOut.put("TAX_CODE", maliyeInfo.getTaxCode());
				spOut.put("TAX_NO", maliyeInfo.getTaxNo());
				spOut.put("TAX_OFFICE_NAME", maliyeInfo.getTaxOfficeName());
				spOut.put("ONAY", true);

				return spOut;
			}

			// If not exists in cache, get from KPS (Online)
			spIn.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MALIYE);
			return ServiceExecuter.execute(spIn);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static TaxIdentityInfo getMaliyeTaxInfo(String taxNo, String mbrId, String msgOid) {
		TaxIdentityInfo taxIdentityInfo = new TaxIdentityInfo();
		try {
			taxIdentityInfo = maliyeQueryDP(taxNo.toString(), mbrId, msgOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return taxIdentityInfo;
	}

	public static TaxIdentityInfo maliyeQueryDP(String taxNo) throws KSPException {
		return maliyeQueryDP(taxNo, KSPConstants.MKK_CODE, "0");
	}

	/**
	 * Maliye sorgusu
	 * 
	 * @param mernisList
	 * @return
	 * @throws KSPException
	 */
	public static TaxIdentityInfo maliyeQueryDP(String taxNo, String mbrId, String msgOid) throws KSPException {

		SP reqSP = new SP();
		TaxIdentityInfo taxIdentity = new TaxIdentityInfo();
		SP retSP = null;

		try {

			reqSP.put("TAX_NO", taxNo);
			reqSP.setServiceName(MksServiceEnum.OI_MALIYE_GIB_QUERY);

			retSP = ServiceExecuter.execute(reqSP);
			taxIdentity.setCommpanyType(retSP.getAsString("SIRKET_TURU"));
			taxIdentity.setFaalTerkBilgisi(retSP.getAsString("FAAL_TERK_BILGISI"));
			taxIdentity.setFatherName(retSP.getAsString("BABA_ADI"));
			taxIdentity.setFirstName(retSP.getAsString("ADI"));
			taxIdentity.setLastName(retSP.getAsString("SOYADI"));
			taxIdentity.setIseBaslamaTarihi(retSP.getAsString("ISE_BASLAMA_TARIHI"));
			taxIdentity.setIsiBirakmaTarihi(retSP.getAsString("ISI_BIRAKMA_TARIHI"));
			taxIdentity.setPotansiyelMi(retSP.getAsString("POTANSIYEL_MI"));
			taxIdentity.setTaxCode(retSP.getAsString("VD_KODU"));
			taxIdentity.setTaxNo(retSP.getAsString("VERGI_NO"));
			taxIdentity.setTaxOfficeName(retSP.getAsString("VD_ADI"));
			taxIdentity.setTitle(StringUtils.isNotEmpty(retSP.getAsString("ADI")) ? "" : retSP.getAsString("SOYADI"));

			List addressInfList = new ArrayList<AddressInfo>();
			TaxIdentityInfo.AddressInfo addressInf = null;
			for (int i = 0; i < retSP.getSize("ADDRESS_LIST"); i++) {

				addressInf = new AddressInfo();

				addressInf.setCaddeSokak(retSP.getAsString("ADDRESS_LIST", i, "CADDE_SOKAK"));
				addressInf.setMahalleSemt(retSP.getAsString("ADDRESS_LIST", i, "MAHALLE_SEMT"));
				addressInf.setKapiNo(retSP.getAsString("ADDRESS_LIST", i, "KAPI_NO"));
				addressInf.setDaireNo(retSP.getAsString("ADDRESS_LIST", i, "DAIRE_NO"));
				addressInf.setIlceAdi(retSP.getAsString("ADDRESS_LIST", i, "ILCE_ADI"));
				addressInf.setIlKodu(retSP.getAsString("ADDRESS_LIST", i, "IL_KODU"));
				addressInf.setAddressType(retSP.getAsString("ADDRESS_LIST", i, "ADDRESS_TYPE"));
				addressInfList.add(addressInf);
			}

			if (addressInfList.size() > 0)
				taxIdentity.setAdresList(addressInfList);

			List jobInfoList = new ArrayList<AddressInfo>();
			TaxIdentityInfo.JobInfo jobInf = null;
			for (int i = 0; i < retSP.getSize("MESLEK_BILGISI"); i++) {

				jobInf = new JobInfo();

				jobInf.setMeslekAdi(retSP.getAsString("MESLEK_BILGISI", i, "MESLEK_ADI"));
				jobInf.setMeslekKodu(retSP.getAsString("MESLEK_BILGISI", i, "MESLEK_KODU"));
				jobInfoList.add(jobInf);
			}

			if (jobInfoList.size() > 0)
				taxIdentity.setJobList(jobInfoList);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "maliyeQueryDP >> taxIdentity error: ", e);
			if(StringUtils.contains(e.getMessage(), ErrorConstants.MS001_errorCode))			
				taxIdentity.setErrDesc(new KSPException(ErrorConstants.TM799_errorCode, "Vergi No Maliye'de tanımlı değil: {0}", new String[] {AccountConstants.HATALI_VKN + " : " + taxNo}).getMessage());
			else
				taxIdentity.setErrDesc(new KSPException(e).getMessage());
		}
		finally {
			try {
				SP spin = new SP();
				spin.put("TAX_NO", taxNo);
				spin.put("MBR_ID", mbrId);
				spin.put("MSG_ID_OID", msgOid);
				spin.put("OP_STAT", StringUtils.isEmpty(taxIdentity.getErrDesc()) ? String.valueOf(ERR_SUCCESS) : String.valueOf(ERR_SYSTEM));
				spin.put("QUERY_TYPE", SORGU_TIPI_MALIYE);
				spin.put("QUERY_RESPONSE", new Gson().toJson(taxIdentity));
				spin.put("ERROR_REASON", StringUtils.isEmpty(taxIdentity.getErrDesc()) ? "" : taxIdentity.getErrDesc());
				spin.setServiceName(MksServiceEnum.ACCOUNT_CREATE_MALIYE_INQUIRY_LOG);
				ServiceExecuter.executeInQueueNewTx(spin, JMSConstants.WEBLOGIC_JMS_MERNIS_MALIYE_LOG_QUEUE);
			}
			catch (KSPException kspe) {
				MkkLogger.log(MkkLevel.WARN, null, kspe);
			}
		}

		return taxIdentity;
	}

	public static void insertMaliye(TaxIdentityInfo taxInfo) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			boolean bExists = false;

			Maliye maliye = null;

			maliye = MaliyeUtil.getMaliye(taxInfo.getTaxNo());
			if (StringUtils.isEmpty(taxInfo.getErrDesc())) {
				if (maliye == null)
					maliye = new Maliye();
				else
					bExists = true;

				maliye.setTaxNo(taxInfo.getTaxNo());
				maliye.setFatherName(taxInfo.getFatherName());
				maliye.setTitle(taxInfo.getTitle());
				maliye.setFirstName(taxInfo.getFirstName());
				if (StringUtils.isNotBlank(taxInfo.getFirstName()))
					maliye.setLastName(taxInfo.getLastName());
				maliye.setTaxCode(taxInfo.getTaxCode());
				maliye.setTaxOfficeName(taxInfo.getTaxOfficeName());
				maliye.setCompanyType(taxInfo.getCommpanyType());
				maliye.setWorkStartDate(MKKDateTimeUtil.parseMKKDateFormattedString(taxInfo.getIseBaslamaTarihi()));
				maliye.setWorkEndDate(MKKDateTimeUtil.parseMKKDateFormattedString(taxInfo.getIsiBirakmaTarihi()));
				maliye.setActiveAbandonmentInfo(taxInfo.getFaalTerkBilgisi());
				maliye.setPotantialMi(StringUtils.equals(taxInfo.getPotansiyelMi(), "true") ? "1" : "0");
				maliye.setErrCode(Integer.toString(taxInfo.getErrCode()));
				maliye.setRead(AccountConstants.READ);

				if (null != taxInfo.getAdresList()) {
					List<AddressInfo> addressList = taxInfo.getAdresList();
					for (int i = 0; i < addressList.size(); i++) {
						AddressInfo adress = (AddressInfo) addressList.get(i);
						if (StringUtils.equals(adress.getAddressType(), AccountConstants.ADDRESS_TYPE_HOME)) {
							maliye.setHomeCity(adress.getIlKodu());
							maliye.setHomeCounty(adress.getIlceAdi());
							maliye.setHomeAddress(adress.getMahalleSemt() + " " + adress.getCaddeSokak() + " " + adress.getKapiNo() + " " + adress.getDaireNo());
						}
						else {
							maliye.setWorkCity(adress.getIlKodu());
							maliye.setWorkCounty(adress.getIlceAdi());
							maliye.setWorkAddress(adress.getMahalleSemt() + " " + adress.getCaddeSokak() + " " + adress.getKapiNo() + " " + adress.getDaireNo());
						}
					}
				}

				if (null != taxInfo.getJobList()) {
					List jobList = taxInfo.getJobList();
					String jobCodeName = "";
					StringBuffer buf = new StringBuffer();
					for (int i = 0; i < jobList.size(); i++) {
						JobInfo job = (JobInfo) jobList.get(i);
						buf.append(job.getMeslekKodu() + "-" + job.getMeslekAdi() + ",");
					}
					jobCodeName = buf.toString();
					jobCodeName = jobCodeName.substring(0, jobCodeName.length() - 1);

					maliye.setJobCodeName(HibernateUtil.stringToClob(jobCodeName));
				}
				if (!bExists) {
					session.save(maliye);
					session.flush();
				}
				else {
					session.update(maliye);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

}