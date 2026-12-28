package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AMOUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOVIZ_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HAMILINE_NAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_COUNT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PREPARATION_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVED_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RECEIVER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_RUCHAN_KUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STR_SERI_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TEMETTU_KUPON_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIP_GRUBU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VERSION;
import static tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants.SEQ_UNKNOWN_REF_NO;

import java.io.IOException;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Hashtable;
import java.util.List;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.csv.CsvUtil;
import tr.com.mkk.ksp.common.generator.SequenceGenerator;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.Order;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "CSV yolu ile Fizikselden Kaydiye Geçiş" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author merden
 */

@Component(name = MksComponent.UnknownShare)
public class BP12CSV {

	 private static final String ERROR_CODE_H073 = "Başlangıç seri no ile bitiş seri no'yu kontrol edip tekrar giriniz.";
	
	public static void validator(SP spin) throws KSPException {

		CsvReader csv = CsvReader.parse(spin.getAsString("CSV"));

		Set s = new HashSet();

		try {
			while (csv.readRecord()) {
				if (!s.add(csv.get(0).toString())) {
					throw new KSPException(ErrorConstants.M068_errorCode, "CSV Format Hatası");

				}
			}

			csv = CsvReader.parse(spin.getAsString("CSV"));
			csv.readRecord();

			int orderCount = CsvUtil.getCsvRowCount(spin.getAsString("CSV"));
			String[][] controlArray = new String[orderCount][2];
			String key = "";

			controlArray[0][0] = (csv.get(3) + "|" + csv.get(4) + "|" + csv.get(9)
					+ "|" + csv.get(10) + "|" + csv.get(11) + "|" + csv.get(12) + "|"
					+ csv.get(13) + "|" + csv.get(14) + "|" + csv.get(15));
			controlArray[0][1] = csv.get(6) + "|" + csv.get(7);

			int i = 0;
			while (csv.readRecord()) {
				key = csv.get(3) + "|" + csv.get(4) + "|" + csv.get(9) + "|"
						+ csv.get(10) + "|" + csv.get(11) + "|" + csv.get(12) + "|"
						+ csv.get(13) + "|" + csv.get(14) + "|" + csv.get(15);
				i++;
				for (int j = 0; j < i; j++) {
					if (controlArray[j][0].equals(key)) {
						String intInString = controlArray[j][1];
						int oldNum1 = Integer.parseInt(intInString.substring(0,
								intInString.indexOf("|")));
						int oldNum2 = Integer
								.parseInt(intInString.substring(intInString
										.indexOf("|") + 1, intInString.length()));

						int newNum1 = Integer.parseInt(csv.get(6));
						int newNum2 = Integer.parseInt(csv.get(7));

						if (!((newNum2 < oldNum1) || (newNum1 > oldNum2))) {
							throw new KSPException(ErrorConstants.H073_errorCode, "CSV Format Hatası");
						}
					}
				}
				controlArray[i][0] = key;
				controlArray[i][1] = csv.get(6) + "|" + csv.get(7);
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
	}

	/**
	 * CSV yolu ile gelen metot tarafından karşılanıp servis nesnesi ile veritabanına kaydedilecek olan fizikselden kaydiye geçiş bilgilerinin doğruluğunu kontrol ederek veritabanına kaydetme işlemini
	 * gerçekleştiren metoda gönderen metot.
	 * 
	 * @param orderSP CSV yolu ile gelen Fizikselden Kaydiye Geçiş bilgilerini karşılayan metottan gelen ve Fizikselden kaydiye Geçiş bilgileri - giriş için gerekli bilgileri içeren
	 *            {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @return outSP Metoda gelen bilgilerden hatalı olanların bilgilerini içeren {@link tr.com.mkk.ksp.common.base.SP SP} tipindeki paket.
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BP_NEW_REGISTRATION_CSV)
	public SP processMessage_NEW_REGISTRATION_CSV(SP orderSP)
			throws KSPException {

		SP outSP = new SP();
		CsvReader csv = null;
		String csvRow = "";
		try {
			csv = CsvReader.parse(orderSP.getAsString("CSV"));
			int orderRef = -1;
			String reelRef = "";
			ArrayList orders = new ArrayList();
			Hashtable orderTable = new Hashtable();

			while (csv.readRecord()) {
				Order order = new Order(csv.get(0), csv.get(1),
						csv.get(2), csv.get(3),
						csv.get(4), csv.get(5),
						csv.get(6), csv.get(7),
						csv.get(8), csv.get(9),
						csv.get(10), csv.get(11),
						csv.get(12), csv.get(13),
						csv.get(14), csv.get(15));

				boolean isExist = false;
				for (int i = 0; i < orders.size(); i++) {
					if (order.equals(orders.get(i))) {
						reelRef = ((Order) orders.get(i)).getReferans();
						isExist = true;
						break;
					}
				}
				if (!isExist)
					orderRef++;

				if (isExist) {
					order.setReferans(reelRef);
					ArrayList array = (ArrayList) orderTable.get(reelRef);
					array.add(order);

				}
				else {
					order.setReferans(String.valueOf(orderRef));
					orders.add(order);

					ArrayList array = new ArrayList();
					array.add(order);
					orderTable.put(String.valueOf(orderRef), array);

				}
			}
			int maxCertCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("BP12_CSV_TEVDIAT_SERTIFIKA_COUNT",
					String.valueOf(KSPConstants.DEFAULT_BP12_CSV_TEVDIAT_SERTIFIKA_COUNT)).getKeyValue());

			BigDecimal refNbr = null;
			int groupIndex = 0;
			HashMap controlMap = null;

			for (int a = 0; a < orderTable.size(); a++) {
				ArrayList tempArray = (ArrayList) orderTable.get(String.valueOf(a));
				int tableSize = tempArray.size();
				if (tableSize > 0)
					groupIndex++;
				Order order = null;
				try {
					controlMap = new HashMap();
					List aList = new ArrayList();
					for (int j = 0; j < tableSize; j++) {
						order = (Order) tempArray.get(j);
						String strSeriNo = order.getStrSeriNo();
						String endSeriNo = order.getEndSeriNo();
						csvRow = order.getEkTanim() + "|"
								+ order.getISIN() + "|"
								+ order.getKurum() + "|"
								+ order.getTemettu() + "|"
								+ order.getKupur() + "|"
								+ order.getHn() + "|"
								+ order.getRuchan() + "|"
								+ order.getTertip() + "|"
								+ order.getTertipGrubu();

						if (controlMap.containsKey(csvRow)) {
							if (!StringUtils.equals(controlMap.get(csvRow).toString(), strSeriNo + ";" + endSeriNo)) {
								if (!aList.contains(controlMap.get(csvRow).toString()))
									aList.add(controlMap.get(csvRow).toString());
								aList.add(strSeriNo + ";" + endSeriNo);
							}
							else {
								try {
									orderTable.put(String.valueOf(a), "EMPTY");
									throw new KSPException(ErrorConstants.H073_errorCode, ERROR_CODE_H073);
								}
								catch (KSPException e) {
									MkkLogger.log(MkkLevel.WARN, null, e);
									for (int orderIndex = 0; orderIndex < tableSize; orderIndex++) {
										String msgOid = orderSP.getAsString(PARAM_KEY_MESSAGE_OID);
										order = (Order) tempArray.get(orderIndex);
										String orderNo = String.valueOf(groupIndex);
										try {
											csvRow = order.getIndex() + "," + order.getKurum()
													+ "," + order.getMIC() + ","
													+ order.getISIN() + ","
													+ order.getEkTanim() + ","
													+ order.getHesapNo() + ","
													+ order.getStrSeriNo() + ","
													+ order.getEndSeriNo() + ","
													+ order.getAmount() + ","
													+ order.getTertip() + ","
													+ order.getTertipGrubu() + ","
													+ order.getKupur() + "," + order.getHn()
													+ "," + order.getTemettu() + ","
													+ order.getRuchan() + ","
													+ order.getDovizKupur();
										}
										catch (Exception e1) {
											MkkLogger.log(MkkLevel.WARN, null, e1);
										}
										MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo, csvRow, e);
										UnknownShareUtil.callNotificationInNewTx(orderSP, orderNo, e.getCode(), e.getMessage());
									}
									aList.clear();
									tableSize = 0;
								}
							}
						}
						else {
							// Start H073 control
							String str1[], str2[];
							for (int s = 0; s < aList.size(); s++) {
								str1 = aList.get(s).toString().split(";");
								for (int t = s + 1; t < aList.size(); t++) {
									str2 = aList.get(t).toString().split(";");

									BigDecimal b1min = new BigDecimal(str1[0]);
									BigDecimal b1max = new BigDecimal(str1[1]);
									BigDecimal b2min = new BigDecimal(str2[0]);
									BigDecimal b2max = new BigDecimal(str2[1]);

									if ((b2min.compareTo(b1min) > -1 && b1max.compareTo(b2min) > -1) ||
											(b2max.compareTo(b1min) > -1 && b1max.compareTo(b2max) > -1) ||
											(b1min.compareTo(b2min) > -1 && b2max.compareTo(b1min) > -1) ||
											(b1max.compareTo(b2min) > -1 && b2max.compareTo(b1max) > -1)) {
										// orderTable.remove(String.valueOf(a));
										orderTable.put(String.valueOf(a), "EMPTY");
										throw new KSPException(ErrorConstants.H073_errorCode,
												ERROR_CODE_H073);
									}
								}
							}
							// End of control
							aList.clear();
							controlMap.put(csvRow, strSeriNo + ";" + endSeriNo);
						}
					}

					// Start H073 control
					String str1[], str2[];
					for (int s = 0; s < aList.size(); s++) {
						str1 = aList.get(s).toString().split(";");
						for (int t = s + 1; t < aList.size(); t++) {
							str2 = aList.get(t).toString().split(";");

							BigDecimal b1min = new BigDecimal(str1[0]);
							BigDecimal b1max = new BigDecimal(str1[1]);
							BigDecimal b2min = new BigDecimal(str2[0]);
							BigDecimal b2max = new BigDecimal(str2[1]);

							if ((b2min.compareTo(b1min) > -1 && b1max.compareTo(b2min) > -1) ||
									(b2max.compareTo(b1min) > -1 && b1max.compareTo(b2max) > -1) ||
									(b1min.compareTo(b2min) > -1 && b2max.compareTo(b1min) > -1) ||
									(b1max.compareTo(b2min) > -1 && b2max.compareTo(b1max) > -1)) {
								// orderTable.remove(String.valueOf(a));
								orderTable.put(String.valueOf(a), "EMPTY");
								throw new KSPException(ErrorConstants.H073_errorCode,
										ERROR_CODE_H073);
							}
						}
					}
					// End of control
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, null, e);
					for (int orderIndex = 0; orderIndex < tableSize; orderIndex++) {
						String msgOid = orderSP.getAsString(PARAM_KEY_MESSAGE_OID);
						order = (Order) tempArray.get(orderIndex);
						String orderNo = String.valueOf(groupIndex);
						try {
							csvRow = order.getIndex() + "," + order.getKurum()
									+ "," + order.getMIC() + ","
									+ order.getISIN() + ","
									+ order.getEkTanim() + ","
									+ order.getHesapNo() + ","
									+ order.getStrSeriNo() + ","
									+ order.getEndSeriNo() + ","
									+ order.getAmount() + ","
									+ order.getTertip() + ","
									+ order.getTertipGrubu() + ","
									+ order.getKupur() + "," + order.getHn()
									+ "," + order.getTemettu() + ","
									+ order.getRuchan() + ","
									+ order.getDovizKupur();
						}
						catch (Exception e1) {
							MkkLogger.log(MkkLevel.WARN, null, e1);
						}
						MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo, csvRow, e);
						UnknownShareUtil.callNotificationInNewTx(orderSP, orderNo, e.getCode(), e.getMessage());
					}
				}
			}
			groupIndex = 0;
			for (int a = 0; a < orderTable.size(); a++) {
				if (orderTable.get(String.valueOf(a)).equals("EMPTY")) {
					groupIndex++;
					continue;
				}
				ArrayList tempArray = (ArrayList) orderTable.get(String
						.valueOf(a));
				int tableSize = tempArray.size();
				if (tableSize > 0)
					groupIndex++;
				Order order = null;
				try {
					refNbr = SequenceGenerator.getNextValue(SEQ_UNKNOWN_REF_NO);
					controlMap = new HashMap();
					for (int j = 0; j < tableSize; j++) {

						order = (Order) tempArray.get(j);

						String kupurDoviz = order.getDovizKupur();
						BigDecimal totalAmountReel = new BigDecimal(0);
						BigDecimal divideAmount = null;
						int totalCertCount = 0;
						BigDecimal bigdecimalBir = new BigDecimal(1);

						if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL)) {
							divideAmount = new BigDecimal(1000000);

						}
						else {
							divideAmount = new BigDecimal(1);
						}

						// Toplamin virgulden sonrasinin uc hane olmasini saglar
						BigDecimal strSeriNo = new BigDecimal(order.getStrSeriNo());
						BigDecimal endSeriNo = new BigDecimal(order.getEndSeriNo());
						BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(bigdecimalBir);
						BigDecimal kupur = new BigDecimal(order.getKupur());

						// YTL revision
						BigDecimal temp = intStrEndSeriNo.multiply(kupur);

						try {
							temp.divide(divideAmount, 4, BigDecimal.ROUND_UNNECESSARY);
						}
						catch (Exception e5) {
							throw new KSPException(ErrorConstants.TM427_errorCode, "Adet sıfırdan sonra 4 hane olmalıdır.");
						}

						totalAmountReel = totalAmountReel.add(temp);

						// Virgulden sonrasinin uc hane olmasini saglar
						try {
							totalAmountReel = totalAmountReel.divide(divideAmount, 3, BigDecimal.ROUND_UNNECESSARY);
						}
						catch (Exception e4) {
							throw new KSPException(ErrorConstants.TM425_errorCode, "Toplam adet sıfırdan sonra 3 hane olmalıdır.");
						}

						/*
						 * Tevdiat Sertifika adedi kontrolünde kullanılacaktır.
						 */

						strSeriNo = new BigDecimal(order.getStrSeriNo());
						endSeriNo = new BigDecimal(order.getEndSeriNo());
						intStrEndSeriNo = (endSeriNo.subtract(strSeriNo))
								.add(bigdecimalBir);

						// Tevdiat Sertifika
						totalCertCount += intStrEndSeriNo.intValue();

						/* Tevdiat Sertifika Toplam Adet Kontrolü */

						if (totalCertCount > maxCertCount)
							throw new KSPException(
									ErrorConstants.X009_errorCode,
									"Tevdiat sertifika adedi toplami limiti asmaktadir, tevdiat kayitlarini tekrar gönderiniz.");

						/* Tevdiat Sertifika Toplam Adet Kontrolü END */

						SP ord = new SP();
						ord.setServiceName(MksServiceEnum.BP12_NEW);
						ord.put(PARAM_KEY_MSG_FUNCTION_OID, orderSP.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
						ord.put(PARAM_KEY_RECEIVER, orderSP.getAsString(PARAM_KEY_RECEIVER));
						ord.put(PARAM_KEY_SENDER, orderSP.getAsString(PARAM_KEY_SENDER));
						ord.put(PARAM_KEY_RECEIVED_DATE, orderSP.getAsString(PARAM_KEY_RECEIVED_DATE));
						ord.put(PARAM_KEY_PREPARATION_DATE, orderSP.getAsString(PARAM_KEY_PREPARATION_DATE));
						ord.put(PARAM_KEY_VERSION, orderSP.getAsString(PARAM_KEY_VERSION));
						ord.put(PARAM_KEY_MESSAGE_ID, orderSP.getAsString(PARAM_KEY_MESSAGE_ID));
						ord.put(PARAM_KEY_MESSAGE_OID, orderSP.getAsString(PARAM_KEY_MESSAGE_OID));
						ord.put(PARAM_KEY_SENDER_MEMBER, orderSP.getAsString(PARAM_KEY_SENDER_MEMBER));
						ord.put(PARAM_KEY_TYPE, orderSP.getAsString(PARAM_KEY_TYPE));
						ord.put(PARAM_KEY_SENDER_TYPE, orderSP.getAsString(PARAM_KEY_SENDER_TYPE));
						ord.put(PARAM_KEY_SENDER_MEMBER, orderSP.getAsString(PARAM_KEY_SENDER_MEMBER));
						ord.put(PARAM_KEY_PURPOSE, orderSP.getAsString(PARAM_KEY_PURPOSE));
						ord.put(PARAM_KEY_SENDER_REFERENCE, orderSP.getAsString(PARAM_KEY_SENDER_REFERENCE));
						ord.put(PARAM_KEY_ORDER_INDEX, groupIndex);
						ord.put(PARAM_KEY_ORDER_NO, order.getIndex());
						ord.put(PARAM_KEY_MBR_ID, order.getKurum());
						ord.put(PARAM_KEY_MIC, order.getMIC());
						ord.put(PARAM_KEY_ISIN, order.getISIN());
						ord.put(PARAM_KEY_ADD_DEF, order.getEkTanim());
						ord.put(PARAM_KEY_INV_ACC_NO, order.getHesapNo());
						ord.put(PARAM_KEY_STR_SERI_NO, order.getStrSeriNo());
						ord.put(PARAM_KEY_END_SERI_NO, order.getEndSeriNo());
						ord.put(PARAM_KEY_AMOUNT, order.getAmount());
						ord.put(PARAM_KEY_TERTIP, order.getTertip());
						ord.put(PARAM_KEY_TERTIP_GRUBU, order.getTertipGrubu());
						ord.put(PARAM_KEY_KUPUR, order.getKupur());
						ord.put(PARAM_KEY_HAMILINE_NAMA, order.getHn());
						ord.put(PARAM_KEY_TEMETTU_KUPON_NO, order.getTemettu());
						ord.put(PARAM_KEY_RUCHAN_KUPON_NO, order.getRuchan());
						ord.put(PARAM_KEY_DOVIZ_KUPUR, order.getDovizKupur());
						ord.put(PARAM_KEY_REF_NO, refNbr.toString());
						ord.put(PARAM_KEY_FROM_CSV, "true");

						csvRow = order.getIndex() + "," + order.getKurum()
								+ "," + order.getMIC() + ","
								+ order.getISIN() + ","
								+ order.getEkTanim() + ","
								+ order.getHesapNo() + ","
								+ order.getStrSeriNo() + ","
								+ order.getEndSeriNo() + ","
								+ order.getAmount() + ","
								+ order.getTertip() + ","
								+ order.getTertipGrubu() + ","
								+ order.getKupur() + "," + order.getHn()
								+ "," + order.getTemettu() + ","
								+ order.getRuchan() + ","
								+ order.getDovizKupur();

						ord.put(PARAM_KEY_CSV_ROW, csvRow);
						ord.put(PARAM_KEY_ORDER_COUNT, tableSize);

						ServiceExecuter.executeInQueue(ord, JMSConstants.WEBLOGIC_JMS_UNKNOWN_SHARE_QUEUE);
						controlMap.put(csvRow, "");
					}
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN,
							null, e);
					for (int orderIndex = 0; orderIndex < tableSize; orderIndex++) {
						String msgOid = orderSP.getAsString(PARAM_KEY_MESSAGE_OID);
						order = (Order) tempArray.get(orderIndex);
						String orderNo = String.valueOf(groupIndex);

						try {
							csvRow = order.getIndex() + "," + order.getKurum()
									+ "," + order.getMIC() + ","
									+ order.getISIN() + ","
									+ order.getEkTanim() + ","
									+ order.getHesapNo() + ","
									+ order.getStrSeriNo() + ","
									+ order.getEndSeriNo() + ","
									+ order.getAmount() + ","
									+ order.getTertip() + ","
									+ order.getTertipGrubu() + ","
									+ order.getKupur() + "," + order.getHn()
									+ "," + order.getTemettu() + ","
									+ order.getRuchan() + ","
									+ order.getDovizKupur();
						}
						catch (Exception e1) {
							MkkLogger.log(MkkLevel.WARN,
									null,
									e1);
						}
						if (!controlMap.containsKey(csvRow)) {
							MessageDetailUtil.createMessageDetailWithNewTrx(msgOid, orderNo,
									csvRow, e);
							UnknownShareUtil.callNotificationInNewTx(orderSP,
									orderNo, e.getCode(), e.getMessage());
						}
					}
				}
			}

			UnknownShareUtil.callNotificationInNewTx(orderSP, "1", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.");
		}
		catch (Exception e) {
			UnknownShareUtil.callNotificationInNewTx(orderSP, "1", new KSPException(e).getCode(), new KSPException(e).getMessage());
			MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString(PARAM_KEY_MESSAGE_OID), "1", csvRow, new KSPException(e));
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return outSP;

	}

}