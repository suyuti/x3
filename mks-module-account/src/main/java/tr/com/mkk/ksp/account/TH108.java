package tr.com.mkk.ksp.account;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.Address;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.account.orm.InvBulkQueryLog;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;

/**
 * TH108 KİMLİK/BAKİYE TOPLU SORGU CSV
 * 
 * @author vdogan
 * @ex-author okayan
 */
@Component(name = MksComponent.Account)
public class TH108 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_INV_BALANCES_BULK_QUERY
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_BALANCES_BULK_QUERY)
	public SP invBalancesBulkQuery(SP spin) throws KSPException {
		Session session = null;
		String seqNo = "";
		String msgOID = "";
		String sendRef = "";
		String sendMember = "";
		String purpose = "";

		try {
			String taxNo = spin.get("TAX_NO").toString();
			BigDecimal mernis = "".equals(spin.get("MERNIS").toString()) ? null : spin.get("MERNIS").toBigDecimal();
			String unvan = spin.get("UNVAN").toString();
			String bildKurum = spin.getAsString("BILDIREN_KURUM");
			String dosyaNo = spin.getAsString("DOSYA_NO");
			String karar = spin.getAsString("KARAR");
			String alacakMikt = spin.getAsString("ALACAK_MIKTARI");
			msgOID = spin.getAsString("MESSAGE_OID");
			sendRef = spin.getAsString("SENDER_REFERENCE");
			sendMember = spin.getAsString("SENDER_MEMBER");
			purpose = spin.getAsString("PURPOSE");
			seqNo = (spin.existsKey("ORDER_INDEX")) ? spin.getAsString("ORDER_INDEX") : "1";

			session = HibernateUtil.getSession();

			if (null != mernis && !Tools.isValidIdentityNumber(String.valueOf(mernis)))
				throw new KSPException(ErrorConstants.TC01_errorCode, "TC01 Girilen Mernis Bilgisi Algoritmaya Uygun Değildir.");

			HashMap invMap = new HashMap();
			HashSet accSet = new HashSet();
			Investor investor = null;
			boolean isInvExist = false;

			if (null != mernis) {
				List list = AccountUtil.getInvestorListByMernis(mernis);
				for (int i = 0; i < list.size(); i++) {

					investor = (Investor) list.get(i);

					if (!invMap.containsKey(investor.getObjid())) {
						invMap.put(investor.getObjid(), investor);
						isInvExist = true;
					}

				}
			}

			if (StringUtils.isNotBlank(taxNo)) {
				Query<?> query = session.createQuery("select inv from Investor as inv " +
						"where inv.taxNo =:taxNo or inv.oldTaxNo =:taxNo ");
				query.setParameter("taxNo", taxNo);
				ListIterator iterInv = query.list().listIterator();

				while (iterInv.hasNext()) {
					investor = (Investor) iterInv.next();

					if (!invMap.containsKey(investor.getObjid())) {
						invMap.put(investor.getObjid(), investor);
						isInvExist = true;
					}
				}
			}

			Collection invColl = invMap.values();
			Iterator itInv = invColl.iterator();

			while (itInv.hasNext()) {

				investor = (Investor) itInv.next();

				InvBulkQueryLog invBulkQueryLog = new InvBulkQueryLog();
				invBulkQueryLog.setMsgIdOid(msgOID);
				invBulkQueryLog.setReceivedMernis(mernis);
				invBulkQueryLog.setReceivedTaxNo(taxNo);
				invBulkQueryLog.setReceivedTitle(unvan);
				invBulkQueryLog.setExecutiveOffice(bildKurum);
				invBulkQueryLog.setFileNo(dosyaNo);
				invBulkQueryLog.setReason(karar);
				invBulkQueryLog.setCreditAmount(new BigDecimal(alacakMikt));
				invBulkQueryLog.setInvestor(investor);
				invBulkQueryLog.setMernis(investor.getMernis());
				invBulkQueryLog.setTaxNo(investor.getTaxNo());
				invBulkQueryLog.setTitle(null != investor.getTitle() ? investor.getTitle() : investor.getFirstName() + " " + investor.getLastName());

				Iterator addressIt = investor.getAddress().iterator();
				while (addressIt.hasNext()) {
					Address address = (Address) addressIt.next();
					if (ADRES_IRTIBAT.equals(address.getAddressClass())) {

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
								County county = AccountUtil.getCountyByCode(city.getCityCode(), address.getTownship());
								if (null != county)
									addressStr += county.getCountyDesc() + "/" + city.getCityDesc() + " ";
							}
							else {
								addressStr += city.getCityDesc() + " ";
							}
						}

						if (null != address.getCountryCode()) {
							Country country = AccountUtil.getCountry(address.getCountryCode());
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

				session.save(invBulkQueryLog);

				Iterator accItr = investor.getAccountIdentities().iterator();
				String key;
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
			}

			if (!isInvExist) {
				InvBulkQueryLog invBulkQueryLog = new InvBulkQueryLog();
				invBulkQueryLog.setMsgIdOid(msgOID);
				invBulkQueryLog.setReceivedMernis(mernis);
				invBulkQueryLog.setReceivedTaxNo(taxNo);
				invBulkQueryLog.setReceivedTitle(unvan);
				invBulkQueryLog.setExecutiveOffice(bildKurum);
				invBulkQueryLog.setFileNo(dosyaNo);
				invBulkQueryLog.setReason(karar);
				if (alacakMikt != null && !alacakMikt.equals(""))
					invBulkQueryLog.setCreditAmount(new BigDecimal(alacakMikt));
				session.save(invBulkQueryLog);
			}

			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}
			AccountUtil.makeNotification(_0000_errorCode, seqNo, msgOID, purpose, sendRef, sendMember, spin, false);
			session.flush();
			return new SP();
		}
		catch (KSPException e) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
				AccountUtil.makeNotification(e.getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * ACCOUNT_INV_BALANCES_BULK_QUERY_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_INV_BALANCES_BULK_QUERY_CSV)
	public SP invBalancesBulkQueryCSV(SP spin) throws KSPException {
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
				String taxNo = csv.get(1); // vergi no
				String mernis = csv.get(2); // tc kimlik no
				String unvan = csv.get(3);
				String bildKurum = csv.get(4);
				String dosyaNo = csv.get(5);
				String karar = csv.get(6);
				String alacakMikt = csv.get(7);

				String csvRow = csv.getRawRecord();
				spService.put("CSV_ROW", csvRow);

				if ("".equals(taxNo) && "".equals(mernis)) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow,
							new KSPException(TM544_errorCode, "TC Kimlik No veya Vergi No alanlarından en az biri dolu olmalıdır."));
					continue;
				}

				if ((dosyaNo.indexOf(";") != -1) && (bildKurum.indexOf(";") != -1)) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(ErrorConstants.HC025_errorCode,
							"Açıklama, dosya no,bildiren kurum sahalarında noktalı virgül(;)  kullanılamaz."));
					continue;
				}

				spService.put("ORDER_INDEX", seqNo);
				spService.put("TAX_NO", taxNo);
				spService.put("MERNIS", mernis);
				spService.put("UNVAN", unvan);
				spService.put("BILDIREN_KURUM", bildKurum);
				spService.put("DOSYA_NO", dosyaNo);
				spService.put("KARAR", karar);
				spService.put("ALACAK_MIKTARI", alacakMikt);
				spService.put("FROM_CSV", "true");

				spService.setServiceName(MksServiceEnum.ACCOUNT_INV_BALANCES_BULK_QUERY);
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
		return new SP();
	}

}