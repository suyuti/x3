package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ILKSERINO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KUPUR;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PARABIRIMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SONSERINO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIBI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TERTIPGRUBU;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM16KBCSV {

	@MksService(serviceName = MksServiceEnum.SECURITIES_TM16KBCSV_PROCESS_MESSAGE_CSV)
	public void processMessageCSV(SP orderSP) throws KSPException {
		CsvReader csv = null;
		SP order = null;
		int serialFirst = 0;
		int serialLast = 0;
		int amount = 0;
		try {
			String csvString = orderSP.getAsString(PARAM_KEY_CSV);
			csv = CsvReader.parse(csvString);

			if (orderSP.existsKey(PARAM_KEY_CSV))
				orderSP.remove(PARAM_KEY_CSV);

			while (csv.readRecord()) {

				order = new SP();

				String orderDetail = csv.getRawRecord();

				// CSV loglarını tutabilmek için ilgili emrin detayı içeri gönderilir
				order.put(PARAM_KEY_CSV_ROW, orderDetail);

				// Mesaja ilişkin bilgiler
				order.put(SecuritiesConstants.MESSAGE_MESSAGE_ID, orderSP.getAsString(SecuritiesConstants.MESSAGE_MESSAGE_ID));
				order.put(SecuritiesConstants.MESSAGE_MESSAGE_OID, orderSP.getAsString(SecuritiesConstants.MESSAGE_MESSAGE_OID));
				order.put(SecuritiesConstants.MESSAGE_SENDER_MEMBER_CODE, orderSP.getAsString(SecuritiesConstants.MESSAGE_SENDER_MEMBER_CODE));
				order.put(SecuritiesConstants.MESSAGE_TYPE_CODE, orderSP.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
				order.put(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE, orderSP.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE));
				order.put(SecuritiesConstants.MESSAGE_SENDER_USER, orderSP.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER));
				order.put(SecuritiesConstants.MESSAGE_PURPOSE, orderSP.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
				order.put(SecuritiesConstants.MESSAGE_SENDER_REFERENCE, orderSP.getAsString(SecuritiesConstants.MESSAGE_SENDER_REFERENCE));
				order.put(SecuritiesConstants.MSG_CHANNEL, SecuritiesConstants.MSG_CHANNEL_CSV);
				order.put(SecuritiesConstants.MESSAGE_SEQUENCE_NO, csv.getCurrentRecord() + 1);
				order.put(PARAM_KEY_ORDER_INDEX, csv.get(0));

				SP temp = new SP();
				temp.put(PARAM_KEY_TERTIBI, csv.get(4));
				temp.put(PARAM_KEY_TERTIPGRUBU, csv.get(5));
				temp.put(PARAM_KEY_ISIN, csv.get(1));
				temp.put(PARAM_KEY_KUPUR, csv.get(6));
				temp.put(PARAM_KEY_ILKSERINO, csv.get(2));
				temp.put(PARAM_KEY_SONSERINO, csv.get(3));
				temp.put(PARAM_KEY_PARABIRIMI, csv.get(7));
				String csvRow = order.getAsString(PARAM_KEY_CSV_ROW);
				/**
				 * CSV den gelen başlangıç seri no ile bitiş serinosu arasında
				 * denominations tablosunda herhangi bir kayıt var mı kontrolu
				 * yapılıyor. ÖRN: BAŞ.SNO=1000, SON.SNO=1250 olsun buna göre
				 * tabloda [1000,1250) arasında bir kayıt var mı kontrolu
				 * yapılıyor.
				 */
				Denomination old = SecuritiesUtil._getDenominationInfo(temp);
				if (null == old) {
					SecuritiesUtil.createCSVLog(order.getAsString(PARAM_KEY_MESSAGE_OID), order.getAsString(PARAM_KEY_ORDER_INDEX), csvRow,
							ErrorConstants.H008_errorCode, false);
					continue;
				}

				/**
				 * Giriş durumunda küpür bölme kaydı oluşturmak için entries
				 * tablosunda ilgili endseri ve startrseri arasında herhangi bir
				 * kayıt olmamalıdır.
				 */

				/**
				 * TM16 daki servisde giriş durumunda kayıt varmı kontrolunde
				 * gerekli olacak.
				 */
				order.put("OLD_ILKSERINO", old.getStartSerialno());
				order.put("OLD_SONSERINO", old.getEndSerialno());
				order.put("PROCESS_TYPE", "ENTRY");
				order.put(PARAM_KEY_ISIN,     csv.get(1));
				order.put(PARAM_KEY_ILKSERINO, csv.get(2));
				order.put(PARAM_KEY_SONSERINO, csv.get(3));
				order.put(PARAM_KEY_TERTIBI,   csv.get(4));
				order.put(PARAM_KEY_KUPUR,     csv.get(6));
				order.put("HAMILMINAMILMI", StringUtils.trimToEmpty(old.getNomineeBearer()));
				order.put("TEMETTUKUPONNO", StringUtils.trimToEmpty(old.getDividentCouponno() == null ? "" : old.getDividentCouponno().toString()));
				order.put("RUCHANKUPONNO",	StringUtils.trimToEmpty(old.getPreemptiveCouponno() == null ? "" : old.getPreemptiveCouponno().toString()));
				order.put("IPTALDURUMU",    StringUtils.trimToEmpty(old.getCancelStat()));
				order.put("IMHADURUMU",     StringUtils.trimToEmpty(old.getDestructionStat()));
				order.put(PARAM_KEY_TERTIPGRUBU, csv.get(5));
				order.put(PARAM_KEY_PARABIRIMI,  csv.get(7));
				order.put("EKTANIMKODU",      SecuritiesUtil.getDefinedAddDef(StringUtils.trimToEmpty(old.getSecAdditionalDef()), "").getAddDefCode());
				order.put("EKTANIMKODUOID",   StringUtils.trimToEmpty(old.getSecAdditionalDef()));
				order.put("SPKKAYITDURUMU",   StringUtils.trimToEmpty(old.getCmbRecStat()));
				order.put("KAYDILESMEDURUMU", StringUtils.trimToEmpty(old.getDematerializationStat()));
				
				if (StringUtils.isNumeric(StringUtils.trim(csv.get(3))))
					serialLast = Integer.parseInt(StringUtils.trim(csv.get(3)));
				
				if (StringUtils.isNumeric(StringUtils.trim(csv.get(2))))
					serialFirst = Integer.parseInt(StringUtils.trim(csv.get(2)));
				amount = serialLast - serialFirst + 1;

				order.put("ADET", String.valueOf(amount));
				order.put("OPPOSEDURUMU", StringUtils.trimToEmpty(old.getPaymentBanStat()));
				order.put("KIYMETDURUMUACIKLAMA", csv.get(8));
				order.put("RECEIVED_DATE", new MKKDateTime(true).toDateString());

				/** KONTROLLER YAPILIYOR */
				if (serialFirst > serialLast) {
					SecuritiesUtil.createCSVLog(order.getAsString(PARAM_KEY_MESSAGE_OID), order.getAsString(PARAM_KEY_ORDER_INDEX), csvRow,
							ErrorConstants.F062_errorCode, false);
					continue;
				}
				boolean isChange = false;
				if (!SecuritiesUtil._getIsin("", old.getIsin()).getIsin().equals((SecuritiesUtil._getIsin(order.getAsString(PARAM_KEY_ISIN), "").getIsin()))) 
					isChange = true;
				
				if (!StringUtils.equals(StringUtils.defaultString(old.getSeriesGroup()), order.getAsString(PARAM_KEY_TERTIPGRUBU))) 
					isChange = true;
				
				if (!StringUtils.equals(StringUtils.defaultString(old.getSeries()), order.getAsString(PARAM_KEY_TERTIBI))) 
					isChange = true;
				
				if (!order.getAsString(PARAM_KEY_KUPUR).equals(old.getKupur().toString())) 
					isChange = true;
				
				if (isChange) {
					SecuritiesUtil.createCSVLog(order.getAsString(PARAM_KEY_MESSAGE_OID), order.getAsString(PARAM_KEY_ORDER_INDEX), csvRow,
							ErrorConstants.H078_errorCode, false);
					continue;
				}
				String firstSerial = csv.get(2);
				String lastSerial = csv.get(3);
				if (firstSerial.equals(old.getStartSerialno().toString()) && lastSerial.equals(old.getEndSerialno().toString())) {
					SecuritiesUtil.createCSVLog(order.getAsString(PARAM_KEY_MESSAGE_OID), order.getAsString(PARAM_KEY_ORDER_INDEX), csvRow,
							ErrorConstants.H173_errorCode, false);
					continue;
				}

				order.setServiceName(MksServiceEnum.SECURITIES_UPDATE_DENOMINATION);
				ServiceExecuter.execute(order);

			}
		}
		catch (Exception e) {
			if (order != null) {
				SecuritiesUtil.createCSVLog(order.getAsString(PARAM_KEY_MESSAGE_OID), order.getAsString(PARAM_KEY_ORDER_INDEX), order.getAsString(PARAM_KEY_CSV_ROW),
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