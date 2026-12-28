/**
 * 
 */
package tr.com.mkk.ksp.pon;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;

import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mcopur
 *
 */
@Component(name = MksComponent.Pon)
public class HA24CSV {

	public static final String OP_TYPE_INSERT = "E";
	public static final String OP_TYPE_DELETE = "S";
	
	/**
	 * HA24 Promosyon Talebi Giriş CSV
	 * 
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HA24_NEW_PROMO_REQUEST_CSV)
	public SP processOrder(SP spin) throws KSPException {
		SP outSP = new SP();
		CsvReader csv = null;
		
		try {
			String csvStr = spin.getAsString("CSV");
			csv = CsvReader.parse(csvStr);
			spin.remove("CSV");
			
			SP messageSP = new SP();
			messageSP.putAll(spin, new String[] { 
					KSPConstants.MESSAGE_PARAM_MESSAGE_ID,
					KSPConstants.MESSAGE_PARAM_MESSAGE_OID,
					KSPConstants.MESSAGE_PARAM_SENDER_USER,
					KSPConstants.MESSAGE_PARAM_SENDER_MEMBER_CODE,
					KSPConstants.MESSAGE_PARAM_SENDER_USER_TYPE,
					KSPConstants.MESSAGE_PARAM_TYPE,
					KSPConstants.MESSAGE_PARAM_PURPOSE,
					KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID});

			SP orderSP;
			String csvRow = "";
			String orderIdx = "";
			int index = 0;
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("HA24_PACKAGE_SIZE", "50").getKeyValue());
			List<SP> packagedList = new ArrayList<>();
			while (csv.readRecord()) {
				orderIdx = csv.get(0);
				csvRow = csv.getRawRecord();
				
				orderSP = new SP();
				orderSP.put("ORDER_NO", orderIdx);
				orderSP.put("ORDER_INDEX", orderIdx);
				orderSP.put("PROMO_REF", csv.get(1));
				orderSP.put("PROMO_ISIN", csv.get(2));
				orderSP.put("PROMO_TYPE", csv.get(3));
				orderSP.put("PROMO_UYE", csv.get(4));
				orderSP.put("PROMO_HESAP", csv.get(5));
				orderSP.put("PROMO_SICIL", csv.get(6));
				orderSP.put("PROMO_TALEP", new BigDecimal(csv.get(7)));
				orderSP.put("OP_TYPE", StringUtils.defaultIfEmpty(csv.get(8), OP_TYPE_INSERT));
				orderSP.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
				orderSP.put("FROM_CSV", "true");
				orderSP.put("CSV_ROW", csvRow);
				packagedList.add(index++, orderSP);
			}
			
			if (!packagedList.isEmpty())
				PackageUtil.doPackaging(packagedList, packageSize, messageSP, spin.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID), JMSConstants.WEBLOGIC_JMS_PON_QUEUE, MksServiceEnum.HA24_PACKAGE_PROCESS, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		
		return outSP;
	}
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.HA24_PACKAGE_PROCESS)
	public SP processPackages(SP spIn) throws KSPException {
		SP outSP = new SP();
		String logPrefix = "";
		try {
			String msgIdOid = spIn.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID);
			String packageId = spIn.getAsString("PROCESS_PACKAGE_OID");
			logPrefix = "HA24CSV : processPackages >> MessageId[ " + msgIdOid + " ], PackageId[ " + packageId + " ] >> ";

			List<SP> packageListSP;
			try {
				packageListSP = (List<SP>) PackageUtil.getPackageContent(packageId);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
				outSP.put("PACKAGE_STATUS", KSPConstants.STATUS_CODE_ERROR);
				outSP.put("ERROR_CODE", ErrorConstants.PKG01_errorCode);
				return outSP;
			}

			int totalCount = 0;
			String csvRow = "";
			String orderIndex = "";
			String opType = "";
			for (SP executeSP : packageListSP) {
				executeSP.putAll(spIn);
				csvRow = executeSP.getAsString("CSV_ROW");
				orderIndex = executeSP.getAsString("ORDER_INDEX");
				opType = executeSP.getAsString("OP_TYPE");
				try {
					processRow(executeSP, opType);
					MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIndex, csvRow, null);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " hata aldı, order_index: " + orderIndex + " csv_row: " + csvRow + " >>> Hata: " + e.getMessage());
					MessageDetailUtil.createMessageDetailWithNewTrx(msgIdOid, orderIndex, csvRow, e);
				}

				totalCount++;
			}

			outSP.put("RUN_DETAIL", logPrefix + "İşlenen paket sayısı: [" + packageListSP.size() + "] toplam kayıt sayısı: [" + totalCount + "]");

			MkkLogger.log(MkkLevel.INFO,
					logPrefix + " başarıyla bitti: " + new MKKDateTime(false).toTimeString(":") + " İşlenen paket sayısı: [" + packageListSP.size() + "] toplam kayıt sayısı: [" + totalCount + "]");

		}
		catch (Exception e) {
			outSP.put("RUN_DETAIL", logPrefix + " için işlem hata aldı. Hata : " + e.getMessage());
			ExceptionHandler.throwException(e);
		}
		
		return outSP;
	}
	
	private static void processRow(SP executeSP, String opType) throws KSPException {
		String promoRef    = executeSP.getAsString("PROMO_REF");
		String promoType   = executeSP.getAsString("PROMO_TYPE");
		String promoIsin   = executeSP.getAsString("PROMO_ISIN");
		String promoUye    = executeSP.getAsString("PROMO_UYE");
		String promouHesap = executeSP.getAsString("PROMO_HESAP");
		String promoSicil  = executeSP.getAsString("PROMO_SICIL");

		if (HA24CSV.OP_TYPE_INSERT.equals(opType)) {
			if (StringUtils.isBlank(promoRef) || StringUtils.isBlank(promoType) || StringUtils.isBlank(promoIsin) || StringUtils.isBlank(promoUye) || StringUtils.isBlank(promouHesap)
			        || StringUtils.isBlank(promoSicil) || executeSP.get("PROMO_TALEP").toBigDecimal().compareTo(new BigDecimal(0)) <= 0)
				throw new KSPException(ErrorConstants.HA01_errorCode, "Isin, üye, hesap, sicil, promosyon şekli, talep adedi girilmiş olmalıdır.");

			executeSP.setServiceName(MksServiceEnum.NEW_PROMO_REQUEST);
		}
		else {
			if (StringUtils.isBlank(promoRef) || StringUtils.isBlank(promoType) || StringUtils.isBlank(promoIsin) || StringUtils.isBlank(promoUye) || StringUtils.isBlank(promouHesap)
			        || StringUtils.isBlank(promoSicil))
				throw new KSPException(ErrorConstants.HA67_errorCode, "Isin, üye, hesap, sicil, promosyon şekli girilmiş olmalıdır.");

			executeSP.setServiceName(MksServiceEnum.DELETE_PROMO_REQUEST);
		}

		ServiceExecuter.executeInNewTx(executeSP);
	}
	
}