package tr.com.mkk.ksp.securities;

import java.util.HashSet;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

// SECURITIES_TM16TGCSV_PROCESS_MESSAGE_CSV
@Component(name = MksComponent.Securities)
public class TM16TGCSV {

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM16TGCSV_PROCESS_MESSAGE_CSV)
	public void processMessage_CSV(SP orderSP) throws KSPException, CSException {
		SP order = null;
		CsvReader csv = null;
		int amount = 0;
		int serialLast = 0;
		int serialFirst = 0;
		HashSet hs = new HashSet();

		try {
			String csvString = orderSP.getAsString("CSV");
			csv = CsvReader.parse(csvString);
			if (orderSP.existsKey("CSV"))
				orderSP.remove("CSV");

			while (csv.readRecord()) {

				order = new SP();
				String emptyKeyword = CacheUtil.getGeneralParamByKeyCode("TM16_CSV_MAKE_EMPTY", "").getKeyValue();
				// Emir bilgisini bir String'e yazmak için

				String orderDetail = csv.getRawRecord();

				// CSV loglarını tutabilmek için ilgili emrin detayı içeri
				// gönderilir
				order.put(SecuritiesConstants.MSG_CHANNEL, SecuritiesConstants.MSG_CHANNEL_CSV);
				order.put("CSV_ROW", orderDetail);

				// Mesaja ilişkin bilgiler
				order.put(SecuritiesConstants.MESSAGE_MESSAGE_ID, orderSP.getAsString(SecuritiesConstants.MESSAGE_MESSAGE_ID));
				order.put(SecuritiesConstants.MESSAGE_MESSAGE_OID, orderSP.getAsString(SecuritiesConstants.MESSAGE_MESSAGE_OID));
				order.put(SecuritiesConstants.MESSAGE_SENDER_MEMBER_CODE, orderSP.getAsString(SecuritiesConstants.MESSAGE_SENDER_MEMBER_CODE));
				order.put(SecuritiesConstants.MESSAGE_TYPE_CODE, orderSP.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
				order.put(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE, orderSP.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE));
				order.put(SecuritiesConstants.MESSAGE_SENDER_USER, orderSP.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER));
				order.put(SecuritiesConstants.MESSAGE_PURPOSE, orderSP.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
				order.put(SecuritiesConstants.MESSAGE_SENDER_REFERENCE, orderSP.getAsString(SecuritiesConstants.MESSAGE_SENDER_REFERENCE));
				order.put(SecuritiesConstants.MESSAGE_SEQUENCE_NO, csv.getCurrentRecord() + 1);
				order.put("ORDER_INDEX", csv.get(0));
				/** Varolan bilgilerin alınması lazım. */
				SP temp = new SP();
				temp.put("TERTIBI", csv.get(4));
				temp.put("TERTIPGRUBU", csv.get(5));
				temp.put("ISIN", csv.get(1));
				temp.put("KUPUR", csv.get(6));
				temp.put("ILKSERINO", csv.get(2));
				temp.put("SONSERINO", csv.get(3));
				temp.put("PARABIRIMI", csv.get(7));
				String csvRow = order.getAsString("CSV_ROW");
				/**
				 * CSV den aynı kayda ait birden fazla güncelleme satırı
				 * gelmesini istemiyoruz.
				 */
				if (!hs.add(csv.get(1) +
						csv.get(2) +
						csv.get(3) +
						csv.get(4) +
						csv.get(5) +
						csv.get(6) +
						csv.get(7))) {
					SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow,
							ErrorConstants.H152_errorCode, false);
					continue;
				}

				/** EkTanım kodu kontrolu yapılıyor. */
				if (!StringUtils.isEmpty(csv.get(8))) {
					if (StringUtils.equals(emptyKeyword, csv.get(8))) {
						SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow,
								ErrorConstants.H153_errorCode, false);
						continue;
					}
					else if (null == SecuritiesUtil.getDefinedAddDef("", csv.get(8))) {
						SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow,
								ErrorConstants.TM407_errorCode, false);
						continue;
					}
				}
				/** İlgili kayıt veritabanında var mı kontrolu. */
				Denomination old = SecuritiesUtil._getDenominationInfo(temp);
				if (null == old) {
					SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow,
							ErrorConstants.H008_errorCode, false);
					continue;
				}
				order.put("PROCESS_TYPE", "ENTRY");
				order.put("ISIN", SecuritiesUtil._getIsin("", old.getIsin()).getIsin());
				order.put("PROCESS_TYPE", "ENTRY");
				order.put("ISIN", SecuritiesUtil._getIsin("", old.getIsin()).getIsin());
				order.put("NEW_ISIN", csv.get(1));
				order.put("ILKSERINO", old.getStartSerialno());
				order.put("SONSERINO", old.getEndSerialno());
				order.put("OLD_ILKSERINO", old.getStartSerialno());
				order.put("OLD_SONSERINO", old.getEndSerialno());
				order.put("NEW_ILKSERINO", csv.get(2));
				order.put("NEW_SONSERINO", csv.get(3));
				order.put("TERTIBI", csv.get(4));
				order.put("TERTIPGRUBU", csv.get(5));
				order.put("KUPUR", csv.get(6));
				order.put("PARABIRIMI", csv.get(7));
				// csv da bos bırakılmışsa
				if (!StringUtils.isEmpty(csv.get(8)))
					order.put("EKTANIMKODU", csv.get(8));
				else
					order.put("EKTANIMKODUOID", old.getSecAdditionalDef());
				if (!StringUtils.isEmpty(csv.get(9)))
					if (!StringUtils.isEmpty(emptyKeyword) &&
							StringUtils.equals(emptyKeyword, csv.get(9))) // boşa
																			// güncellenecek
						order.put("NEW_TERTIBI", "");
					else
						order.put("NEW_TERTIBI", csv.get(9));
				else
					order.put("NEW_TERTIBI", csv.get(4));
				if (!StringUtils.isEmpty(csv.get(10)))
					if (!StringUtils.isEmpty(emptyKeyword) &&
							StringUtils.equals(emptyKeyword, csv.get(10))) // boşa
																			// güncellenecek
						order.put("NEW_TERTIPGRUBU", "");
					else
						order.put("NEW_TERTIPGRUBU", csv.get(10));// CSV den
																	// gelen
																	// değerle
																	// güncellenecek
				else
					order.put("NEW_TERTIPGRUBU", csv.get(5));// tablodaki kaydın
																// değeri
																// korunacak
				if (!StringUtils.isEmpty(csv.get(11)))
					order.put("NEW_KUPUR", csv.get(11));
				else
					order.put("NEW_KUPUR", csv.get(6));
				if (!StringUtils.isEmpty(csv.get(12)))
					order.put("NEW_PARABIRIMI", csv.get(12));
				else
					order.put("NEW_PARABIRIMI", csv.get(7));
				if (!StringUtils.isEmpty(csv.get(13)))
					order.put("OPPOSEDURUMU", csv.get(13));
				else
					order.put("OPPOSEDURUMU", old.getPaymentBanStat());
				if (!StringUtils.isEmpty(csv.get(14)))
					order.put("HAMILMINAMILMI", csv.get(14));
				else
					order.put("HAMILMINAMILMI", old.getNomineeBearer());
				if (!StringUtils.isEmpty(csv.get(15)))
					if (!StringUtils.isEmpty(emptyKeyword) &&
							StringUtils.equals(emptyKeyword, csv.get(15))) // boşa
																			// güncellenecek
						order.put("NEW_TEMETTUKUPONNO", "");
					else
						order.put("NEW_TEMETTUKUPONNO", csv.get(15));// CSV den
																		// gelen
																		// değerle
																		// güncellenecek
				else
					order.put("NEW_TEMETTUKUPONNO", old.getDividentCouponno());// tablodaki
																				// kaydın
																				// değeri
																				// korunacak
				if (!StringUtils.isEmpty(csv.get(16)))
					if (!StringUtils.isEmpty(emptyKeyword) &&
							StringUtils.equals(emptyKeyword, csv.get(16))) // boşa
																			// güncellenecek
						order.put("NEW_RUCHANKUPONNO", "");
					else
						order.put("NEW_RUCHANKUPONNO", csv.get(16));// CSV den
																	// gelen
																	// değerle
																	// güncellenecek
				else
					order.put("NEW_RUCHANKUPONNO", old.getPreemptiveCouponno());// tablodaki
																				// kaydın
																				// değeri
																				// korunacak
				if (!StringUtils.isEmpty(csv.get(17)))
					order.put("IPTALDURUMU", csv.get(17));
				else
					order.put("IPTALDURUMU", old.getCancelStat());
				if (!StringUtils.isEmpty(csv.get(18)))
					order.put("IMHADURUMU", csv.get(18));
				else
					order.put("IMHADURUMU", old.getDestructionStat());
				if (!StringUtils.isEmpty(csv.get(19)))
					order.put("SPKKAYITDURUMU", csv.get(19));
				else
					order.put("SPKKAYITDURUMU", old.getCmbRecStat());
				if (!StringUtils.isEmpty(csv.get(20)))
					order.put("KAYDILESMEDURUMU", csv.get(20));
				else
					order.put("KAYDILESMEDURUMU", old.getDematerializationStat());
				order.put("KIYMETDURUMUACIKLAMA", StringUtils.defaultIfEmpty(old.getPaymentBanStatDesc(), "Açıklama Yok"));
				order.put("NEW_KIYMETDURUMUACIKLAMA", csv.get(21));
				order.put("TEMETTUKUPONNO", old.getDividentCouponno());
				order.put("RUCHANKUPONNO", old.getPreemptiveCouponno());
				if (StringUtils.isNumeric(StringUtils.trim(csv.get(3))))
					serialLast = Integer.parseInt(StringUtils.trim(csv.get(3)));
				if (StringUtils.isNumeric(StringUtils.trim(csv.get(2))))
					serialFirst = Integer.parseInt(StringUtils.trim(csv.get(2)));
				amount = serialLast - serialFirst + 1;

				order.put("ADET", String.valueOf(amount));
				order.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());
				order.put("DENOM_OID", old.getObjid());

				String firstSerial = csv.get(2);
				String lastSerial = csv.get(3);
				String oldFirstSerial = old.getStartSerialno().toString();
				String oldLastSerial = old.getEndSerialno().toString();
				String oppose = csv.get(13);
				String oldOppose = StringUtils.defaultString(old.getPaymentBanStat());

				/** Seri Numaralarının değiştirilmemiş olması gerekir. */
				if ((!StringUtils.isEmpty(firstSerial) || !StringUtils.isEmpty(lastSerial))
						&& (!StringUtils.equals(oldFirstSerial, firstSerial) ||
								!StringUtils.equals(oldLastSerial, lastSerial))) {
					SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow,
							ErrorConstants.H079_errorCode, false);
					continue;
				}

				if ((oldOppose.equals(KSPConstants.IPTAL_DURUM) && oppose.equals(KSPConstants.UYARI_DURUM)) ||
						(oldOppose.equals(KSPConstants.UYARI_DURUM) && oppose.equals(KSPConstants.IPTAL_DURUM))) {
					SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow,
							ErrorConstants.H172_errorCode, false);
					continue;
				}

				if (!oldOppose.equals(KSPConstants.NORMAL_DURUM) &&
						!(oldOppose.equals(KSPConstants.OPPOSE_DURUM)) &&
						(oppose.equals(KSPConstants.OPPOSE_DURUM))) {
					SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow,
							ErrorConstants.H170_errorCode, false);
					continue;
				}

				if ((oldOppose.equals(KSPConstants.OPPOSE_DURUM)))
					if (oppose.equals(KSPConstants.UYARI_DURUM)) {
						SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow,
								ErrorConstants.H171_errorCode, false);
						continue;
					}

				order.setServiceName(MksServiceEnum.SECURITIES_UPDATE_MULTI_DENOMINATION);
				ServiceExecuter.executeInQueue(order, JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE);

			}
		}
		catch (Exception e) {
			if (order != null) {
				SecuritiesUtil.createCSVLog(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), order.getAsString("CSV_ROW"),
						new KSPException(e).getCode(), true);
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
			else
				ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
	}
}