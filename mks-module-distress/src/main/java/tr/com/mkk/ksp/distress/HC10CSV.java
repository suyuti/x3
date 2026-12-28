package tr.com.mkk.ksp.distress;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

import org.apache.commons.lang3.StringUtils;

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
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Distress)
public class HC10CSV {

	// MKK_HC10_PROCESS_CSV_VALIDATE
	@MksService(serviceName = MksServiceEnum.MKK_HC10_PROCESS_CSV_VALIDATE)
	public void processMessage_validate(SP spin) throws KSPException {
		int k = 0;
		try {
			for (k = 0; k < spin.getSize("TABLE"); k++) {
				String dosyaNo = spin.getAsString("TABLE", k, "MKK_HC_DOSYA_NUMARASI");
				String icraDairesi = spin.getAsString("TABLE", k, "MKK_HC_ICRA_DAIRESI");
				String alacakMikt = spin.getAsString("TABLE", k, "MKK_HC_ALACAK_MIKTARI");
				String karar = spin.getAsString("TABLE", k, "MKK_HC_KARAR");
				String aciklama = spin.getAsString("TABLE", k, "MKK_HC_ACIKLAMA");
				String yatSicil = spin.getAsString("TABLE", k, "MKK_HC_YATIRIMCI_SICIL");
				String araciKurum = spin.getAsString("TABLE", k, "MKK_HC_ARACI_KURUM");
				String yatHesap = spin.getAsString("TABLE", k, "MKK_HC_YATIRIMCI_HESAP");
				String yatAltHesap = spin.getAsString("TABLE", k, "MKK_HC_YATIRIMCI_ALT_HESAP");
				String mic = spin.getAsString("TABLE", k, "MKK_HC_MIC");
				String isin = spin.getAsString("TABLE", k, "MKK_HC_ISIN");
				String ekTanim = spin.getAsString("TABLE", k, "MKK_HC_EK_TANIM");
				String haczAdet = spin.getAsString("TABLE", k, "MKK_HC_HACZE_ADET");

				String accIdOid = "";
				boolean isError = false;
				boolean isUyeNotOk = false;
				boolean isAdetNotPos = false;
				boolean isAltHesapNotDef = false;
				boolean isAltHesapNotOk = false;
				boolean isUyeHesapNotOk = false;
				boolean isMicNotDefined = false;
				boolean isIsinMicNotDef = false;
				boolean isAddDefNotDefined = false;

				if (!yatSicil.equals("")) {
					SP inv = new SP();
					inv.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
					inv.put("CRI_REG_NO", yatSicil);
					inv.put("INV_STAT", KSPConstants.HEPSI);
					inv = ServiceExecuter.execute(inv);
					if (!inv.existsKey("INV_OID"))
						throw new KSPException(ErrorConstants.Y017_errorCode, "Sicil tanımlı olmalıdır.");
				}
				if (!araciKurum.equals("")) {
					SP mbr = new SP();
					mbr.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					mbr.put("MEMBER_ID", araciKurum);
					mbr = ServiceExecuter.execute(mbr);
					if (!mbr.existsKey("MBR_OID"))
						isUyeNotOk = true;
					if (yatHesap.equals(""))
						isError = true;
					else {
						SP acc = new SP();
						acc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
						acc.put("MEMBER_ID", araciKurum);
						acc.put("ACC_NO", yatHesap);
						acc = ServiceExecuter.execute(acc);
						if (acc.existsKey("ACC_OID")) {
							accIdOid = acc.getAsString("ACC_OID");
						}
						else {
							isUyeHesapNotOk = true;
						}
						if (yatAltHesap.equals(""))
							isError = true;
						else {
							SP subacc = new SP();
							subacc.setServiceName(MksServiceEnum.GET_SUBACCOUNT_FROM_CODE);
							subacc.put("subAccCode", yatAltHesap);
							subacc = ServiceExecuter.execute(subacc);
							if (!subacc.existsKey("subAccOid"))
								isAltHesapNotDef = true;
							if (StringUtils.equals(yatAltHesap, KSPConstants.REHIN_ALINAN_KIYMETLER))
								isAltHesapNotOk = true;
							if (mic.equals(""))
								isError = true;
							else {
								SP micSp = new SP();
								micSp.setServiceName(MksServiceEnum.SECURITIES_GET_MIC);
								micSp.put("MIC", mic);
								micSp = ServiceExecuter.execute(micSp);
								if (!micSp.existsKey("MIC_OID"))
									isMicNotDefined = true;
								if (isin.equals(""))
									isError = true;
								else {
									SP isinMic = new SP();
									isinMic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
									isinMic.put("ISIN", isin);
									isinMic.put("MIC", mic);
									isinMic = ServiceExecuter.execute(isinMic);
									if (!isinMic.existsKey("ISIN_MIC_OID"))
										isIsinMicNotDef = true;
									if (ekTanim.equals(""))
										isError = true;
									else {
										SP adddef = new SP();
										adddef.setServiceName(MksServiceEnum.SECURITIES_GET_ADDITIONAL_DEF);
										adddef.put("ADD_DEF_CODE", ekTanim);
										adddef = ServiceExecuter.execute(adddef);
										if (!adddef.existsKey("ADD_DEF_OID"))
											isAddDefNotDefined = true;
										if (haczAdet.equals(""))
											isError = true;
										else {
											if (new BigDecimal(haczAdet).compareTo(new BigDecimal(0)) != 1)
												isAdetNotPos = true;
										}
									}
								}
							}
						}
					}
				}
				else {
					if (!yatHesap.equals(""))
						isError = true;
					else {
						if (!yatAltHesap.equals(""))
							isError = true;
						else {
							if (!mic.equals(""))
								isError = true;
							else {
								if (!isin.equals(""))
									isError = true;
								else {
									if (!ekTanim.equals(""))
										isError = true;
									else {
										if (!haczAdet.equals(""))
											isError = true;
									}
								}
							}
						}
					}
				}
				if (isError)
					throw new KSPException(ErrorConstants.HC021_errorCode,
							"Üye kodu, hesap no, sicil no, Alt hesap,Mic,ISIN,Ektanım,Adet bilgilerinden en az biri dolu ise tümü dolu olmalıdır.");
				if (isUyeNotOk)
					throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { araciKurum });
				if (isAdetNotPos)
					throw new KSPException(ErrorConstants.HC022_errorCode,
							"Üye kodu, hesap no, sicil no, Alt hesap,Mic,ISIN,Ektanım,Adet bilgilerinden en az biri dolu ise adet sıfırdan büyük olmalıdır.");
				if (isAltHesapNotDef)
					throw new KSPException(ErrorConstants.TM44_errorCode, "Alt hesap bilgisi tanımlı olmalıdır.");
				if (isAltHesapNotOk)
					throw new KSPException(ErrorConstants.HC023_errorCode, "Alt hesap bilgisi dolu ise, RHNV,RHNA,GKRL,OPOZ ve HAPS olmamalıdır.");
				if (isUyeHesapNotOk)
					throw new KSPException(ErrorConstants.Y137_errorCode, "Hesap No Üyede açılmış olmalıdır.");
				if (isMicNotDefined)
					throw new KSPException(ErrorConstants.TM240_errorCode, "MIC kodu MICS listesinde tanımlı olmalıdır.");
				if (isIsinMicNotDef)
					throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu , ISIN kodu tanımlı olmalıdır.", new String[] { mic, isin });
				if (isAddDefNotDefined)
					throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { ekTanim });
				if (!accIdOid.equals("")) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACC_BY_INV_REGNO);
					temp.put("CRI_REG_NO", yatSicil);
					temp.put("MBR_ID", araciKurum);
					temp.put("INV_STAT", KSPConstants.HEPSI);
					temp = ServiceExecuter.execute(temp);
					boolean isFound = false;
					if (!StringUtils.equals(KSPConstants.REHIN_ALINAN_KIYMETLER, yatAltHesap)) {
						for (int n = 0; n < temp.getSize("LIST"); n++) {
							if (accIdOid.equals(temp.getAsString("LIST", n, "ACC_OID"))) {
								isFound = true;
								break;
							}
						}
						if (!isFound)
							throw new KSPException(ErrorConstants.Y138_errorCode, "Hesap No ile sicil no eşleşmiş olmalıdır.");
					}
				}
				if (!karar.equals(DistressConstants.KARAR_IHTIYATI_TEDBIR_KIYMETE_P)
						&& !karar.equals(DistressConstants.KARAR_IHTIYATI_TEDBIR_HESABA_H)
						&& new BigDecimal(alacakMikt).compareTo(new BigDecimal(0)) != 1)
					throw new KSPException(ErrorConstants.HC024_errorCode,
							"Borç tutarı sahası ihtiyati tedbir için 0.00 olabilir, ihtiyati tedbirden farklı işlemler için sıfırdan büyük olmalıdır.");
				if ((aciklama.indexOf(";") != -1) && (dosyaNo.indexOf(";") != -1) && (icraDairesi.indexOf(";") != -1))
					throw new KSPException(ErrorConstants.HC025_errorCode,
							"Açıklama, dosya no,bildiren kurum sahalarında noktalı virgül(;)  kullanılamaz.");
				if (k != 0) {
					if (spin.getAsString("TABLE", k, "PARAM3").equals(spin.getAsString("TABLE", k - 1, "PARAM3"))) {
						throw new KSPException(ErrorConstants.HC020_errorCode,
								"Haciz dosya bilgileri ve haciz hesap detay bilgileri aynı olan birden fazla kayıt yer almamalıdır.");
					}
					if (!spin.getAsString("TABLE", k, "MKK_HC_ALACAK_MIKTARI").equals(spin.getAsString("TABLE", k - 1, "MKK_HC_ALACAK_MIKTARI"))) {
						throw new KSPException(ErrorConstants.HC026_errorCode,
								"Aynı haciz dosya bilgilerine sahip iki kaydın alacak tutarı alanı farklı olamaz.");
					}
					if ((spin.getAsString("TABLE", k, "MKK_HC_ARACI_KURUM").equals("")
							&& !spin.getAsString("TABLE", k - 1, "MKK_HC_ARACI_KURUM").equals("")) ||
							(!spin.getAsString("TABLE", k, "MKK_HC_ARACI_KURUM").equals("")
									&& spin.getAsString("TABLE", k - 1, "MKK_HC_ARACI_KURUM").equals(""))) {
						throw new KSPException(ErrorConstants.HC027_errorCode,
								"Aynı haciz dosya bilgilerine sahip kayıtlar ya normal haciz yada iştirak haczi özellikli olmalıdır.");
					}
				}

				SP balanceControl = new SP();
				balanceControl.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);
				balanceControl.put("ACCOUNT_OID", DistressUtil.getAccount(araciKurum, yatHesap));
				balanceControl.put("ISINMIC_OID", DistressUtil.getIsinMicOid(isin, mic));
				balanceControl.put("SUBACCOUNT_OID", DistressUtil.getSubAccFromCode(yatAltHesap));
				balanceControl.put("MBR_ID_OID", DistressUtil.call_ACCOUNT_GET_MEMBER(araciKurum, "").get("MBR_OID"));
				balanceControl.put("ADD_DEF_CODE_OID", DistressUtil.getAddDefOid(ekTanim));
				balanceControl = ServiceExecuter.execute(balanceControl);
				if (!balanceControl.existsKey("BALANCE") || balanceControl.get("BALANCE").toBigDecimal().compareTo(new BigDecimal(haczAdet)) < 0)
					throw new KSPException(ErrorConstants.HC064_errorCode,
							"Seçili satır için Haczedilecek adet değeri mevcut bakiye değerinden büyük olamaz ");

			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "HC10CSV_hata", e);
			for (int i = 0; i < spin.getSize("TABLE"); i++) {
				if (spin.existsKey("TABLE", i, "MSG_CHANNEL")) {
					if (spin.getAsString("TABLE", i, "MSG_CHANNEL").equals(DistressConstants.MSG_CHANNEL_CSV)) {
						String csvRow = spin.getAsString("TABLE", i, "CSV_ROW");
						if (i == k)
							DistressUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("TABLE", i, "ORDER_INDEX"), csvRow, new KSPException(e).getCode(),
									true);
						else
							DistressUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("TABLE", i, "ORDER_INDEX"), csvRow,
									ErrorConstants.HC038_errorCode, true);
					}
				}
			}
			ExceptionHandler.throwException(e);
		}
	}

	/**
	 * <b>Servis adi: </b>MKK_HC10_CREATE_NEW_ENTRY_CSV <br>
	 * <b>Amac: </b>ÜYE HACİZ KOYMA <br>
	 * <b>Spec: </b>HC10CSV -
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=11044109 <br>
	 * <b>Input: </b>SP <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>SP()</li>
	 * </ul>
	 * 
	 * @param orderSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC10_CREATE_NEW_ENTRY_CSV)
	public void processMessage_CREATE_NEW_ENTRY_CSV(SP orderSP) throws KSPException {
		SP order = new SP();
		CsvReader csv = null;
		try {

			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			Map notifListMap = new HashMap();
			int csvRovCount = CsvUtil.getCsvRowCount(csvString);
			HashMap[] arrMap = new HashMap[csvRovCount];
			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");
			int count = 0;
			while (csv.readRecord()) {

				String orderDetail = csv.getRawRecord();
				String orderInd = csv.get(0);
				String dosyaNo = csv.get(1);
				String icraDairesi = csv.get(2);
				String alacakMikt = csv.get(3);
				String karar = csv.get(4);
				String aciklama = csv.get(5);
				String yatSicil = csv.get(6);
				String araciKurum = csv.get(7);
				String yatHesap = csv.get(8);
				String yatAltHesap = csv.get(9);
				String mic = csv.get(10);
				String isin = csv.get(11);
				String ekTanim = csv.get(12);
				String haczAdet = csv.get(13);

				arrMap[count] = new HashMap();
				arrMap[count].put("MKK_HC_DOSYA_NUMARASI", dosyaNo);
				arrMap[count].put("MKK_HC_ICRA_DAIRESI", icraDairesi);
				arrMap[count].put("MKK_HC_ALACAK_MIKTARI", alacakMikt);
				arrMap[count].put("MKK_HC_KARAR", karar);
				arrMap[count].put("MKK_HC_ACIKLAMA", aciklama);
				arrMap[count].put("MKK_HC_YATIRIMCI_SICIL", yatSicil);
				arrMap[count].put("MKK_HC_ARACI_KURUM", araciKurum);
				arrMap[count].put("MKK_HC_YATIRIMCI_HESAP", yatHesap);
				arrMap[count].put("MKK_HC_YATIRIMCI_ALT_HESAP", yatAltHesap);
				arrMap[count].put("MKK_HC_MIC", mic);
				arrMap[count].put("MKK_HC_ISIN", isin);
				arrMap[count].put("MKK_HC_EK_TANIM", ekTanim);
				arrMap[count].put("MKK_HC_HACZE_ADET", haczAdet);
				arrMap[count].put("ORDER_INDEX", orderInd);
				arrMap[count].put("MSG_CHANNEL", DistressConstants.MSG_CHANNEL_CSV);
				arrMap[count].put("CSV_ROW", orderDetail);
				arrMap[count].put("PARAM", yatSicil + "_" + dosyaNo + "_" + icraDairesi + "_" + karar + "_" + aciklama);
				arrMap[count].put("PARAM2", yatSicil + "_" + dosyaNo + "_" + icraDairesi + "_" + karar + "_" + aciklama + "_" +
						alacakMikt + "_" + yatHesap + "_" + yatAltHesap + "_" + mic + "_" +
						isin + "_" + ekTanim + "_" + haczAdet + "_" + orderInd);
				arrMap[count].put("PARAM3", yatSicil + "_" + dosyaNo + "_" + icraDairesi + "_" + karar + "_" + aciklama + "_" +
						alacakMikt + "_" + yatHesap + "_" + yatAltHesap + "_" + mic + "_" +
						isin + "_" + ekTanim);
				count++;
			}
			for (int i = 0; i < count; i++) {
				notifListMap.put(arrMap[i].get("PARAM2"), arrMap[i]);
			}
			int index = 0;
			SP spList = new SP();
			Map sortedMap = new TreeMap(notifListMap);
			for (Iterator iter = sortedMap.keySet().iterator(); iter.hasNext();) {
				HashMap element = (HashMap) sortedMap.get((String) iter.next());

				spList.put("LIST", index, "MKK_HC_DOSYA_NUMARASI", element.get("MKK_HC_DOSYA_NUMARASI").toString());
				spList.put("LIST", index, "MKK_HC_ICRA_DAIRESI", element.get("MKK_HC_ICRA_DAIRESI").toString());
				spList.put("LIST", index, "MKK_HC_ALACAK_MIKTARI", element.get("MKK_HC_ALACAK_MIKTARI").toString());
				spList.put("LIST", index, "MKK_HC_KARAR", element.get("MKK_HC_KARAR").toString());
				spList.put("LIST", index, "MKK_HC_ACIKLAMA", element.get("MKK_HC_ACIKLAMA").toString());
				spList.put("LIST", index, "MKK_HC_YATIRIMCI_SICIL", element.get("MKK_HC_YATIRIMCI_SICIL").toString());
				spList.put("LIST", index, "MKK_HC_ARACI_KURUM", element.get("MKK_HC_ARACI_KURUM").toString());
				spList.put("LIST", index, "MKK_HC_YATIRIMCI_HESAP", element.get("MKK_HC_YATIRIMCI_HESAP").toString());
				spList.put("LIST", index, "MKK_HC_YATIRIMCI_ALT_HESAP", element.get("MKK_HC_YATIRIMCI_ALT_HESAP").toString());
				spList.put("LIST", index, "MKK_HC_MIC", element.get("MKK_HC_MIC").toString());
				spList.put("LIST", index, "MKK_HC_ISIN", element.get("MKK_HC_ISIN").toString());
				spList.put("LIST", index, "MKK_HC_EK_TANIM", element.get("MKK_HC_EK_TANIM").toString());
				spList.put("LIST", index, "MKK_HC_HACZE_ADET", element.get("MKK_HC_HACZE_ADET").toString());
				spList.put("LIST", index, "ORDER_INDEX", element.get("ORDER_INDEX").toString());
				spList.put("LIST", index, "MSG_CHANNEL", element.get("MSG_CHANNEL").toString());
				spList.put("LIST", index, "CSV_ROW", element.get("CSV_ROW").toString());
				spList.put("LIST", index, "PARAM", element.get("PARAM").toString());
				spList.put("LIST", index, "PARAM2", element.get("PARAM2").toString());
				spList.put("LIST", index, "PARAM3", element.get("PARAM3").toString());
				index++;
			}
			int group = 1;
			String param = "";

			for (int k = 0; k < spList.getSize("LIST"); k++) {
				if (!param.equals("") && !param.equals(spList.getAsString("LIST", k, "PARAM"))) {
					// Mesaja ilişkin bilgiler
					order.put("MESSAGE_ID", orderSP.getAsString("MESSAGE_ID"));
					order.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
					order.put("SENDER_MEMBER", orderSP.getAsString("SENDER_MEMBER"));
					order.put("TYPE", orderSP.getAsString("TYPE"));
					order.put("SENDER_TYPE", orderSP.getAsString("SENDER_TYPE"));
					order.put("SENDER", orderSP.getAsString("SENDER"));
					order.put("PURPOSE", orderSP.getAsString("PURPOSE"));
					order.put("MSG_FUNCTION_OID", orderSP.getAsString("MSG_FUNCTION_OID"));
					order.put("SENDER_REFERENCE", orderSP.getAsString("SENDER_REFERENCE"));
					order.put("HC10CSV", true);
					order.put("EXECUTE_SERVICE", MksServiceEnum.MKK_HC10_PROCESS_CSV.toString());
					order.setServiceName(MksServiceEnum.MKK_HC10_PROXY_PROCESS_CSV);

					ServiceExecuter.executeInQueue(order, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);

					order = new SP();
					group++;
				}
				param = spList.getAsString("LIST", k, "PARAM");
				int rowIndex = order.getSize("TABLE");
				order.put("TABLE", rowIndex, "MKK_HC_DOSYA_NUMARASI", spList.getAsString("LIST", k, "MKK_HC_DOSYA_NUMARASI"));
				order.put("TABLE", rowIndex, "MKK_HC_ICRA_DAIRESI", spList.getAsString("LIST", k, "MKK_HC_ICRA_DAIRESI"));
				order.put("TABLE", rowIndex, "MKK_HC_ALACAK_MIKTARI", spList.getAsString("LIST", k, "MKK_HC_ALACAK_MIKTARI"));
				order.put("TABLE", rowIndex, "MKK_HC_KARAR", spList.getAsString("LIST", k, "MKK_HC_KARAR"));
				order.put("TABLE", rowIndex, "MKK_HC_ACIKLAMA", spList.getAsString("LIST", k, "MKK_HC_ACIKLAMA"));
				order.put("TABLE", rowIndex, "MKK_HC_YATIRIMCI_SICIL", spList.getAsString("LIST", k, "MKK_HC_YATIRIMCI_SICIL"));
				order.put("TABLE", rowIndex, "MKK_HC_ARACI_KURUM", spList.getAsString("LIST", k, "MKK_HC_ARACI_KURUM"));
				order.put("TABLE", rowIndex, "MKK_HC_YATIRIMCI_HESAP", spList.getAsString("LIST", k, "MKK_HC_YATIRIMCI_HESAP"));
				order.put("TABLE", rowIndex, "MKK_HC_YATIRIMCI_ALT_HESAP", spList.getAsString("LIST", k, "MKK_HC_YATIRIMCI_ALT_HESAP"));
				order.put("TABLE", rowIndex, "MKK_HC_MIC", spList.getAsString("LIST", k, "MKK_HC_MIC"));
				order.put("TABLE", rowIndex, "MKK_HC_ISIN", spList.getAsString("LIST", k, "MKK_HC_ISIN"));
				order.put("TABLE", rowIndex, "MKK_HC_EK_TANIM", spList.getAsString("LIST", k, "MKK_HC_EK_TANIM"));
				order.put("TABLE", rowIndex, "MKK_HC_HACZE_ADET", spList.getAsString("LIST", k, "MKK_HC_HACZE_ADET"));
				order.put("TABLE", rowIndex, "ORDER_INDEX", spList.getAsString("LIST", k, "ORDER_INDEX"));
				order.put("TABLE", rowIndex, "MSG_CHANNEL", spList.getAsString("LIST", k, "MSG_CHANNEL"));
				order.put("TABLE", rowIndex, "CSV_ROW", spList.getAsString("LIST", k, "CSV_ROW") + "_HACIZDOSYA" + group);
				order.put("TABLE", rowIndex, "PARAM", spList.getAsString("LIST", k, "PARAM"));
				order.put("TABLE", rowIndex, "PARAM2", spList.getAsString("LIST", k, "PARAM2"));
				order.put("TABLE", rowIndex, "PARAM3", spList.getAsString("LIST", k, "PARAM3"));
				if (spList.getAsString("LIST", k, "MKK_HC_ARACI_KURUM").equals(""))
					order.put("TABLE", rowIndex, "IS_EMPTY", true);
				else
					order.put("TABLE", rowIndex, "IS_EMPTY", false);
			}
			if (order.getSize("TABLE") > 0) {
				// Mesaja ilişkin bilgiler
				order.put("MESSAGE_ID", orderSP.getAsString("MESSAGE_ID"));
				order.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
				order.put("SENDER_MEMBER", orderSP.getAsString("SENDER_MEMBER"));
				order.put("TYPE", orderSP.getAsString("TYPE"));
				order.put("SENDER_TYPE", orderSP.getAsString("SENDER_TYPE"));
				order.put("SENDER", orderSP.getAsString("SENDER"));
				order.put("PURPOSE", orderSP.getAsString("PURPOSE"));
				order.put("MSG_FUNCTION_OID", orderSP.getAsString("MSG_FUNCTION_OID"));
				order.put("SENDER_REFERENCE", orderSP.getAsString("SENDER_REFERENCE"));
				order.put("HC10CSV", true);
				order.put("EXECUTE_SERVICE", MksServiceEnum.MKK_HC10_PROCESS_CSV.toString());
				order.setServiceName(MksServiceEnum.MKK_HC10_PROXY_PROCESS_CSV);
				ServiceExecuter.executeInQueue(order, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (null != csv)
				csv.close();
		}
	}

	/**
	 * <b>Servis adi: </b>MKK_HC10_PROXY_PROCESS_CSV
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC10_PROXY_PROCESS_CSV)
	public SP proxyCsvService(SP spin) throws KSPException {
		try {
			String execService = spin.getAsString("EXECUTE_SERVICE");
			spin.setServiceName(MksServiceEnum.valueOf(execService));
			ServiceExecuter.executeLongInNewTx(spin);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "proxyCsvService_ERROR: " + Tools.stackTraceToString(e));
		}
		return spin;
	}

	/**
	 * <b>Servis adi: </b>MKK_HC10_CREATE_NEW_ENTRY_MKK_CSV <br>
	 * <b>Amac: </b>MKK HACİZ KOYMA Borçlunun sicilindeki borç tutarı kadar
	 * otomatik haciz yapılmasının sağlar. <br>
	 * <b>Spec: </b>HC10CSV -
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=11044109 <br>
	 * <b>Input: </b>SP <br>
	 * <b>Output: </b>
	 * <ul>
	 * <li>-</li>
	 * </ul>
	 * 
	 * @param orderSP
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.MKK_HC10_CREATE_NEW_ENTRY_MKK_CSV)
	public void processMessage_CREATE_NEW_ENTRY_MKK_CSV(SP orderSP) throws KSPException {
		HashMap mapControl = new HashMap(); // HC061 hata kontrolu icin
											// kullnılacak
		SP orderCsvSP = new SP();
		SP invSP = new SP();
		CsvReader csv = null;
		try {

			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);

			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");

			// Mesaja ilişkin bilgiler
			orderCsvSP.put("MESSAGE_ID", orderSP.getAsString("MESSAGE_ID"));
			orderCsvSP.put("MESSAGE_OID", orderSP.getAsString("MESSAGE_OID"));
			orderCsvSP.put("SENDER_MEMBER", orderSP.getAsString("SENDER_MEMBER"));
			orderCsvSP.put("TYPE", orderSP.getAsString("TYPE"));
			orderCsvSP.put("SENDER_TYPE", orderSP.getAsString("SENDER_TYPE"));
			orderCsvSP.put("SENDER", orderSP.getAsString("SENDER"));
			orderCsvSP.put("PURPOSE", orderSP.getAsString("PURPOSE"));
			orderCsvSP.put("MSG_FUNCTION_OID", orderSP.getAsString("MSG_FUNCTION_OID"));
			orderCsvSP.put("SENDER_REFERENCE", orderSP.getAsString("SENDER_REFERENCE"));

			orderCsvSP.put("MKK_HC_SENDER_MEMBER", orderSP.getAsString("SENDER_MEMBER"));
			orderCsvSP.put("MKK_HC_SENDER", orderSP.getAsString("SENDER"));
			orderCsvSP.put("MKK_HC_VERGI_DAIRESI", "");
			orderCsvSP.put("MKK_HC_BILDIRIM_TARIHI", new MKKDateTime(true).toDateString());
			orderCsvSP.put("MKK_HC_ALACAK_PARA_BIRIMI", KSPConstants.CURR_CODE_TRL);
			orderCsvSP.put("MKK_HC_BEKLENEN_ALACAK", "0");
			orderCsvSP.put("MKK_HC_FERILERI_ICER", "1");
			orderCsvSP.put("MKK_HC_OTOMATIK_HACIZ", "1");
			orderCsvSP.put("MKK_RT_MSG_ID", orderSP.getAsString("MESSAGE_ID"));
			orderCsvSP.put("MKK_HC_SOURCE", DistressConstants.MSG_CHANNEL_CSV);
			orderCsvSP.put("MKK_HC_MSG_OID", orderSP.getAsString("MESSAGE_OID"));

			orderCsvSP.put("MKK_HC_DISTRESS_SERVICE", MksServiceEnum.MKK_HC_CREATE_AUTO_DISTRESS.toString());

			orderCsvSP.setServiceName(MksServiceEnum.MKK_HC10_PROXY_PROCESS_CSV);

			orderCsvSP.put("EXECUTE_SERVICE", MksServiceEnum.MKK_HC_PROCESS_DISTRESS.toString());

			int count = 0;

			while (csv.readRecord()) {

				// Emir bilgisini bir String'e yazmak için
				String orderDetail = csv.getRawRecord();

				String orderInd = csv.get(0);
				String yatSicil = csv.get(1);
				String icraDairesi = csv.get(2);
				String dosyaNo = csv.get(3);
				String karar = csv.get(4);
				String borcMikt = csv.get(5);

				String param = dosyaNo + "_" + yatSicil + "_" + icraDairesi + "_" + borcMikt + "_" + karar;

				orderCsvSP.put("MKK_HC_ICRA_DAIRESI", icraDairesi);
				orderCsvSP.put("MKK_HC_DOSYA_NUMARASI", dosyaNo);
				orderCsvSP.put("MKK_HC_ALACAK_MIKTARI", borcMikt);
				orderCsvSP.put("MKK_HC_KARAR", karar);
				orderCsvSP.put("MKK_HC_ACIKLAMA", "");
				orderCsvSP.put("MKK_HC_YATIRIMCI_SICIL", yatSicil);
				orderCsvSP.put("MKK_HC_INV_REG_NO_TABLE", 0, "REG_NO", yatSicil);
				orderCsvSP.put("ORDER_INDEX", orderInd);
				orderCsvSP.put("ORDER_DETAIL", orderDetail);

				try {
					String key = param;
					if (mapControl.containsKey(key)) {
						throw new KSPException(ErrorConstants.HC061_errorCode, "");
					}
					else
						mapControl.put(key, "");

					// diger hata kontrollerini yapiyor...
					invSP.clear();
					if (!yatSicil.equals("")) {
						invSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
						invSP.put("CRI_REG_NO", yatSicil);
						invSP.put("INV_STAT", KSPConstants.HEPSI);
						invSP = ServiceExecuter.execute(invSP);
						if (!invSP.existsKey("INV_OID"))
							throw new KSPException(ErrorConstants.Y017_errorCode, "Sicil tanımlı olmalıdır.");
					}
					invSP.clear();
					if (ServiceExecuter.execute(
							invSP.setServiceName(MksServiceEnum.BANKRUPT_EXISTS_BANKRUPT_SUSPEND_INFO)
									.put("REGISTRY_NO", yatSicil))
							.get("EXISTS").toBoolean())
						throw new KSPException(ErrorConstants.HC059_errorCode, "");

					ServiceExecuter.executeInQueue(orderCsvSP, JMSConstants.WEBLOGIC_JMS_SERVICE_QUEUE);

					count++;
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN,
							"NEW_ATTACHMENT_MKK_CSV: messageId : " + orderSP.getAsString("MESSAGE_ID") + " hata aldi, " + count + " satır islendi",
							e);
					DistressUtil.createCSVLog(orderSP.getAsString("MESSAGE_OID"), orderInd, orderDetail,
							new KSPException(e).getCode(), true);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (null != csv)
				csv.close();
		}
	}

}