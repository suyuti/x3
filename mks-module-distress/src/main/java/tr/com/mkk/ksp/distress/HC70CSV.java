package tr.com.mkk.ksp.distress;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.InvBulkQueryLog;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CountryModel;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;

@Component(name = MksComponent.Distress)
public class HC70CSV {

	/**
	 * <b>Servis adi: </b>HC70_DISTRESS_ALL_IN_ONE_CSV <br>
	 * <b>Amac: </b> CSV yi isleyen servis <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HC70_DISTRESS_ALL_IN_ONE_CSV)
	public SP processCSV(SP spin) throws KSPException {
		String csvString = spin.getAsString("CSV");
		CsvReader csv = CsvReader.parse(csvString);
		try {
			String mernis;
			String taxNo;
			String seqNo = "";
			String csvRow = "";
			String messageOid = spin.getAsString("MESSAGE_OID");
			SP serviceSP;

			while (csv.readRecord()) {
				try {
					seqNo = csv.get(0);
					taxNo = csv.get(1);
					mernis = csv.get(2);

					csvRow = csv.getRawRecord();

					if ("".equals(taxNo) && "".equals(mernis)) {
						MessageDetailUtil.createMessageDetail(messageOid, seqNo, csvRow, ErrorConstants.TM544_errorCode, true);
						continue;
					}

					Investor investor = DistressUtil.getInvestorByMernisOrTaxNo(mernis, taxNo);
					if (investor == null) {
						MessageDetailUtil.createMessageDetail(messageOid, seqNo, csvRow, ErrorConstants.TM097_errorCode, true);
						continue;
					}

					serviceSP = new SP(spin);
					serviceSP.put("SEQ_NO", seqNo);
					serviceSP.put("TAX_NO", taxNo);
					serviceSP.put("MERNIS", mernis);
					serviceSP.put("EXECUTIVE_OFFICE", csv.get(3));
					serviceSP.put("FILE_NO", csv.get(4));
					serviceSP.put("PROCESS_TYPE", csv.get(5));
					serviceSP.put("REPORT_CODE", csv.get(6));
					serviceSP.put("REG_NO", investor.getRegistryNo());
					serviceSP.put("CSV_ROW", csvRow);
					serviceSP.setServiceName(MksServiceEnum.HC70_DISTRESS_PROCESS_MESSAGE);

					ServiceExecuter.executeInNewTx(serviceSP);

					MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, seqNo, csvRow, null);
				}
				catch (Exception e) {
					MessageDetailUtil.createMessageDetailWithNewTrx(messageOid, seqNo, csvRow, e);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>HC70_DISTRESS_PROCESS_MESSAGE <br>
	 * <b>Amac: </b> CSV nin her bir satirini isleyen servis <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HC70_DISTRESS_PROCESS_MESSAGE)
	public SP processMessage(SP spin) throws KSPException {
		try {
			String seqNo = spin.getAsString("SEQ_NO");
			String taxNo = spin.getAsString("TAX_NO");
			String mernis = spin.getAsString("MERNIS");
			String bildKurum = spin.getAsString("EXECUTIVE_OFFICE");
			String dosyaNo = spin.getAsString("FILE_NO");
			String hukukiIslemTuru = spin.getAsString("PROCESS_TYPE");
			String raporKodu = spin.getAsString("REPORT_CODE");
			String regNo = spin.getAsString("REG_NO");
			String csvRow = spin.getAsString("CSV_ROW");

			// Mesaja ilişkin bilgiler
			SP spService = new SP();
			spService.put("MESSAGE_ID", spin.getAsString("MESSAGE_ID"));
			spService.put("MESSAGE_OID", spin.getAsString("MESSAGE_OID"));
			spService.put("SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
			spService.put("TYPE", spin.getAsString("TYPE"));
			spService.put("SENDER_TYPE", spin.getAsString("SENDER_TYPE"));
			spService.put("SENDER", spin.getAsString("SENDER"));
			spService.put("PURPOSE", spin.getAsString("PURPOSE"));
			spService.put("MSG_FUNCTION_OID", spin.getAsString("MSG_FUNCTION_OID"));
			spService.put("SENDER_REFERENCE", spin.getAsString("SENDER_REFERENCE"));
			spService.put("ORDER_INDEX", seqNo);
			spService.put("CSV_ROW", csvRow);

			// -------------------------- (1) HC70_DISTRESS_INV_BALANCE_BULK_QUERY -------------------------------//
			SP invBalanceQuerySP = new SP(spService);
			invBalanceQuerySP.put("TAX_NO", taxNo);
			invBalanceQuerySP.put("MERNIS", mernis);
			invBalanceQuerySP.put("BILDIREN_KURUM", bildKurum);
			invBalanceQuerySP.put("DOSYA_NO", dosyaNo);
			invBalanceQuerySP.put("KARAR", hukukiIslemTuru);
			invBalanceQuerySP.put("FROM_CSV", "true");
			invBalanceQuerySP.setServiceName(MksServiceEnum.HC70_DISTRESS_INV_BALANCE_BULK_QUERY);
			ServiceExecuter.execute(invBalanceQuerySP);

			if ("H".equals(hukukiIslemTuru)) {
				// -------------------------- (2) HC70_DISTRESS_DORMANT_ACCOUNTS_ENTRY -------------------------------//
				SP dormantAccountsEntrySP = new SP(spService);
				dormantAccountsEntrySP.put("REG_NO", regNo);
				dormantAccountsEntrySP.put("GONDEREN", bildKurum);
				dormantAccountsEntrySP.put("OP_TYPE", hukukiIslemTuru);
				dormantAccountsEntrySP.put("FILE_NO", dosyaNo);
				dormantAccountsEntrySP.put("GONDEREN", bildKurum);
				dormantAccountsEntrySP.put("EMAIL_NOTIF", false);
				dormantAccountsEntrySP.put("FROM_CSV", true);
				dormantAccountsEntrySP.put("AMOUNT", 0);
				dormantAccountsEntrySP.setServiceName(MksServiceEnum.HC70_DISTRESS_DORMANT_ACCOUNTS_ENTRY);
				ServiceExecuter.execute(dormantAccountsEntrySP);
			}

			// -------------------------- (3) MKK_HC_CREATE_AUTO_DISTRESS -------------------------------//
			try {
				SP autoDistressSP = new SP(spService);
				autoDistressSP.put("MKK_HC_SENDER_MEMBER", spin.getAsString("SENDER_MEMBER"));
				autoDistressSP.put("MKK_HC_SENDER", spin.getAsString("SENDER"));
				autoDistressSP.put("MKK_HC_VERGI_DAIRESI", "");
				autoDistressSP.put("MKK_HC_BILDIRIM_TARIHI", new MKKDateTime(true).toDateString());
				autoDistressSP.put("MKK_HC_ALACAK_PARA_BIRIMI", KSPConstants.CURR_CODE_TRL);
				autoDistressSP.put("MKK_HC_BEKLENEN_ALACAK", "0");
				autoDistressSP.put("MKK_HC_FERILERI_ICER", "1");
				autoDistressSP.put("MKK_HC_OTOMATIK_HACIZ", "1");
				autoDistressSP.put("MKK_RT_MSG_ID", spin.getAsString("MESSAGE_ID"));
				autoDistressSP.put("MKK_HC_SOURCE", DistressConstants.MSG_CHANNEL_CSV);
				autoDistressSP.put("MKK_HC_MSG_OID", spin.getAsString("MESSAGE_OID"));
				autoDistressSP.put("MKK_HC_ICRA_DAIRESI", bildKurum);
				autoDistressSP.put("MKK_HC_DOSYA_NUMARASI", dosyaNo);
				autoDistressSP.put("MKK_HC_ALACAK_MIKTARI", 0);
				autoDistressSP.put("MKK_HC_KARAR", hukukiIslemTuru);
				autoDistressSP.put("MKK_HC_ACIKLAMA", "");
				autoDistressSP.put("MKK_HC_YATIRIMCI_SICIL", regNo);
				autoDistressSP.put("MKK_HC_INV_REG_NO_TABLE", 0, "REG_NO", regNo);
				autoDistressSP.put("FROM_HC70", true);
				autoDistressSP.setServiceName(MksServiceEnum.MKK_HC_CREATE_AUTO_DISTRESS);
				ServiceExecuter.execute(autoDistressSP);
			}
			catch (KSPException e) {
				if (!e.getCode().equals(ErrorConstants.B001_errorCode))
					throw e;
			}

			// -------------------------- (4) ACCOUNT_TH104_CREATE_PDF_REPORTS -------------------------------//
			SP createPDFReportSP = new SP(spService);
			createPDFReportSP.put("REGISTRY_NO", regNo);
			createPDFReportSP.put("REPORT_NAME", raporKodu);
			createPDFReportSP.put("REPORT_CLASS", raporKodu);
			createPDFReportSP.put("MEMBER", spin.getAsString("SENDER_MEMBER"));
			createPDFReportSP.put("USER_CODE", spin.getAsString("SENDER"));
			createPDFReportSP.put("DOSYA_NO", dosyaNo);
			createPDFReportSP.put("BILDIREN_KURUM", bildKurum);
			createPDFReportSP.put("EVRAK_NO", dosyaNo);
			createPDFReportSP.put("HC10_DOCUMENT_NO", CacheUtil.getGeneralParamByKeyCode("HC10_DOCUMENT_NO_PREFIX").getKeyValue());
			addReportCriterias(createPDFReportSP, raporKodu);

			createPDFReportSP.setServiceName(MksServiceEnum.ACCOUNT_TH104_CREATE_PDF_REPORTS);
			ServiceExecuter.executeInNewTx(createPDFReportSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	/**
	 * <b>Servis adi: </b>HC70_DISTRESS_DORMANT_ACCOUNTS_ENTRY <br>
	 * <b>Amac: </b> Sicile ait tüm hesapları bularak her hesap için hesap hareketleştirme işlemini yapan servisi çağırır <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HC70_DISTRESS_DORMANT_ACCOUNTS_ENTRY)
	public SP invAccountDormants(SP spin) throws KSPException {
		String regNo = spin.getAsString("REG_NO"); // sicil no
		String opType = spin.getAsString("OP_TYPE");
		SP spout = new SP();
		Iterator<?> accIdentities = null;
		try {
			Investor inv = DistressUtil.getInvestorByRegNo(regNo);

			if (null == inv)
				throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");

			accIdentities = inv.getAccountIdentities().iterator();

			spout.putAll(spin);
			int index = 0;

			if (!accIdentities.hasNext())
				throw new KSPException(ErrorConstants.TM561_errorCode, "Sicile ait hesap numarası bulunmamaktadır.");

			AccountIdentity accIdentity;
			AccsInMbr aim;
			boolean hasBalance;
			boolean hasPlBalance;
			while (accIdentities.hasNext()) {
				accIdentity = (AccountIdentity) accIdentities.next();
				aim = accIdentity.getAccount().getAccsInMbrs();

				if (opType.equals("H")) {
					hasBalance = true;
					hasPlBalance = true;
				}
				else {
					hasBalance = DistressUtil.hasAccountBalance(aim.getAccount().getObjid());
					hasPlBalance = DistressUtil.hasAccountPlBalance(aim.getAccount().getObjid());
				}

				if (hasBalance || hasPlBalance) {
					spout.put("TABLE", index, "JOINT_ACC", accIdentity.getAccount().getJointAcc());
					spout.put("TABLE", index, "MBR_ID", aim.getMemberByMbrIdOid().getMbrId());
					spout.put("TABLE", index, "MBR_ACC_NO", aim.getMbrAccNo());
					spout.put("TABLE", index, "ACC_BAN_STAT", accIdentity.getAccount().getAccBannedStat());
					spout.put("TABLE", index, "PARTNER_PCT", accIdentity.getPartnerPct());
					spout.put("TABLE", index, "H_CHK", hasBalance);
					spout.put("TABLE", index, "R_CHK", hasPlBalance);
					index++;
				}
			}

			spout.setServiceName(MksServiceEnum.ACCOUNT_DORMANT_ACCOUNTS_ENTRY);
			spout.put("FROM_CSV", true);
			ServiceExecuter.execute(spout);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(accIdentities);
		}

		return spout;
	}

	/**
	 * <b>Servis adi: </b>HC70_DISTRESS_INV_BALANCE_BULK_QUERY <br>
	 * <b>Amac: </b> TH108 benzeri isleve sahip <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HC70_DISTRESS_INV_BALANCE_BULK_QUERY)
	public SP invBalancesBulkQuery(SP spin) throws KSPException {
		Session session = null;
		Iterator<?> addressIt = null;
		Iterator<?> accItr = null;
		try {
			String taxNo = spin.get("TAX_NO").toString();
			String mernis = spin.getAsString("MERNIS");
			String bildKurum = spin.getAsString("BILDIREN_KURUM");
			String dosyaNo = spin.getAsString("DOSYA_NO");
			String karar = spin.getAsString("KARAR");
			String msgOID = spin.getAsString("MESSAGE_OID");

			Investor investor = DistressUtil.getInvestorByMernisOrTaxNo(mernis, taxNo);

			InvBulkQueryLog invBulkQueryLog = new InvBulkQueryLog();
			invBulkQueryLog.setMsgIdOid(msgOID);
			if (StringUtils.isNotBlank(mernis))
				invBulkQueryLog.setReceivedMernis(new BigDecimal(mernis));
			invBulkQueryLog.setReceivedTaxNo(taxNo);
			invBulkQueryLog.setReceivedTitle(investor.getTitle());
			invBulkQueryLog.setExecutiveOffice(bildKurum);
			invBulkQueryLog.setFileNo(dosyaNo);
			invBulkQueryLog.setReason(karar);
			invBulkQueryLog.setInvestor(investor);
			invBulkQueryLog.setMernis(investor.getMernis());
			invBulkQueryLog.setTaxNo(investor.getTaxNo());
			invBulkQueryLog.setTitle(null != investor.getTitle() ? investor.getTitle() : investor.getFirstName() + " " + investor.getLastName());

			addressIt = investor.getAddress().iterator();
			while (addressIt.hasNext()) {
				Address address = (Address) addressIt.next();
				if (KSPConstants.ADRES_IRTIBAT.equals(address.getAddressClass())) {

					String addressStr = null != address.getAddress1() ? address.getAddress1() + " " : "";
					addressStr += null != address.getAddress2() ? address.getAddress2() + " " : "";
					addressStr += null != address.getAddress3() ? address.getAddress3() + " " : "";
					addressStr += null != address.getWard() ? address.getWard() + " " : "";
					addressStr += null != address.getDistrict() ? address.getDistrict() + " " : "";

					City city = null;
					if (null != address.getCityIdOId()) {
						city = CacheHelper.getCacheByOid(address.getCityIdOId(), City.class);
					}

					if (null != city) {
						if (null != address.getTownship()) {
							County county = CacheUtil.getCountyByCityAndCountyCode(city.getCityCode(), address.getTownship());

							if (null != county)
								addressStr += county.getCountyDesc() + "/" + city.getCityDesc() + " ";
						}
						else {
							addressStr += city.getCityDesc() + " ";
						}
					}

					if (null != address.getCountryCode()) {
						Country country = new CountryModel().findByCountryCode(address.getCountryCode());

						if (null != country) {
							addressStr += country.getCountryDesc();
						}
					}
					invBulkQueryLog.setAddress(addressStr.trim());
					invBulkQueryLog.setTel(address.getTel());
					invBulkQueryLog.setMobile(address.getMobile());
					break;
				}
				HibernateUtil.evict(address);
			}

			session = HibernateUtil.getSession();
			session.save(invBulkQueryLog);

			accItr = investor.getAccountIdentities().iterator();
			String key;
			HashSet accSet = new HashSet();
			while (accItr.hasNext()) {
				AccountIdentity accIdentity = (AccountIdentity) accItr.next();
				Account account = accIdentity.getAccount();
				key = investor.getObjid() + account.getObjid();

				if (accSet.add(key)) {
					SP tempSP = new SP();
					tempSP.putObject("INV_BULK_QUERY_LOG", invBulkQueryLog);
					tempSP.putObject("ACCOUNT", account);
					tempSP.setServiceName(MksServiceEnum.INSERT_BALANCE_DETAIL_INTO_BALANCE_LOG);
					ServiceExecuter.execute(tempSP);

					HibernateUtil.evict(account);
				}

				HibernateUtil.evict(accIdentity);
			}

			session.flush();
			return new SP();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(addressIt);
			HibernateUtil.closeIterator(accItr);
		}

		return null;
	}

	private static void addReportCriterias(SP in, String reportName) throws KSPException {
		in.put("FROM", "0");
		in.put("CHK_SELECT", "0");
		in.put("REPORT_CODE", reportName);
		String date = new MKKDateTime(true).toDateString();
		if (reportName.equals("RP021")) {
			in.put("MBR_ACC_NO", "0");
			in.put("MBR_ACC_NO2", "ZZZZZZZZZZZZZZZ");
			in.put("SICILLI", 0);
			in.put("OPENING_DATE1", "19000101");
			in.put("OPENING_DATE2", date);
		}
		else if (reportName.equals("RP019")) {
			in.put("MBR_ACC_NO", "0");
			in.put("MBR_ACC_NO2", "ZZZZZZZZZZZZZZZ");
			/**
			 * Asagidaki 2 satir rapor kriterlerinde gosterilmesi icin eklendi
			 **/
			in.put("HESAP_NO", "0");
			in.put("HESAP_NO2", "ZZZZZZZZZZZZZZZ");
			in.put("SICILLI", 1);
			in.put("OPENING_DATE1", "19000101");
			in.put("OPENING_DATE2", date);
		}
		else if (reportName.equals("RP172")) {
			in.put("MBR_ACC_NO", "");
			in.put("BALANCE_1", "0.000");
			in.put("BALANCE_2", "999999999999999.000");
			in.put("KRITER_TARIH", date);
			in.put("TARIH", date);
		}
		else if (reportName.equals("RP020")) {
			in.put("GUNCEL", "1");
			in.put("SICILLI", "1");
		}
		else if (reportName.equals("RP308")) {
			in.put("TARIH", date);
			in.put("BAKIYELI_MI", "1");
			in.put("ADRESLI_MI", "1");
			in.put("BALANCE_1", "0.000");
			in.put("BALANCE_2", "999999999999999.000");
			in.put("KIMLIKLI_MI", "0");
		}
		else if (reportName.equals("RP339") || reportName.equals("RP226")) {
			in.put("DIST_RMV_FLAG", "H");
			in.put("MKKSICILNO", in.getAsString("REGISTRY_NO"));
		}
	}

}