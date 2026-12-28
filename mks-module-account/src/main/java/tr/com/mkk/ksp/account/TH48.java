package tr.com.mkk.ksp.account;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.Person;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.InvLogFieldMapping;
import tr.com.mkk.ksp.account.orm.InvLogOperation;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.IbanUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InvLogFieldMappingModel;
import tr.com.mkk.ksp.member.orm.Sector;
import tr.com.mkk.ksp.member.orm.SubSector;

@Component(name = MksComponent.Account)
public class TH48 implements KSPConstants, ErrorConstants {

	public static void process_KIMLIK_BILGILERI_TAMAMLAMA_CSV_validator(SP spin) throws KSPException {
	}

	public static void process_KIMLIK_BILGILERI_TAMAMLAMA_validator(SP spin) throws KSPException {
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_KIMLIK_BILGILERI_TAMAMLAMA, validatorMethod = "process_KIMLIK_BILGILERI_TAMAMLAMA_validator")
	public SP process_KIMLIK_BILGILERI_TAMAMLAMA(SP spin) throws KSPException {
		String msgOid = spin.getAsString("MESSAGE_OID");
		String msgId = spin.getAsString("MESSAGE_ID");
		String purpose = spin.getAsString("PURPOSE");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String seqNo = spin.getAsString("ORDER_INDEX");
		String mbrId = spin.getAsString("MEMBER_ID");
		String accNo = spin.getAsString("ACCOUNT_NO");
		String registryNo = spin.getAsString("REGISTRY_NO");
		String tcKimlikNo = spin.getAsString("MERNIS");
		String taxPayerType = spin.getAsString("TAX_PAYER_TYPE");
		String taxNo = spin.getAsString("TAX_NO");
		String taxDept = spin.getAsString("TAX_DEPT");
		String lei = spin.getAsString("LEI");
		String sectorCode = "";
		String subSectorCode = "";

		Session session = null;
		try {

			SP spNotif = new SP();

			if (registryNo.equals("")) {
				String errDesc = "MKK Sicil No alanı zorunludur.";
				throw new KSPException(ErrorConstants.TM304_errorCode, errDesc);
			}

			if (!IbanUtil.isValidLei(lei))
				throw new KSPException(ErrorConstants.IB02_errorCode, "");



			if (!(sendMember.startsWith(KSPConstants.MKK_CODE) || sendMember.startsWith(KSPConstants.TAKASBANK_CODE))) {
				SP in = new SP();
				in.put("REG_NO", registryNo);
				in.put("MBR_ID", KSPConstants.TAKASBANK_CODE);
				in.setServiceName(MksServiceEnum.ACCOUNT_WEB_GET_ACCS_BY_REGNO_AND_MBRID);
				SP out = ServiceExecuter.execute(in);

				for (int i = 0; i < out.getSize("TABLE"); i++) {
					if (out.getAsString("TABLE", i, "ACC_CLASS").equals(YTRM_ORTK_SKLM_HSB)
							|| out.getAsString("TABLE", i, "ACC_CLASS").equals(YTRMC_FONU_SKLM_HSB)) {
						if (out.getAsString("TABLE", i, "ACC_CLASS").equals(YTRM_ORTK_SKLM_HSB)) {
							if (!out.getAsString("TABLE", i, "OP_STAT").equals(HESAP_ISLEM_DURUM_KAPALI))
								throw new KSPException(TM812_errorCode,
										"Sözkonusu sicilin TVS üyesinde 3 veya 10 sınıflı hesabı olduğundan ilgili güncellemeler TVS tarafından sağlanabilmektedir.");
						}
						else
							throw new KSPException(TM812_errorCode,
									"Sözkonusu sicilin TVS üyesinde 3 veya 10 sınıflı hesabı olduğundan ilgili güncellemeler TVS tarafından sağlanabilmektedir.");
					}
				}
			}

			SP valBag = new SP();
			valBag.put("MEMBER_ID", mbrId);
			valBag.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			valBag.put("MSG_TYPE", KSPConstants.HESAP);
			valBag.put("MSG_FUNCTION", AccountConstants.PURPOSE_KIMLIK_BILGILERI_TAMAMLAMA_CSV);
			valBag.put("SEND_OR_RECEIVE", SENDER);
			valBag.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			ServiceExecuter.execute(valBag);

			valBag = new SP();
			valBag.put("ACC_NO", accNo);
			valBag.put("MEMBER_ID", mbrId);
			valBag.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			valBag.put("MSG_TYPE", KSPConstants.HESAP);
			valBag.put("MSG_FUNCTION", AccountConstants.PURPOSE_KIMLIK_BILGILERI_TAMAMLAMA_CSV);
			valBag.put("SEND_OR_RECEIVE", SENDER);
			SP spout = AccountUtil.validateAccount(valBag);

			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select aim from AccsInMbr aim "
					+ "where aim.memberByMbrIdOid.mbrId = :member "
					+ "and aim.mbrAccNo = :account ");
			query.setParameter("account", accNo);
			query.setParameter("member", mbrId);
			List list = query.list();
			if (list.size() == 0) {
				throw new KSPException(TM114_errorCode, "Hesap mesajdaki üyede açık olmalıdır.");
			}

			Account account = session.get(Account.class, spout.getAsString("ACC_OID"));
			query = session.createQuery(
					"from AccountIdentity ai " +
							"where ai.account.objid = :account " +
							"and ai.investor.registryNo = :registryNo");
			query.setParameter("account", account.getObjid());
			query.setParameter("registryNo", Integer.parseInt(registryNo));
			list = query.list();
			AccountIdentity identity = null;
			if (list.size() == 0) {
				throw new KSPException(Y138_errorCode, "Sicil numaraları hesapla eşleşmiş olmalıdır.");
			}
			else {
				identity = (AccountIdentity) list.get(0);
			}
			Investor investor = identity.getInvestor();

			if (null != investor
					&& (investor.getInvStat().equalsIgnoreCase(PASIF) || account.getAccBannedStat().equalsIgnoreCase(GECICI_ISLEM_YAPAMAZ)))
				throw new KSPException(TM094_errorCode, "Sicil 'Pasif' veya Hesap MKK'da işlem yapamaz olmamalıdır");

			Sector oldSector = null;
			SubSector oldSubSector = null;

		
			if (!tcKimlikNo.equals("") && (identity.getInvestor().getMernis() != null
					&& (identity.getInvestor().getMernis() != null || identity.getInvestor().getMernis().compareTo(new BigDecimal(0)) == 0)))
				throw new KSPException(TM380_errorCode, "Bilgi Investors listesinde boş olmalıdır.");
			if (!taxNo.equals("") && !(identity.getInvestor().getTaxNo() == null || identity.getInvestor().getTaxNo().equals("")))
				throw new KSPException(TM380_errorCode, "Bilgi Investors listesinde boş olmalıdır.");
			if (!taxDept.equals("") && (identity.getInvestor().getTaxDept() != null && !identity.getInvestor().getTaxDept().equals("")))
				throw new KSPException(TM380_errorCode, "Bilgi Investors listesinde boş olmalıdır.");

			
			
			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			SP spOut = ServiceExecuter.execute(spService);
			String mbrUserOid = spOut.getAsString("USER_OID");

			InvLogOperation logOp = AccountUtil.getInvLogOperation(AccountConstants.INV_LOG_OP_TH48);

			if (UYRUK_YERLI.equals(identity.getInvestor().getForeignFlg()) &&
					KIMLIK_GERCEK.equals(identity.getInvestor().getGercekTuzel()) &&
					!"".equals(taxNo)) {
				throw new KSPException(TM545_errorCode, "'Vergi No' bilgisi zorunludur.");
			}
			else if (!taxNo.equals("") && (!(InvestorUtil.checkTaxNo(taxNo) || taxNo.length() == 0))) {
				throw new KSPException(TM297_errorCode, "'Vergi No' alanın uzunluğu 10 olmalıdır.");
			}

			
			if (StringUtils.isEmpty(investor.getLei())) {

				Query<?> queryLei = session.createQuery("select inv from Investor inv where inv.lei =:lei ");
				queryLei.setParameter("lei", lei);
				List lstLei = queryLei.list();
				if (lstLei.size() > 0) {
					throw new KSPException(TH23_errorCode);
				}

				identity.getInvestor().setLei(lei);
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SWIFT);
				AccountUtil.createInvLog(msgOid, mbrUserOid, mbrUserOid, identity.getInvestor(), identity.getAccount(), updatedFieldRegNo, "", lei, logOp,
				        false);
			}
			else
				throw new KSPException(TM380_errorCode, "Bilgi Investors listesinde boş olmalıdır.");


			if (identity.getInvestor().getGercekTuzel().equals(KIMLIK_TUZEL) || identity.getInvestor().getGercekTuzel().equals(KIMLIK_YATORTK)) {

				if (UYRUK_YABANCI.equals(identity.getInvestor().getForeignFlg()) && identity.getInvestor().getGercekTuzel().equals(KIMLIK_TUZEL)) {
					sectorCode = spin.getAsString("SECTOR_CODE");
					subSectorCode = spin.getAsString("SUB_SECTOR_CODE");
				}
				else if (!taxNo.equals("")) {
					TaxIdentityInfo maliye = MaliyeUtil.maliyeQueryDP(taxNo);
					if (StringUtils.isNotBlank(maliye.getErrDesc())) {
						throw new KSPException(Y065_errorCode, "MALIYE tablosunda böyle bir kayıt yoktur.");
					}
					if (maliye.getJobList() != null && maliye.getJobList().size() > 0) {
						sectorCode = maliye.getJobList().get(0).getSektorCode();
						subSectorCode = maliye.getJobList().get(0).getAltSektorCode();
					}
				}

				try {

										if ((StringUtils.isNotBlank(sectorCode) && StringUtils.isBlank(subSectorCode)) || (StringUtils.isBlank(sectorCode) && StringUtils.isNotBlank(subSectorCode)))
						throw new KSPException(TH011_errorCode, "Sekör ve Alt Sektör kodu birlikte gönderilmelidir.");

					if (StringUtils.isNotBlank(sectorCode)) {
						if (identity.getInvestor().getSector() != null)
							oldSector = identity.getInvestor().getSector();

						Sector sector = AccountUtil.getSector(sectorCode);
						if (sector == null)
							throw new KSPException(TM211_errorCode, "Sektör kodu tanımlı olmalıdır.");

						String oldSectorDesc = oldSector != null ? oldSector.getSectorDesc() : null;
						InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SECTOR);
						AccountUtil.createInvLog(msgOid, mbrUserOid, mbrUserOid, identity.getInvestor(), identity.getAccount(), updatedFieldRegNo, oldSectorDesc, sector.getSectorDesc(), logOp,
								false);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_SECTOR, oldSectorDesc, sector.getSectorDesc());

						identity.getInvestor().setSector(sector);

						if (identity.getInvestor().getSubSector() != null)
							oldSubSector = identity.getInvestor().getSubSector();

						SubSector subSector = AccountUtil.getSubSector(sectorCode, subSectorCode);
						if (subSector == null)
							throw new KSPException(TM215_errorCode, "Alt sektör kodu tanımlı olmalıdır");

						String oldSubSectorDesc = oldSubSector != null ? oldSubSector.getSubSectorDesc() : null;
						updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_SUB_SECTOR);
						AccountUtil.createInvLog(msgOid, mbrUserOid, mbrUserOid, identity.getInvestor(), identity.getAccount(), updatedFieldRegNo, oldSubSectorDesc, subSector.getSubSectorDesc(),
								logOp, false);
						spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_SUB_SECTOR, oldSubSectorDesc, subSector.getSubSectorDesc());
						identity.getInvestor().setSubSector(subSector);
					}
				}
				catch (KSPException e) {
					SP notifSP = new SP();
					notifSP.put("ERROR_CODE", e.getCode());
					notifSP.put("TYPE", KSPConstants.HESAP);
					notifSP.put("TAX_NO", taxNo);
					notifSP.put("SECTOR_CODE", sectorCode);
					notifSP.put("SUB_SECTOR_CODE", subSectorCode);
					notifSP.put("PURPOSE", AccountConstants.PURPOSE_TH_SECTOR_SUBSECTOR_ERROR);
					notifSP.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
					ServiceExecuter.executeInNewTx(notifSP);

					throw e;
				}
			}

			if (!UYRUK_YABANCI.equals(identity.getInvestor().getForeignFlg()) && !identity.getInvestor().getGercekTuzel().equals(KIMLIK_TUZEL)) {

				if (StringUtils.isNotBlank(spin.getAsString("SECTOR_CODE")) || StringUtils.isNotBlank(spin.getAsString("SUB_SECTOR_CODE")))
					throw new KSPException(TH005_errorCode, "Yerli Tüzel Yatırımcı için sektör ve alt sektör bilgisi manuel güncellenemez.");

				if ((StringUtils.isNotBlank(sectorCode) && StringUtils.isBlank(subSectorCode)) || (StringUtils.isBlank(sectorCode) && StringUtils.isNotBlank(subSectorCode)))
					throw new KSPException(TH011_errorCode, "Sekör ve Alt Sektör kodu birlikte gönderilmelidir.");
			}


			if (!taxDept.equals(""))
				if (identity.getInvestor().getGercekTuzel().equals(KIMLIK_GERCEK))
					throw new KSPException(TM21_errorCode, "Vergi dairesi girildi ise kimlik tipi gerçek olmamalıdır.");

			if (!taxPayerType.equals("") && !(taxPayerType.equals(DAR_MUKELLEF) || taxPayerType.equals(TAM_MUKELLEF)))
				throw new KSPException(F056_errorCode, "Mükellef türü girildiyse, dar veya tam olmalıdır.");

			if (!taxPayerType.equals("") && !taxPayerType.equals(identity.getInvestor().getTaxpayerType())) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_PAYER_TYPE);
				AccountUtil.createInvLog(msgOid, mbrUserOid, mbrUserOid, identity.getInvestor(), identity.getAccount(), updatedFieldRegNo,
						identity.getInvestor().getTaxpayerType(), taxPayerType, logOp, false);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_PAYER_TYPE, identity.getInvestor().getTaxpayerType(),
						taxPayerType);
				identity.getInvestor().setTaxpayerType(taxPayerType);

			}

			if (!tcKimlikNo.equals("")) {
				Date date20051018 = MKKDateTimeUtil.parseMKKDateFormattedString(AccountConstants.TARIH_20051018);
				if (!date20051018.before(new MKKDateTime().getDateTime())) {
					throw new KSPException(TM381_errorCode, "Güncel Tarih 18/10/2005 tarihden büyük olmalıdır.");
				}
				if (!identity.getInvestor().getForeignFlg().equals(UYRUK_YERLI) || !identity.getInvestor().getGercekTuzel().equals(KIMLIK_GERCEK))
					throw new KSPException(Y195_errorCode, "Uyruğu ve kimlik tipi yerli gerçek olmalıdır");

				if (AccountUtil.getInvestorByMernis(new BigDecimal(tcKimlikNo)) != null) {
					throw new KSPException(TM202_errorCode, "Sistemde aynı TC Kimlik Noya sahip aktif bir kullanıcı olmamalıdır.");
				}

				try {
					Person mernisPerson = MernisUtil.getMernisPerson(new BigDecimal(tcKimlikNo),
									identity.getInvestor().getBirthDate(), sendMember, msgOid);
					if (mernisPerson != null && mernisPerson.getErrCode() == Person.ERR_SUCCESS) {
						if (!(mernisPerson.getFirstName().equals(identity.getInvestor().getFirstName())
								&& mernisPerson.getLastName().equals(identity.getInvestor().getLastName())))
							throw new KSPException(Y196_errorCode,
									"Online Mernis sisteminden alınacak adı soyadı bilgisi INVESTORS listesindeki Adı soyadı ile aynı olmalıdır.");
					}
					else {
						throw new KSPException(Y196_errorCode, "Mernis sorgulama hatası.");
					}
				}
				catch (Exception e) {
					throw new KSPException(Y196_errorCode, "Mernis sorgulama hatası.");
				}
			}

			if (taxPayerType.equals(DAR_MUKELLEF)) {
				if (identity.getInvestor().getForeignFlg().equals(UYRUK_YABANCI)
						||
						(identity.getInvestor().getForeignFlg().equals(UYRUK_YERLI)
								&&
								identity.getInvestor().getGercekTuzel().equals(KIMLIK_GERCEK)
								|| identity.getInvestor().getGercekTuzel().equals(KIMLIK_DIGER))) {
				}
				else
					throw new KSPException(Y201_errorCode,
							"Mükellef türü dar olarak bildirildiyse, uyruğu yabancı olmalı, uyruğu yerli ise kimlik tipi gerçek veya diğer olmalıdır");
			}

			if (!taxNo.equals("")) {
				SP taxNoSP = new SP();
				taxNoSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_TAX_NO);
				taxNoSP.put("TAX_NO", taxNo);
				taxNoSP.put("INV_STAT", KSPConstants.HEPSI);
				taxNoSP = ServiceExecuter.execute(taxNoSP);

				if (!taxNoSP.isEmpty()) {
					throw new KSPException(Y197_errorCode,
							"Vergi no girildiyse, vergi kimlik no MKK sisteminde başka bir yatırımcı için bildirilmemiş olmalıdır.");
				}
			}

			if (!(UYRUK_YERLI.equals(identity.getInvestor().getForeignFlg()) &&
					KIMLIK_GERCEK.equals(identity.getInvestor().getGercekTuzel()))) {
				if (taxPayerType.equals(TAM_MUKELLEF)
						&& (taxNo.equals("") && (identity.getInvestor().getTaxNo() == null || identity.getInvestor().getTaxNo().equals(""))))
					throw new KSPException(Y203_errorCode, "Mükellef türü tam olarak bildirildiyse, vergi numarası da bildirilmelidir.");
			}

			if (!tcKimlikNo.equals("")) {
				identity.getInvestor().setMernis(new BigDecimal(tcKimlikNo));
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_MERNIS);
				AccountUtil.createInvLog(msgOid, mbrUserOid, mbrUserOid, identity.getInvestor(), identity.getAccount(), updatedFieldRegNo, null,
						tcKimlikNo, logOp, false);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_MERNIS, null, tcKimlikNo);
				if ((UYRUK_YERLI.equals(identity.getInvestor().getForeignFlg()) &&
						KIMLIK_GERCEK.equals(identity.getInvestor().getGercekTuzel()))) {
					updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
					AccountUtil.createInvLog(msgOid, mbrUserOid, mbrUserOid, identity.getInvestor(), identity.getAccount(), updatedFieldRegNo, null,
							tcKimlikNo, logOp, false);
					spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_NO, null, tcKimlikNo);
					identity.getInvestor().setTaxNo(tcKimlikNo);
				}
			}

			boolean vergiDairesiDegisti = false;
			boolean vergiNoDegisti = false;
			if (!taxNo.equals("")) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_NO);
				vergiNoDegisti = StringUtils.equals(investor.getTaxNo(), taxNo) ? false : true;
				AccountUtil.createInvLog(msgOid, mbrUserOid, mbrUserOid, identity.getInvestor(), identity.getAccount(), updatedFieldRegNo, null,
						taxNo, logOp, false);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_NO, null, taxNo);
				identity.getInvestor().setTaxNo(taxNo);
			}
			if (!taxDept.equals("")) {
				InvLogFieldMapping updatedFieldRegNo = new InvLogFieldMappingModel().findByKeyCode(InvestorUtil.FIELD_TAX_DEPT);
				vergiDairesiDegisti = StringUtils.equals(investor.getTaxDept(), taxDept) ? false : true;
				AccountUtil.createInvLog(msgOid, mbrUserOid, mbrUserOid, identity.getInvestor(), identity.getAccount(), updatedFieldRegNo, null,
						taxDept, logOp, false);
				spNotif = AccountUtil.putSpListUpdatedFields(spNotif, InvestorUtil.FIELD_TAX_DEPT, null, taxDept);
				identity.getInvestor().setTaxDept(taxDept);
			}


			session.update(identity.getInvestor());
			session.flush();

			if (vergiNoDegisti || vergiDairesiDegisti) {
				AccountUtil.changeTaxInformationOnSecGrossDivident(investor, spin);
			}

			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow, null);
			}

			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOid, purpose, sendRef, sendMember, spin, false);

			if (spNotif.getSize("UPDATE_LIST") > 0)
				AccountUtil.sendNotifInvestorUpdatedFields(spNotif, identity.getInvestor(), AccountConstants.PROCESS_TH48, msgId, msgOid, sendRef,
						sendMember, false);

		}
		catch (Exception e) {
			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, seqNo, csvRow, e);
			AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOid, purpose, sendRef, sendMember, spin, true);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_KIMLIK_BILGILERI_TAMAMLAMA_CSV, validatorMethod = "process_KIMLIK_BILGILERI_TAMAMLAMA_CSV_validator")
	public SP process_KIMLIK_BILGILERI_TAMAMLAMA_CSV(SP spin) throws KSPException {
		SP spout = new SP();

		String msgOID = spin.getAsString("MESSAGE_OID");
		String messageId = spin.getAsString("MESSAGE_ID");
		String sender = spin.getAsString("SENDER");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String type = spin.getAsString("TYPE");
		String receiver = spin.getAsString("RECEIVER");
		String senderType = spin.getAsString("SENDER_TYPE");
		String csvString = spin.getAsString("CSV");
		CsvReader csv = CsvReader.parse(csvString);
		int csvRowCount = CsvUtil.getCsvRowCount(csvString);

		AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));
		SP spService = new SP();
		spService.put("MESSAGE_OID", msgOID);
		spService.put("PURPOSE", purpose);
		spService.put("SENDER_REFERENCE", sendRef);
		spService.put("SENDER_MEMBER", sendMember);
		spService.put("MESSAGE_ID", messageId);
		spService.put("SENDER", sender);
		spService.put("RECEIVER", receiver);
		spService.put("TYPE", type);
		spService.put("SENDER_TYPE", senderType);

		try {
			while (csv.readRecord()) {
				String seqNo = csv.get(0);
				String mbrId = csv.get(1).toUpperCase();
				String accNo = csv.get(2).toUpperCase();
				String registryNo = csv.get(3);
				String tcKimlikNo = csv.get(4);
				String taxPayerType = csv.get(5).toUpperCase();
				String taxNo = csv.get(7);
				String taxDept = csv.get(8).toUpperCase();
				String sectorCode = csv.get(11);
				String subSectorCode = csv.get(12);
				String lei = csv.get(13);

				spService.put("FROM_CSV", "true");
				spService.put("ORDER_INDEX", seqNo);
				spService.put("MEMBER_ID", mbrId);
				spService.put("ACCOUNT_NO", accNo);
				spService.put("REGISTRY_NO", registryNo);
				spService.put("MERNIS", tcKimlikNo);
				spService.put("TAX_PAYER_TYPE", taxPayerType);
				spService.put("TAX_NO", taxNo);
				spService.put("TAX_DEPT", taxDept);
				spService.put("SECTOR_CODE", sectorCode);
				spService.put("SUB_SECTOR_CODE", subSectorCode);
				spService.put("LEI", lei);
				spService.put("CSV_ROW", csv.getRawRecord());

				spService.setServiceName(MksServiceEnum.ACCOUNT_KIMLIK_BILGILERI_TAMAMLAMA);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
			}
		}
		catch (IOException e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}

		csv = null;
		return spout;
	}
}