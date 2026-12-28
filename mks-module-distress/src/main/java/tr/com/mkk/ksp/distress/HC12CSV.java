package tr.com.mkk.ksp.distress;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 * 
 *         To change the template for this generated type comment go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
@Component(name = MksComponent.Distress)
public class HC12CSV {

	/**
	 * <b>Servis adi: </b>MKK_HC12_CREATE_NEW_CSV_ENTRY <br>
	 * <b>Amac: </b>Haciz kaldırma CSV işlemini başlatan servistir <br>
	 * <b>Spec: </b>HC12 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=8128463 <br>
	 * <b>Input: </b>CSV,MESSAGE_OID,SENDER_MEMBER,SENDER <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>-
	 * </ul>
	 * 
	 * @param spBag ...
	 * @return ...
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.MKK_HC12_CREATE_NEW_CSV_ENTRY)
	public SP create_new_csv_entry(SP orderSP) throws KSPException {
		SP outSP = new SP();
		String memberId = "";
		CsvReader csv = null;
		try {
			SP order = new SP();
			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			String msg = orderSP.getAsString("MESSAGE_OID");
			HashMap map46 = new HashMap();// Kaldırılan Dosya
											// Bilgileri(Kaldırılan Dosya No,
											// Kaldırılan Dosya Bildiren Kurum)
											// ve (Üye+Hesap No) bilgileri aynı
											// ise; Kaldıran Dosya Bilgileri
											// (Dosya No, Bildiren Kurum, Haciz
											// Kaldırma Nedeni, Açıklama, Haciz
											// Kaldırma Durumu) aynı mı?
			HashMap map47 = new HashMap();// adet dışındaki datalar aynı mı
											// kontrolü için tutulan map
			HashMap mapError = new HashMap();// hatalı csv satırlarını tutan map
			List csvList = new ArrayList();// diğer csv kayıtlarını tutar
			String[] valuecsv;
			String senderMember = orderSP.getAsString("SENDER_MEMBER");
			String userCode = orderSP.getAsString("SENDER");
			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");

			while (csv.readRecord()) {

				order.putAll(orderSP);
				String siraNo = csv.get(0);
				String kaldirilanDosyaNo = csv.get(1);
				String kaldirilanDosyaBildirenKurum = csv.get(2);
				String dosyaNo = csv.get(3);
				String bildirenKurum = csv.get(4);
				String hczKaldirNeden = csv.get(5);
				String aciklama = csv.get(6);
				String uyeKodu = csv.get(7);
				String hesapNo = csv.get(8);
				String sicilNo = csv.get(9);
				String mic = csv.get(10);
				String isin = csv.get(11);
				String ekTanim = csv.get(12);

				// HC046 : Kaldırılan Dosya Bilgileri(Kaldırılan Dosya No,
				// Kaldırılan Dosya Bildiren Kurum) ve (Üye+Hesap No) bilgileri
				// aynı ise; Kaldıran Dosya Bilgileri (Dosya No, Bildiren Kurum,
				// Haciz Kaldırma Nedeni, Açıklama) aynı olmalıdır.
				String key = kaldirilanDosyaNo + kaldirilanDosyaBildirenKurum + uyeKodu + hesapNo;
				String errorKey = siraNo;
				KSPException errorCode = new KSPException(ErrorConstants.HC046_errorCode, "");
				String value = dosyaNo + bildirenKurum + hczKaldirNeden + aciklama;
				String valueCompare = "";
				if (map46.containsKey(key)) {
					valuecsv = (String[]) map46.get(key);
					// dosyaNo+bildirenKurum+hczKaldirNeden+aciklama+hczKaldirDurumu
					valueCompare = valuecsv[3] + valuecsv[4] + valuecsv[5] + valuecsv[6];
					if (!value.equals(valueCompare)) {
						if (!mapError.containsKey(errorKey))
							mapError.put(errorKey, errorCode);
						if (!mapError.containsKey(valuecsv[3]))
							mapError.put(valuecsv[0], errorCode);

					}
					else
						map46.put(key, csv.getValues());
				}
				else
					map46.put(key, csv.getValues());
				// HC047:"Sadece Adet sahası farklı olan birden fazla satır yer
				// almamalıdır.
				String key47 = kaldirilanDosyaNo + kaldirilanDosyaBildirenKurum + dosyaNo + bildirenKurum + hczKaldirNeden + aciklama + uyeKodu
						+ hesapNo + sicilNo + mic + isin + ekTanim;
				KSPException errorCode47 = new KSPException(ErrorConstants.HC047_errorCode, "");
				if (map47.containsKey(key47)) {
					valuecsv = (String[]) map47.get(key47);
					if (!mapError.containsKey(valuecsv[0]))
						mapError.put(valuecsv[0], errorCode47);
					if (!mapError.containsKey(errorKey))
						mapError.put(errorKey, errorCode47);
				}
				else
					map47.put(key47, csv.getValues());
				// HC048: "Sistemde Aynı Kaldırılan Dosya Bilgilerine
				// (Kaldırılan Dosya No, Kaldırılan Dosya Bildiren Kurum) sahip
				// birden fazla haciz dosyası kaydı var, csv dosyası ile haciz
				// kaldırma yapılamaz.

				SP distInfo = DistressUtil.findRelatedDistInfoByFileNoAndExecutiveOfficeKod(kaldirilanDosyaNo, kaldirilanDosyaBildirenKurum);
				KSPException errorCode48 = new KSPException(ErrorConstants.HC048_errorCode, "");
				if (distInfo.existsKey("EXCEPTION")) {
					if (!mapError.containsKey(errorKey))
						mapError.put(errorKey, errorCode48);
				}
				// HC053 : Gönderen üye ve kaldirilanDosyaBildirenKurum farklı
				KSPException errorCode53 = new KSPException(ErrorConstants.HC053_errorCode, "");
				if (!KSPConstants.MKK_CODE.equals(senderMember)) {
					List distInfoList = DistressUtil.findRelatedDistInfoByFileNoAndExecutiveOfficeKod(kaldirilanDosyaNo, kaldirilanDosyaBildirenKurum,
							"");

					if (distInfoList.isEmpty())
						MkkLogger.log(MkkLevel.INFO, "FILE_NO : " + kaldirilanDosyaNo + " EXECUTIVE_OFFICE: " + kaldirilanDosyaBildirenKurum
								+ " için DIST_INFOS kaydı bulunamadı...");
					else {
						for (int i = 0; i < distInfoList.size(); i++) {
							DistressInformation distInfos = (DistressInformation) distInfoList.get(i);

							SP memberSp = new SP();
							memberSp.put("OID", distInfos.getUsercodeMbrIdOid());
							memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
							SP member = ServiceExecuter.execute(memberSp);
							if (member.existsKey("MBR_ID")) {
								memberId = member.getAsString("MBR_ID");

								if (!StringUtils.equals(KSPConstants.MKK_CODE, memberId) && !memberId.equals(senderMember)) {
									if (!mapError.containsKey(errorKey))
										mapError.put(errorKey, errorCode53);
								}
							}
						}
					}
				}

				if (!KSPConstants.MKK_CODE.equals(senderMember) && !StringUtils.equals(senderMember, uyeKodu) && !mapError.containsKey(errorKey))
					mapError.put(errorKey, new KSPException(ErrorConstants.HC062_errorCode, ""));
			}
			// hatalı olan satırları mapErrorde tutmustuk ,hatasız csv satırları
			// icin mapErrorde olmayan satırlar işlenecektir.
			// hatalı olan satırlar için csvLog kaydı oluşturulacaktır.
			SP infoSP = null;

			csv = CsvReader.parse(csvString);
			while (csv.readRecord()) {
				String key = csv.get(0);
				// CSV Logging
				String csvRow = csv.getRawRecord();

				order.put("CSV_ROW", csvRow);

				if (!mapError.containsKey(key)) {

					infoSP = new SP();
					int count = 0;

					String siraNo = csv.get(0);
					String kaldirilanDosyaNo = csv.get(1);
					String kaldirilanDosyaBildirenKurum = csv.get(2);
					String dosyaNo = csv.get(3);
					String bildirenKurum = csv.get(4);
					String hczKaldirNeden = csv.get(5);
					String aciklama = csv.get(6);
					String uyeKodu = csv.get(7);
					String hesapNo = csv.get(8);
					String sicilNo = csv.get(9);
					String mic = csv.get(10);
					String isin = csv.get(11);
					String ekTanim = csv.get(12);
					String adet = csv.get(13);

					infoSP.put("MSG_ID_OID", msg);
					infoSP.put("TAX_OFFICE", kaldirilanDosyaBildirenKurum);
					infoSP.put("HBN", kaldirilanDosyaNo);
					infoSP.put("LIST", count, "ORDER_NO", siraNo);
					infoSP.put("LIST", count, "ACCOUNT_NO", hesapNo);
					infoSP.put("LIST", count, "ISIN", isin);
					infoSP.put("LIST", count, "SECURITY_MEMBER_CODE", uyeKodu);
					infoSP.put("LIST", count, "REG_NO", sicilNo);
					infoSP.put("LIST", count, "MIC", mic);
					infoSP.put("LIST", count, "AMOUNT", adet);
					infoSP.put("LIST", count, "ADD_DEF_CODE", ekTanim);
					infoSP.put("LIST", count, "MBR_USER_CODE", userCode);
					infoSP.put("LIST", count, "EXPLANATION", aciklama);
					infoSP.put("LIST", count, "DIST_RMV_FILE_NO", dosyaNo);
					infoSP.put("LIST", count, "DIST_RMV_EXEC_OFFICE", bildirenKurum);
					infoSP.put("LIST", count, "DIST_RMV_REASON_FLAG", hczKaldirNeden);
					infoSP.put("LIST", count, "CSV_ROW", csvRow);
					infoSP.put("MBR_USER_CODE", userCode);

					if (!KSPConstants.MKK_CODE.equals(senderMember)) {
						infoSP.put("SENDER_MEMBER", uyeKodu);
					}
					else
						infoSP.put("SENDER_MEMBER", senderMember);

					csvList.add(infoSP);

				}
				else
					MessageDetailUtil.createMessageDetailWithNewTrx(msg, key, csvRow, (KSPException) mapError.get(key));
			}

			SP spHcz = new SP();
			spHcz.setServiceName(MksServiceEnum.DISTRESS_AUTOMATIC_DISTRESS_REMOVAL_HC12HC58);

			Iterator itInfo = csvList.iterator();
			SP infSP = null;
			while (itInfo.hasNext()) {
				infSP = (SP) itInfo.next();
				spHcz.putAll(infSP);
				try {
					ServiceExecuter.executeLongInNewTx(spHcz);

					createCSVLog(msg, infSP, null);
				}
				catch (Exception ex) {
					createCSVLog(msg, infSP, new KSPException(ex));
					MkkLogger.log(MkkLevel.WARN, new KSPException(ex));
				}
			}

		}
		catch (KSPException e) {
			throw e;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (null != csv)
				csv.close();
		}
		return outSP;
	}

	public static void createCSVLog(String msgId, SP orderSP, KSPException e) {
		for (int i = 0; i < orderSP.getSize("LIST"); i++)
			try {
				MessageDetailUtil.createMessageDetailWithNewTrx(msgId, orderSP.getAsString("LIST", i, "ORDER_NO"),
						orderSP.getAsString("LIST", i, "CSV_ROW"), e);
			}
			catch (KSPException e1) {
				MkkLogger.log(MkkLevel.WARN, e);
			}
	}

}