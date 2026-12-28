package tr.com.mkk.ksp.securities;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.nio.charset.StandardCharsets;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.ftp.FileUtil;
import tr.com.mkk.ksp.common.ftp.FtpParams;
import tr.com.mkk.ksp.common.ftp.FtpUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DibsBulPrice;
import tr.com.mkk.ksp.securities.orm.SecType;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM112 {

	/**
	 * <b>Servis adi: </b>SECURITIES_TM112_BATCH <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM112_BATCH)
	public SP process(SP spIn) throws KSPException {
		SP notifSp = new SP();
		BufferedReader in = null;
		try {
			MkkLogger.log(MkkLevel.INFO, "TM112 Batch started");
			
			notifSp.putAll(spIn);
			
			String fileName = SecuritiesConstants.TM112_FILE_NAME_PREFIX + new MKKDateTime(true).toDateString() + ".csv";
			File file = FtpUtil.getUniqueFileFromFTP(FtpParams.TM112_PATH, fileName, null);
			in = new BufferedReader(new InputStreamReader(new FileInputStream(file), StandardCharsets.UTF_8));
			
			String str = null;
			String processDate = "";
			SP errorNotifSP = new SP();
			int index = 0;

			if ((str = in.readLine()) != null) {
				String[] headerRow = str.split(";");
				processDate = headerRow[0];
			}

			while ((str = in.readLine()) != null) {

				index++;

				MkkLogger.log(MkkLevel.INFO, "TM112 - " + index + ". satiri isleniyor Satir bilgisi : " + str);

				String[] bodyRow = str.split(";");
				String isin = bodyRow[0];

				// ISIN MIC geçerlilik kontrolleri yapılır.
				String isinMicOid = "";
				try {
					isinMicOid = SecuritiesUtil.validateAndGetIsinMicOid(isin, KSPConstants.MICS_XIST, spIn.getAsString("SENDER_TYPE"), spIn.getAsString("TYPE"), spIn.getAsString("PURPOSE"));
				}
				catch (KSPException e) {
					errorNotifSP.put("ISIN", isin);
					errorNotifSP.put("ISLENEN_SATIR", str);
					errorNotifSP.put("INDEX", index);
					errorNotifSP.putAll(spIn);
					SecuritiesUtil.call_NOTIFICATION(errorNotifSP, "0", e.getCode(), e.getMessage());
					continue;
				}

				SP serviceSP = new SP();
				serviceSP.put("PROCESS_DATE", processDate);
				serviceSP.put("ISIN_MIC_OID", isinMicOid);
				serviceSP.put("CURRENCY_CODE", bodyRow[1].equals("TLR") ? "TRY" : bodyRow[1]);
				serviceSP.put("VALOR_DATE", bodyRow[2]);
				serviceSP.put("VKG", bodyRow[3]);
				serviceSP.put("KKG", bodyRow[4]);
				serviceSP.put("ACCRUED_INTEREST", bodyRow[5]);
				serviceSP.put("OPENING_PRICE", bodyRow[6]);
				serviceSP.put("MIN_PRICE", bodyRow[7]);
				serviceSP.put("MAX_PRICE", bodyRow[8]);
				serviceSP.put("CLOSING_PRICE", bodyRow[9]);
				serviceSP.put("WEIGHTED_AVG_PRICE", bodyRow[10]);
				serviceSP.put("WEIGHTED_AVG_EXC_PRICE", bodyRow[11]);
				serviceSP.put("PRE_PROCESS_DATE", bodyRow[12]);
				serviceSP.put("PRE_WEIGHTED_AVG_PRICE", bodyRow[13]);
				serviceSP.put("PRE_CLOSING_PRICE", bodyRow[14]);
				serviceSP.put("OPN_SMP_PRICE", bodyRow[15]);
				serviceSP.put("MIN_SMP_PRICE", bodyRow[16]);
				serviceSP.put("MAX_SMP_PRICE", bodyRow[17]);
				serviceSP.put("CLO_SMP_RETURN", bodyRow[18]);
				serviceSP.put("WEIGHTED_AVG_SMP_RETURN", bodyRow[19]);
				serviceSP.put("CLO_COMP_RETURN", bodyRow[20]);
				serviceSP.put("WEIGHTED_AVG_COMP_RETURN", bodyRow[21]);
				serviceSP.put("CLO_PRICE_CHANGE", bodyRow[22]);
				serviceSP.put("WEIGHTED_AVG_PRICE_CHANGE", bodyRow[23]);
				serviceSP.put("CLO_COMP_INT_CHANGE", bodyRow[24]);
				serviceSP.put("WEIGHTED_AVG_COMP_INT_CHANGE", bodyRow[25]);
				serviceSP.put("NOM_PROCESS_AMOUNT", bodyRow[26]);
				serviceSP.put("PROCESS_VOLUME", bodyRow[27]);
				serviceSP.put("CONTRACT_COUNT", bodyRow[28]);
				serviceSP.put("CUM_NOM_PRO_AMOUNT", bodyRow[29]);
				serviceSP.put("CUM_PROCESS_AMOUNT", bodyRow[30]);

				createOrUpdateDibsBulPrice(serviceSP);
			}
			
			HibernateUtil.getSession().flush();
			
			notifSp.put("DATE", new MKKDateTime(true).toDateString());
			SecuritiesUtil.call_NOTIFICATION(notifSp, "0", ErrorConstants._0000_errorCode, "İşlem başarılı olarak gerçekleştirilmiştir.");

			spIn.put(KSPConstants.JOB_QUERY_SIZE, index);

			FileUtil.deleteFile(file);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			FileUtil.close(in);
		}
		
		return notifSp;
	}

	private static void createOrUpdateDibsBulPrice(SP spIn) throws KSPException {
		try {
			String isinMicOid  = spIn.getAsString("ISIN_MIC_OID");
			String valorDate   = getyyyyMMddFormattedDate(spIn.getAsString("VALOR_DATE"));
			String processDate = getyyyyMMddFormattedDate(spIn.getAsString("PROCESS_DATE"));
			
			DibsBulPrice dbp = getDibsBulPrice(processDate, valorDate, isinMicOid);
			
			dbp.setAccruedInterest(getValueOrNull(spIn.getAsString("ACCRUED_INTEREST")));
			dbp.setCloCompIntChange(getValueOrNull(spIn.getAsString("CLO_COMP_INT_CHANGE")));
			dbp.setCloCompReturn(getValueOrNull(spIn.getAsString("CLO_COMP_RETURN")));
			dbp.setCloPriceChange(getValueOrNull(spIn.getAsString("CLO_PRICE_CHANGE")));
			dbp.setCloSmpReturn(getValueOrNull(spIn.getAsString("CLO_SMP_RETURN")));
			dbp.setContractCount(getValueOrNull(spIn.getAsString("CONTRACT_COUNT")));
			dbp.setCumNomProAmount(getValueOrNull(spIn.getAsString("CUM_NOM_PRO_AMOUNT")));
			dbp.setCumProcessAmount(getValueOrNull(spIn.getAsString("CUM_PROCESS_AMOUNT")));
			dbp.setCurrCodeOid(SecuritiesUtil.getCurrencyOid(spIn.getAsString("CURRENCY_CODE")));
			dbp.setIsinMicOid(spIn.getAsString("ISIN_MIC_OID"));
			dbp.setKkg(getValueOrNull(spIn.getAsString("KKG")));
			dbp.setNomProcessAmount(getValueOrNull(spIn.getAsString("NOM_PROCESS_AMOUNT")));
			if (StringUtils.isNotBlank(spIn.getAsString("PRE_PROCESS_DATE")))
				dbp.setPreProcessDate(MKKDateTimeUtil.parseMKKDateFormattedString(getyyyyMMddFormattedDate(spIn.getAsString("PRE_PROCESS_DATE"))));
		
			dbp.setProcessDate(MKKDateTimeUtil.parseMKKDateFormattedString(processDate));
			dbp.setProcessVolume(getValueOrNull(spIn.getAsString("PROCESS_VOLUME")));
			dbp.setValorDate(MKKDateTimeUtil.parseMKKDateFormattedString(valorDate));
			dbp.setVkg(getValueOrNull(spIn.getAsString("VKG")));
			dbp.setWeightedAvgCompIntChange(getValueOrNull(spIn.getAsString("WEIGHTED_AVG_COMP_INT_CHANGE")));
			dbp.setWeightedAvgCompReturn(getValueOrNull(spIn.getAsString("WEIGHTED_AVG_COMP_RETURN")));
			dbp.setWeightedAvgPriceChange(getValueOrNull(spIn.getAsString("WEIGHTED_AVG_PRICE_CHANGE")));
			dbp.setWeightedAvgSmpReturn(getValueOrNull(spIn.getAsString("WEIGHTED_AVG_SMP_RETURN")));
			
			SecType secType = getSecTypeOfIsinMic(isinMicOid);
			if (secType == null)
				throw new KSPException(ErrorConstants.TM522_errorCode, "Kıymet türü tanımlı olmalıdır.");

			BigDecimal priceFactor = secType.getPriceFactor();
			
			if (secType.getPriceFactor() == null) {
				dbp.setClosingPrice(getValueOrNull(spIn.getAsString("CLOSING_PRICE")));
				dbp.setMaxPrice(getValueOrNull(spIn.getAsString("MAX_PRICE")));
				dbp.setMaxSmpPrice(getValueOrNull(spIn.getAsString("MAX_SMP_PRICE")));
				dbp.setMinSmpPrice(getValueOrNull(spIn.getAsString("MIN_SMP_PRICE")));
				dbp.setMinPrice(getValueOrNull(spIn.getAsString("MIN_PRICE")));
				dbp.setOpeningPrice(getValueOrNull(spIn.getAsString("OPENING_PRICE")));
				dbp.setOpnSmpPrice(getValueOrNull(spIn.getAsString("OPN_SMP_PRICE")));
				dbp.setPreClosingPrice(getValueOrNull(spIn.getAsString("PRE_CLOSING_PRICE")));
				dbp.setPreWeightedAvgPrice(getValueOrNull(spIn.getAsString("PRE_WEIGHTED_AVG_PRICE")));
				dbp.setWeightedAvgExcPrice(getValueOrNull(spIn.getAsString("WEIGHTED_AVG_EXC_PRICE")));
				dbp.setWeightedAvgPrice(getValueOrNull(spIn.getAsString("WEIGHTED_AVG_PRICE")));
			}
			else {
				dbp.setClosingPrice(getValueOrZero(spIn.getAsString("CLOSING_PRICE")).multiply(priceFactor));
				dbp.setMaxPrice(getValueOrZero(spIn.getAsString("MAX_PRICE")).multiply(priceFactor));
				dbp.setMaxSmpPrice(getValueOrZero(spIn.getAsString("MAX_SMP_PRICE")).multiply(priceFactor));
				dbp.setMinSmpPrice(getValueOrZero(spIn.getAsString("MIN_SMP_PRICE")).multiply(priceFactor));
				dbp.setMinPrice(getValueOrZero(spIn.getAsString("MIN_PRICE")).multiply(priceFactor));
				dbp.setOpeningPrice(getValueOrZero(spIn.getAsString("OPENING_PRICE")).multiply(priceFactor));
				dbp.setOpnSmpPrice(getValueOrZero(spIn.getAsString("OPN_SMP_PRICE")).multiply(secType.getPriceFactor()));
				dbp.setPreClosingPrice(getValueOrZero(spIn.getAsString("PRE_CLOSING_PRICE")).multiply(priceFactor));
				dbp.setPreWeightedAvgPrice(getValueOrZero(spIn.getAsString("PRE_WEIGHTED_AVG_PRICE")).multiply(priceFactor));
				dbp.setWeightedAvgExcPrice(getValueOrZero(spIn.getAsString("WEIGHTED_AVG_EXC_PRICE")).multiply(priceFactor));
				dbp.setWeightedAvgPrice(getValueOrZero(spIn.getAsString("WEIGHTED_AVG_PRICE")).multiply(priceFactor));
			}
			
			EntityUtil.saveOrUpdateEntity(dbp);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private static String getyyyyMMddFormattedDate(String date) {
		return date.substring(6, 10) + date.substring(3, 5) + date.substring(0, 2);
	}

	private static BigDecimal getValueOrNull(String value) {
		return StringUtils.isNotBlank(value) ? new BigDecimal(value) : null;
	}

	private static BigDecimal getValueOrZero(String value) {
		return StringUtils.isNotBlank(value) ? new BigDecimal(value) : BigDecimal.ZERO;
	}
	
	@SuppressWarnings("unchecked")
	private static DibsBulPrice getDibsBulPrice(String processDate, String valorDate, String isinMicOid) throws KSPException {
		try {
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select dbp from DibsBulPrice dbp ");
			queryBuilder.append(" where dbp.processDate = to_date(:processDate,'yyyymmdd') ");
			queryBuilder.append("   and dbp.valorDate   = to_date(:valorDate,'yyyymmdd') ");
			queryBuilder.append("   and dbp.isinMicOid  = :isinMicOid");

			Query<DibsBulPrice> query = HibernateUtil.getSession().createQuery(queryBuilder.toString());
			query.setParameter("processDate", processDate);
			query.setParameter("valorDate"  , valorDate);
			query.setParameter("isinMicOid" , isinMicOid);

			List<DibsBulPrice> priceList = query.list();
			if (!priceList.isEmpty())
				return priceList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new DibsBulPrice();
	}
	
	@SuppressWarnings("unchecked")
	private static SecType getSecTypeOfIsinMic(String isinMicOid) throws KSPException {
		try {
			StringBuilder secTypeQueryBuilder = new StringBuilder();
			secTypeQueryBuilder.append("select st from SecType st, IsinsMic im ");
			secTypeQueryBuilder.append(" where im.isin.detClassCode = st.secTypeCode ");
			secTypeQueryBuilder.append("   and im.objid = :isinMicOid ");

			Query<SecType> queryST = HibernateUtil.getSession().createQuery(secTypeQueryBuilder.toString());
			queryST.setParameter("isinMicOid", isinMicOid);
			
			List<SecType> secTypeList = queryST.list();
			if (!secTypeList.isEmpty())
				return secTypeList.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}
}