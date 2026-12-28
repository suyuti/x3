package tr.com.mkk.ksp.account;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashSet;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.PrintMergeRegistry;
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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * TH110
 * 
 * @author osari
 */
@Component(name = MksComponent.Account)
public class TH110 implements KSPConstants, ErrorConstants {

	/**
	 * ACCOUNT_CREATE_PRINT_MERGE_REGISTRY
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CREATE_PRINT_MERGE_REGISTRY)
	public SP createPrintMergeRegistry(SP spin) throws KSPException {

		Session session = null;

		String msgOID = spin.getAsString("MESSAGE_OID");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String purpose = spin.getAsString("PURPOSE");

		String seqNo = spin.getAsString("ORDER_INDEX");
		BigDecimal oldRegNo = new BigDecimal(spin.getAsString("OLD_REG_NO"));
		BigDecimal newRegNo = new BigDecimal(spin.getAsString("NEW_REG_NO"));
		String address = spin.getAsString("ADDRESS");
		String district = spin.getAsString("DISTRICT");
		String postalCode = spin.getAsString("POSTAL_CODE");
		String county = spin.getAsString("COUNTY");
		String city = spin.getAsString("CITY");
		BigDecimal orderNo = spin.get("PRINT_ORDER_NO").toBigDecimal();

		try {
			session = HibernateUtil.getSession();

			SP userSP = AccountUtil.call_ACCESS_CONTROL_GET_DEFINED_USER_BY_USER_CODE(spin.getAsString("SENDER"));
			if (!userSP.getAsString("USER_TYPE").equals(KSPConstants.MKK_KULLANICISI))
				throw new KSPException(ErrorConstants.YT008_errorCode, "");
			String mbrUserCodeOid = userSP.getAsString("USER_OID");

			address += district + " " + postalCode + " " + county + " " + city;

			PrintMergeRegistry printMergeRegistry = new PrintMergeRegistry();
			printMergeRegistry.setOrderNo(orderNo);
			printMergeRegistry.setOldRegNo(oldRegNo);
			printMergeRegistry.setNewRegNo(newRegNo);
			printMergeRegistry.setMbrUserCodeOid(mbrUserCodeOid);
			printMergeRegistry.setReqDate(new MKKDateTime(true).toDateString());
			printMergeRegistry.setReqTime(new MKKDateTime(false).toTimeString(":"));
			printMergeRegistry.setPrintStat(AccountConstants.STAT_HAYIR);
			printMergeRegistry.setArrivalStat(AccountConstants.STAT_BILINMIYOR);
			printMergeRegistry.setAddress(address);

			session.save(printMergeRegistry);
			session.flush();

			String csvRow = spin.getAsString("CSV_ROW");
			MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);

		}
		catch (Exception e) {
			if (spin.existsKey("FROM_CSV")) {
				String csvRow = spin.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(e));
				AccountUtil.makeNotification(new KSPException(e).getCode(), seqNo, msgOID, purpose, sendRef, sendMember, spin, true);
			}
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * ACCOUNT_CREATE_PRINT_MERGE_REGISTRY_CSV
	 * 
	 * @param spBag girdi parametrelerini tutan HashMap nesnesi
	 * @return çıktı parametrelerini tutan HashMap nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CREATE_PRINT_MERGE_REGISTRY_CSV)
	public SP createPrintMergeRegistryCsv(SP spin) throws KSPException {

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
		CsvReader tempCsv = CsvReader.parse(csvString);
		int tempCsvLenght = CsvUtil.getCsvRowCount(csvString);
		String[][] csv = new String[tempCsvLenght][8];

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
		HashSet oldRegNoSet = new HashSet();

		int csvIndex = 0;
		try {

			while (tempCsv.readRecord()) {

				// 1,12345710,12345711
				String seqNo = tempCsv.get(0); // Order Index
				String oldRegNo = tempCsv.get(1); // oldRegNo
				String newRegNo = tempCsv.get(2); // newRegNo

				// CSV Logging
				String csvRow = tempCsv.getRawRecord();

				SP spInv = new SP();
				spInv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
				spInv.put("CRI_REG_NO", newRegNo);
				spInv = ServiceExecuter.execute(spInv);
				if (spInv.isEmpty()) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(ErrorConstants.Y017_errorCode, ""));
					return null;
				}

				SP addressSP = new SP();
				addressSP.put("INV_OID", spInv.getAsString("INV_OID"));
				addressSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ADDRESS_OF_INVESTOR);
				addressSP = ServiceExecuter.execute(addressSP);

				String address = "";
				String postalCode = "";
				String city = "";// İL
				String county = "";// İLÇE
				String district = ""; // SEMT

				// Adres bilgileri hazirlanir
				if (addressSP.existsAndNotBlank("ADDRESS1"))
					address = addressSP.getAsString("ADDRESS1");
				if (addressSP.existsAndNotBlank("ADDRESS2"))
					address += addressSP.getAsString("ADDRESS2");
				if (addressSP.existsAndNotBlank("ADDRESS3"))
					address += addressSP.getAsString("ADDRESS3");
				if (addressSP.existsAndNotBlank("DISTRICT"))
					district = addressSP.getAsString("DISTRICT");
				if (addressSP.existsAndNotBlank("POSTAL_CODE"))
					postalCode = addressSP.getAsString("POSTAL_CODE");
				if (addressSP.existsAndNotBlank("COUNTY_DESC"))
					county = addressSP.getAsString("COUNTY_DESC");
				if (addressSP.existsAndNotBlank("CITY_DESC"))
					city = addressSP.getAsString("CITY_DESC");
				else if (addressSP.existsAndNotBlank("CITY_NAME"))
					city = addressSP.getAsString("CITY_NAME");

				csv[csvIndex][0] = tempCsv.get(0);
				csv[csvIndex][1] = tempCsv.get(1);
				csv[csvIndex][2] = tempCsv.get(2);
				csv[csvIndex][3] = address;
				csv[csvIndex][4] = district;
				csv[csvIndex][5] = postalCode;
				csv[csvIndex][6] = county;
				csv[csvIndex++][7] = city;

				if (oldRegNoSet.contains(oldRegNo)) {
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, new KSPException(ErrorConstants.X002_errorCode, ""));
					return null;
				}
				else
					oldRegNoSet.add(oldRegNo);
			}
			Arrays.sort(csv, new Comparator() { // city-county
				public int compare(Object a, Object b) {
					String[] lineA = (String[]) a;
					String[] lineB = (String[]) b;
					int cityComp = lineA[7].compareTo(lineB[7]);
					if (cityComp == 0) {
						return lineA[6].compareTo(lineB[6]);
					}
					else {
						return cityComp;
					}
				}
			});

			BigDecimal maxOrderNo = null;
			BigDecimal increment = new BigDecimal(1);

			maxOrderNo = new BigDecimal(AccountUtil.generateOrderNo());

			for (int i = 0; i < csv.length; ++i) {
				// 1,12345710,12345711
				String seqNo = csv[i][0];
				String oldRegNo = csv[i][1];
				String newRegNo = csv[i][2];
				String address = csv[i][3];
				String district = csv[i][4];
				String postalCode = csv[i][5];
				String county = csv[i][6];
				String city = csv[i][7];

				// CSV Logging
				StringBuilder csvRow = new StringBuilder(csv[i][0]);
				try {
					for (int j = 1; j < 3; j++)
						csvRow.append("," + csv[i][j]);
					spService.put("CSV_ROW", csvRow.toString());
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}

				spService.put("ORDER_INDEX", seqNo);
				spService.put("OLD_REG_NO", oldRegNo);
				spService.put("NEW_REG_NO", newRegNo);
				spService.put("ADDRESS", address);
				spService.put("DISTRICT", district);
				spService.put("POSTAL_CODE", postalCode);
				spService.put("COUNTY", county);
				spService.put("CITY", city);
				spService.put("PRINT_ORDER_NO", maxOrderNo);
				maxOrderNo = maxOrderNo.add(increment);

				spService.setServiceName(MksServiceEnum.ACCOUNT_CREATE_PRINT_MERGE_REGISTRY);
				ServiceExecuter.executeInQueue(spService, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (tempCsv != null) {
				tempCsv.close();
			}
		}
		return null;
	}

}// end class