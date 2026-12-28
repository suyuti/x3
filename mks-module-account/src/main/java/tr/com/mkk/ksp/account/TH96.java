package tr.com.mkk.ksp.account;

import java.util.Iterator;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempAddress;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * TH94
 * 
 * @author okayan
 */
@Component(name = MksComponent.Account)
public class TH96 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_NEW_INV_ADDRESS_MKK_UPDATE
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_INV_ADDRESS_MKK_UPDATE)
	public SP save(SP spin) throws KSPException {
		Session session = null;
		SP sp = new SP();
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";
		try {
			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");
			seqNo = (spin.existsKey("ORDER_INDEX")) ? spin.getAsString("ORDER_INDEX") : "1";
			String regNo = spin.getAsString("REG_NO");
			String postalCode = spin.getAsString("POSTA_KODU");
			String cityCode = spin.getAsString("IL");
			String countyCode = spin.getAsString("ILCE");
			boolean anyChange = false;

			SP spService = new SP();
			spService.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			spService.put("USER_CODE", spin.getAsString("SENDER"));
			ServiceExecuter.execute(spService);

			session = HibernateUtil.getSession();

			Investor inv = AccountUtil.getInvestorByRegNo(regNo);
			if (null == inv) {
				throw new KSPException(Y017_errorCode, "Yatırımcı sicil numarası tanımlı olmalıdır");
			}

			City city = AccountUtil.getCityByCode(cityCode);

			if (null == city) {
				throw new KSPException(TM227_errorCode, "Yatırımcı sicil numarası tanımlı olmalıdır");
			}

			County county = AccountUtil.getCountyByCode(cityCode, countyCode);
			if (county == null) {
				throw new KSPException(TM232_errorCode, "Ilçe kodu COUNTIES listesinde tanımlı olmalıdır");
			}

			Query<TempAddress> query = session.createQuery("select iau from TempAddress as iau " +
					"where iau.investor.registryNo = :regNo " +
					"and iau.opStat = :opStat ");

			query.setParameter("regNo", Integer.parseInt(regNo));
			query.setParameter("opStat", "GR");
			List<TempAddress> list = query.list();
			if (list.size() > 0)
				throw new KSPException(TM525_errorCode,
						"Sicil Numarası için 'GR-Giriş' durum kodu ile MKK_ADRES_DÜZELTME Tablosunda kayıt olmamalıdır");

			Iterator itr = inv.getAddress().iterator();
			Address address = null;
			while (itr.hasNext()) {
				address = (Address) itr.next();
				if (ADRES_IRTIBAT.equals(address.getAddressClass())) {
					break;
				}
			}

			if (!TURKIYE.equals(address.getCountryCode())) {
				throw new KSPException(TM524_errorCode, "Yabancı adresler güncellenemez");
			}

			TempAddress tempAddress = new TempAddress();

			String oldCityIdOid = null != address.getCityIdOId() ? address.getCityIdOId() : "";
			if (!city.getObjid().equals(oldCityIdOid))
				anyChange = true;
			tempAddress.setCityIdOId(city.getObjid());

			String oldPostalCode = null != address.getPostalCode() ? address.getPostalCode() : "";
			if (!postalCode.equals(oldPostalCode))
				anyChange = true;
			tempAddress.setPostalCode(postalCode);

			String oldCountyCode = null != address.getTownship() ? address.getTownship() : "";
			if (!countyCode.equals(oldCountyCode))
				anyChange = true;
			tempAddress.setTownship(countyCode);

			if (!anyChange)
				throw new KSPException(TM521_errorCode,
						"Bildirilen posta kodu, ilçe kodu, il kodu bilgilerinden en az biri yatırımcının adres bilgilerindeki posta kodu, ilçe kodu, il kodu bilgilerinden farklı olmalıdır");

			tempAddress.setAddressType(address.getAddressType());
			tempAddress.setAddressClass(address.getAddressClass());
			tempAddress.setOpStat("GR");
			tempAddress.setInvestor(inv);
			tempAddress.setUpdatingAddress(address);
			if (address.getAddressType().equals(ADRES_TURU_ADNKS))
				tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_YES);
			else
				tempAddress.setAdnksCheck(KSPConstants.ADRESS_ADNKS_NO);

			tempAddress.setEntryDate(new MKKDateTime(true).getTime());
			session.save(tempAddress);
			session.flush();

			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin.getAsString("SENDER"), sendMember, KSPConstants.HESAP,
					AccountConstants.PURPOSE_CONFIRM_INV_ADDRESS_MKK_UPDATE);

			if (authBag.existsKey("AUTH_ID_OID")) {

				spService.putAll(spin);
				spService.put("PURPOSE", AccountConstants.PURPOSE_CONFIRM_INV_ADDRESS_MKK_UPDATE);
				spService.put("ORDER_INDEX", seqNo);
				spService.put("REG_NO", regNo);
				spService.put("PROCESS_TYPE", "ON");
				if (spin.existsKey("FROM_CSV"))
					spService.put("FROM_CSV", spin.getAsString("FROM_CSV"));
				spService.setServiceName(MksServiceEnum.ACCOUNT_PROCESS_INV_ADDRESS_MKK_UPDATE);
				ServiceExecuter.execute(spService);
			}

			if (spin.existsKey("FROM_CSV") && !authBag.existsKey("AUTH_ID_OID")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);
		}
		catch (Exception kse) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
				AccountUtil.makeNotification(new KSPException(kse).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			ExceptionHandler.throwException(kse);
		}
		finally {

		}
		return sp;
	}

	/**
	 * ACCOUNT_NEW_INV_ADDRESS_MKK_UPDATE_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_NEW_INV_ADDRESS_MKK_UPDATE_CSV)
	public SP processCSV(SP spin) throws KSPException {

		SP spout = new SP();
		String msgOID = spin.getAsString("MESSAGE_OID");
		String messageId = spin.getAsString("MESSAGE_ID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");
		String csvString = spin.getAsString("CSV");
		String sender = spin.getAsString("SENDER");
		String type = spin.getAsString("TYPE");
		String receiver = spin.getAsString("RECEIVER");
		String senderType = spin.getAsString("SENDER_TYPE");
		CsvReader csv = CsvReader.parse(csvString);
		int csvRowCount = CsvUtil.getCsvRowCount(csvString);
		if (!senderType.equals(MKK_KULLANICISI)) {
			throw new KSPException(YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
		}

		AccountUtil.call_ACCESS_CONTROL_UPDATE_MESSAGE_ORDER_COUNT(msgOID, String.valueOf(csvRowCount));

		SP spService = new SP();
		spService.put("MESSAGE_OID", msgOID);
		spService.put("MESSAGE_ID", messageId);
		spService.put("SENDER", sender);
		spService.put("RECEIVER", receiver);
		spService.put("PURPOSE", purpose);
		spService.put("TYPE", type);
		spService.put("SENDER_TYPE", senderType);
		spService.put("SENDER_REFERENCE", sendRef);
		spService.put("SENDER_MEMBER", sendMember);

		try {
			while (csv.readRecord()) {

				String seqNo = csv.get(0); // Order Index
				String regNo = csv.get(1); // Sicil No
				String postalCode = csv.get(2); // Posta Kodu
				String countyCode = csv.get(3); // İlçe Kodu
				String cityCode = csv.get(4); // İl Kodu

				spService.put("ORDER_INDEX", seqNo);
				spService.put("REG_NO", regNo);
				spService.put("POSTA_KODU", postalCode);
				spService.put("IL", cityCode);
				spService.put("ILCE", countyCode);
				spService.put("FROM_CSV", "true");
				spService.setServiceName(MksServiceEnum.ACCOUNT_NEW_INV_ADDRESS_MKK_UPDATE);
				spService.put("CSV_ROW", csv.getRawRecord());

				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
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


		return spout;
	}
}