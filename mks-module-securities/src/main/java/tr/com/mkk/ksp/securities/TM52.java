package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BATCH_RUN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OPERATOR_PRICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PRICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EXCH_PRICE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_PRICE_DATE;

import java.math.BigDecimal;
import java.util.Collections;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.PackageUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.ExchangeRate;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DistressSecurityPrice;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecurityPrice;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM52 {

	private static String arrow = " ] >> ";
	/**
	 * Msg_Function: XB_SERVICE_SECURITIES_TM52_PROCESS
	 * 
	 * TM52 Kıymet Haciz Fiyatları
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_SECURITIES_TM52_PROCESS)
	public SP process(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			String logPrefix = "TM52_Batch (Kıymet Haciz Fiyat Hesaplama) : process  >> ";

			Session session = HibernateUtil.getSession();

			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(SecuritiesConstants.GENERAL_PARAM_TM52_PACKAGE_SIZE, "100").getKeyValue());
			
			String priceDate = new MKKDateTime(true).toDateString();
			if (spIn.existsKey(PARAM_KEY_OPERATOR_PRICE_DATE))
				priceDate = spIn.getAsString(PARAM_KEY_OPERATOR_PRICE_DATE);

			// For packaging
			SP optinalSP = new SP();
			optinalSP.put(PARAM_KEY_PRICE_DATE, priceDate);
			optinalSP.put(PARAM_KEY_MESSAGE_OID, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			if (spIn.existsKey(PARAM_KEY_BATCH_RUN_OID)) {
				optinalSP.put(PARAM_KEY_BATCH_RUN_OID, spIn.getAsString(PARAM_KEY_BATCH_RUN_OID));
				optinalSP.put(PARAM_KEY_MESSAGE_ID, spIn.getAsString(PARAM_KEY_MESSAGE_ID));
			}

			Query<String> isinsMicQuery = session.createSQLQuery("select objid from isins_mics where record_status = 'A'");
			List<String> isinsMicList = isinsMicQuery.list();

			MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Paketleme islemi basliyor. Toplam kayit sayisi :" + isinsMicList.size()));

			spIn.put(KSPConstants.JOB_QUERY_SIZE, isinsMicList.size());

			PackageUtil.doPackaging(isinsMicList,
			        packageSize,
			        optinalSP,
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID),
			        JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE,
			        MksServiceEnum.SERVICE_SECURITIES_TM52_PROCESS_PACKAGE,
			        true);

			MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Tamamlandi."));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	/**
	 * Msg_Function: XB_SERVICE_SECURITIES_TM52_PROCESS_SEC_PRICE
	 * 
	 * TM52 Kıymet Fiyatları
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_SECURITIES_TM52_PROCESS_SEC_PRICE, queueName = "SECURITIES_QUEUE")
	public SP processSecPrice(SP spIn) throws KSPException {
		SP spout = new SP();
		
		try {		
			int packageSize = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode(SecuritiesConstants.GENERAL_PARAM_TM52_SEC_PRICE_PACKAGE_SIZE, "100").getKeyValue());

			String priceDate = new MKKDateTime(true).toDateString();
			if (spIn.existsKey(PARAM_KEY_OPERATOR_PRICE_DATE))
				priceDate = spIn.getAsString(PARAM_KEY_OPERATOR_PRICE_DATE);

			String logPrefix = "TM52_Batch (Kıymet Fiyat Hesaplama) : processSecPrice >> ";
			
			SP optinalSP = new SP();
			optinalSP.put(PARAM_KEY_PRICE_DATE, priceDate);
			optinalSP.put(PARAM_KEY_MESSAGE_OID, spIn.getAsString(PARAM_KEY_MESSAGE_OID));
			if (spIn.existsKey(PARAM_KEY_BATCH_RUN_OID)) {
				optinalSP.put(PARAM_KEY_BATCH_RUN_OID, spIn.getAsString(PARAM_KEY_BATCH_RUN_OID));
				optinalSP.put(PARAM_KEY_MESSAGE_ID, spIn.getAsString(PARAM_KEY_MESSAGE_ID));
			}			
			
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilderObjid = new StringBuilder();
			queryBuilderObjid.append("  select                           ");
			queryBuilderObjid.append("          isinsMic.objid           ");
			queryBuilderObjid.append("    from                           ");
			queryBuilderObjid.append("          IsinsMic isinsMic        ");
			queryBuilderObjid.append("   where                           ");
			queryBuilderObjid.append("          isinsMic.objid           ");
			queryBuilderObjid.append("  not in                           ");
			queryBuilderObjid.append("       (                           ");
			queryBuilderObjid.append("  select                           ");
			queryBuilderObjid.append("          secPrice.isinMicOid      ");
			queryBuilderObjid.append("    from                           ");
			queryBuilderObjid.append("          SecurityPrice secPrice   ");
			queryBuilderObjid.append("   where                           ");
			queryBuilderObjid.append("          secPrice.exchPriceDate = to_date(:exchPriceDate,'YYYYMMDD')    ");
			queryBuilderObjid.append("          )                        ");
			queryBuilderObjid.append("     and                           ");
			queryBuilderObjid.append("           isinsMic.secStat = :secStat ");
			Query<String> query = session.createQuery(queryBuilderObjid.toString());
			query.setParameter(QUERY_PARAM_EXCH_PRICE_DATE, priceDate);
			query.setParameter("secStat", KSPConstants.EVET);
			List<String> isinsMicList = query.list();

			MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Paketleme islemi aktif Isinlar için basliyor. Toplam kayit sayisi :" + isinsMicList.size()));
			
			// For isinsMicList packaging			
			PackageUtil.doPackaging(isinsMicList,
			        packageSize,
			        optinalSP,
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID),
			        JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE,
			        MksServiceEnum.SERVICE_SECURITIES_TM52_PROCESS_SEC_PRICE_PACKAGE,
			        true);
			
			MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Paketleme islemi aktif Isinlar için tamamlandi."));

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select im.objid from IsinsMic im, SecType st, SecClasses sc ");
			queryBuilder.append(" where im.isin.detClassCode = st.secTypeCode ");
			queryBuilder.append(" 	and st.secClassCodeOid = sc.objid ");
			queryBuilder.append(" 	and im.objid not in (select secPrice.isinMicOid from SecurityPrice secPrice where secPrice.exchPriceDate = to_date(:exchPriceDate,'YYYYMMDD')) ");
			queryBuilder.append(" 	and sc.secClassCode = :secClassCode ");
			queryBuilder.append(" 	and im.secStat = :secStat ");			
			Query<String> forDipsQuery = session.createQuery(queryBuilder.toString());	
			forDipsQuery.setParameter(QUERY_PARAM_EXCH_PRICE_DATE, priceDate);
			forDipsQuery.setParameter("secClassCode", KSPConstants.SECURITY_CLASS_CODE_DIBS);
			forDipsQuery.setParameter("secStat", KSPConstants.PASIF);
			List<String> isinsDipsMicList = forDipsQuery.list();

			MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Paketleme islemi pasif DIBS Isinlari için basliyor. Toplam kayit sayisi :" + isinsDipsMicList.size()));
			
			// For isinsDipsMicList packaging
			
			PackageUtil.doPackaging(isinsDipsMicList,
			        packageSize,
			        optinalSP,
			        spIn.getAsString(KSPConstants.MESSAGE_PARAM_MSG_FUNCTION_OID),
			        JMSConstants.WEBLOGIC_JMS_SECURITIES_QUEUE,
			        MksServiceEnum.SERVICE_SECURITIES_TM52_PROCESS_SEC_PRICE_PACKAGE,
			        true);
			
			MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Paketleme islemi pasif DIBS Isinlari için tamamlandi."));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_SECURITIES_TM52_PROCESS_PACKAGE)
	public SP processPackage(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			List<String> packageListSP;
			int totalCount = 0;

			String priceDate = spIn.getAsString(PARAM_KEY_PRICE_DATE);
			String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String packageOid = spIn.getAsString("PROCESS_PACKAGE_OID");

			String logPrefix = "TM52_Batch : processPackage >> MessageOid [  " + messageOid + " ] PackageId[ " + packageOid + arrow;
	
			packageListSP = getPackageContent(packageOid,messageOid ); 		

			SP executeSP;
			for (String isinsMicOid : packageListSP) {
				executeSP = new SP();
				executeSP.setServiceName(MksServiceEnum.MKK_TM52_SET_DISTRESS_PRICE);
				executeSP.put(PARAM_KEY_ISIN_MIC_OID, isinsMicOid);
				executeSP.put(PARAM_KEY_PRICE_DATE, priceDate);
				executeSP.put(PARAM_KEY_MESSAGE_OID, messageOid);

				try {
					ServiceExecuter.executeInNewTx(executeSP);
					totalCount++;
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " hata aldi. isinsMicOid [ " + isinsMicOid + " ]\n Hata: ", e);
				}
			}

			spout.put("RUN_DETAIL", "Başarı oranı : " + totalCount + " / " + packageListSP.size());

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Islenen paket sayisi: [" + packageListSP.size() + "] toplam kayit sayisi: [" + totalCount + "] basariyla bitti.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@SuppressWarnings("unchecked")
	public List<String> getPackageContent(String packageOid, String messageOid) throws KSPException{
		String logPrefix = "TM52_Batch : processPackage >> MessageOid [ " + messageOid + " ] PackageId[ " + packageOid + arrow;

		try {
			return (List<String>) PackageUtil.getPackageContent(packageOid);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, logPrefix + " : paket verisi alinamadi !!", e);
			ExceptionHandler.throwException(e);
		}
		return Collections.emptyList();

	}
	
	@MksService(serviceName = MksServiceEnum.SERVICE_SECURITIES_TM52_PROCESS_SEC_PRICE_PACKAGE)
	public SP processSecPricePackage(SP spIn) throws KSPException {
		SP spout = new SP();
		try {
			List<String> packageListSP;
			int totalCount = 0;

			String priceDate = spIn.getAsString(PARAM_KEY_PRICE_DATE);
			String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String packageOid = spIn.getAsString("PROCESS_PACKAGE_OID");

			String logPrefix = "TM52_Batch : processPackage >> MessageOid [ " + messageOid + " ] PackageId[ " + packageOid + arrow;

			packageListSP = getPackageContent(packageOid, messageOid);

			SP executeSP;
			for (String isinsMicOid : packageListSP) {
				executeSP = new SP();
				executeSP.setServiceName(MksServiceEnum.SERVICE_SECURITIES_INSERT_SEC_PRICE);
				executeSP.put(PARAM_KEY_ISIN_MIC_OID, isinsMicOid);
				executeSP.put(PARAM_KEY_PRICE_DATE, priceDate);
				executeSP.put(PARAM_KEY_MESSAGE_OID, messageOid);

				try {
					ServiceExecuter.executeInNewTx(executeSP);
					totalCount++;
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.WARN, logPrefix + " hata aldi. isinsMicOid [ " + isinsMicOid + " ]\n Hata: ", e);
				}
			}

			spout.put("RUN_DETAIL", "Başarı oranı : " + totalCount + " / " + packageListSP.size());

			MkkLogger.log(MkkLevel.INFO, logPrefix + "Islenen paket sayisi: [" + packageListSP.size() + "] toplam kayit sayisi: [" + totalCount + "] basariyla bitti.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	@MksService(serviceName = MksServiceEnum.MKK_TM52_SET_DISTRESS_PRICE)
	public SP setPrice(SP spin) throws KSPException {
		String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
		String priceDate = spin.getAsString(PARAM_KEY_PRICE_DATE);
		String logPrefix = "setPrice [ " + isinMicOid + arrow;
		
		try {
			Session session = HibernateUtil.getSession();

			DistressSecurityPrice dsprice = getDistressSecPrice(isinMicOid, priceDate);
			if (dsprice != null) {
				dsprice.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(dsprice);
				session.flush();
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Güncel kayıt silindi."));
			}

			// güncel tarih için kapanış fiyatı varsa
			SecurityPrice securityPrice = getSecPrice(isinMicOid, priceDate, true);
			if (securityPrice != null) {
				String distressSecurityPriceOid = createDistressSecurityPrice(securityPrice, priceDate, spin.getAsString(PARAM_KEY_MESSAGE_OID));

				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Güncel kapanis fiyati ile Haciz Fiyatı Yaratıldı. "
				        + "SecurityPriceOid[ " + securityPrice.getObjid() + " ], DistressSecurityPriceOid [ " + distressSecurityPriceOid + " ]"));
			}
			else {
				insertDistressSecPrice(isinMicOid, priceDate, spin.getAsString(PARAM_KEY_MESSAGE_OID));

				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Güncel kapanis fiyati bulunamadi, yeni olusturuldu"));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * Verilen ISIN için PRICE_DATE ten bir önceki fiyat bilgisini bulur ve bulunan bilgilerle PRICE_DATE tarihli fiyat oluşturur.
	 * 
	 * @param spin ISIN, PRICE_DATE
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_SECURITIES_INSERT_SEC_PRICE)
	public SP insertSecPrice(SP spin) throws KSPException {
		
		try {			


			String isinMicOid = spin.getAsString(PARAM_KEY_ISIN_MIC_OID);
			String priceDate = spin.getAsString(PARAM_KEY_PRICE_DATE);

			String logPrefix = "insertSecPrice [ " + isinMicOid + arrow;

			SP secCassSP = SecuritiesUtil.getSecClassCodeOidByIsinMicOid(new SP().put(PARAM_KEY_ISIN_MIC_OID, isinMicOid));
			String secClassCode = "";
			if (secCassSP.existsAndNotBlank("SEC_CLASS_CODE"))
				secClassCode = secCassSP.getAsString("SEC_CLASS_CODE");
			else
				MkkLogger.log(MkkLevel.WARN, logPrefix.concat("SEC_CLASS_CODE bilgisi bulunamadi !"));

			boolean isRecordFoundForDibs = false;
			Session session = HibernateUtil.getSession();
			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				Query<BigDecimal> queryDibsTcmbPrices = session.createQuery("select dtp.price from DibsTcmbPrice dtp where dtp.isinMicOid =:isinMicOid and dtp.priceDate = to_date(:priceDate, 'YYYYMMDD')");
				queryDibsTcmbPrices.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
				queryDibsTcmbPrices.setParameter(QUERY_PARAM_PRICE_DATE, priceDate);
				queryDibsTcmbPrices.setMaxResults(1);
				List<BigDecimal> listDtp = queryDibsTcmbPrices.list();
				if (!listDtp.isEmpty()) {
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("1. Blok (DibsTcmbPrice de kayit bulundu)"));

					isRecordFoundForDibs = true;
					BigDecimal amount = listDtp.get(0);

					SecurityPrice secPrice = new SecurityPrice();
					secPrice.setExchPriceDate(priceDate);
					secPrice.setIsinMicOid(isinMicOid);
					secPrice.setClosingPriceS2(amount);
					secPrice.setWeightedAvgPrice(amount);
					secPrice.setDailyAvgPrice(amount);
					secPrice.setCurrCode(new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY).getObjid());
					secPrice.setSourceType(KSPConstants.SEC_PRICE_SOURCE_TCMB);

					session.save(secPrice);
					session.flush();
				}
				else {
					StringBuilder queryDibsBulPricesBuilder = new StringBuilder();
					queryDibsBulPricesBuilder.append("   select                              ");
					queryDibsBulPricesBuilder.append("            dbp.weightedAvgPrice,      ");
					queryDibsBulPricesBuilder.append("            dbp.closingPrice,          ");
					queryDibsBulPricesBuilder.append("            dbp.currCodeOid,           ");
					queryDibsBulPricesBuilder.append("            dbp.weightedAvgExcPrice    ");
					queryDibsBulPricesBuilder.append("     from                              ");
					queryDibsBulPricesBuilder.append("            DibsBulPrice dbp           ");
					queryDibsBulPricesBuilder.append("    where                              ");
					queryDibsBulPricesBuilder.append("            dbp.isinMicOid =:isinMicOid                     ");
					queryDibsBulPricesBuilder.append("      and                              ");
					queryDibsBulPricesBuilder.append("            dbp.valorDate = to_date(:priceDate, 'YYYYMMDD') ");
					Query<Object[]> queryDibsBulPrices = session.createQuery(queryDibsBulPricesBuilder.toString());
					queryDibsBulPrices.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
					queryDibsBulPrices.setParameter(QUERY_PARAM_PRICE_DATE, priceDate);
					queryDibsBulPrices.setMaxResults(1);
					List<Object[]> listDbp = queryDibsBulPrices.list();

					if (!listDbp.isEmpty()) {
						MkkLogger.log(MkkLevel.INFO, logPrefix.concat("2. Blok (DibsBulPrice de kayit bulundu)"));

						isRecordFoundForDibs = true;
						Object outputDbp[] = listDbp.get(0);

						SecurityPrice secPrice = new SecurityPrice();
						secPrice.setExchPriceDate(priceDate);
						secPrice.setIsinMicOid(isinMicOid);
						secPrice.setClosingPriceS2(new BigDecimal(outputDbp[1].toString()));
						secPrice.setWeightedAvgPrice(new BigDecimal(outputDbp[0].toString()));
						secPrice.setDailyAvgPrice(new BigDecimal(outputDbp[3].toString()));
						secPrice.setCurrCode(outputDbp[2].toString());
						secPrice.setSourceType(KSPConstants.SEC_PRICE_SOURCE_BULTEN);

						session.save(secPrice);
						session.flush();
					}
				}
			}

			// disb değil ise ve dibs olduğu durumda dibs için kayıt yoksa
			if (!isRecordFoundForDibs) {
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("   select                                                             ");
				queryBuilder.append("             secPrice                                                 ");
				queryBuilder.append("     from                                                             ");
				queryBuilder.append("             SecurityPrice secPrice                                   ");
				queryBuilder.append("    where                                                             ");
				queryBuilder.append("             secPrice.isinMicOid =:isinMicOid                         ");
				queryBuilder.append("      and                                                             ");
				queryBuilder.append("             secPrice.exchPriceDate < to_date(:priceDate, 'YYYYMMDD') ");
				queryBuilder.append(" order by                                                             ");
				queryBuilder.append("             secPrice.exchPriceDate                                   ");
				queryBuilder.append("     desc                                                             ");
				Query<SecurityPrice> query = session.createQuery(queryBuilder.toString());
				query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
				query.setParameter(QUERY_PARAM_PRICE_DATE, priceDate);
				query.setMaxResults(1);
				List<SecurityPrice> listOldSecPrice = query.list();
				if (!listOldSecPrice.isEmpty()) {
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("3. Blok (Dibs kaydi bulunamadi)"));
					SecurityPrice oldSecPrice = listOldSecPrice.get(0);
					SecurityPrice secPrice = new SecurityPrice();
					secPrice.setExchPriceDate(priceDate);
					secPrice.setIsinMicOid(isinMicOid);
					secPrice.setClosingPriceS1(oldSecPrice.getClosingPriceS1());
					secPrice.setClosingPriceS2(oldSecPrice.getClosingPriceS2());
					secPrice.setCurrCode(oldSecPrice.getCurrCode());
					secPrice.setWeightedAvgPrice(oldSecPrice.getWeightedAvgPrice());
					secPrice.setDailyAvgPrice(oldSecPrice.getDailyAvgPrice());
					if (oldSecPrice.getOriginalDate() == null)
						secPrice.setOriginalDate(oldSecPrice.getExchPriceDate());
					else
						secPrice.setOriginalDate(oldSecPrice.getOriginalDate());

					secPrice.setSourceType(oldSecPrice.getSourceType());
					session.save(secPrice);
					session.flush();
				}
			}

			if (isSecOpStateExists(isinMicOid)) {
				/**
				 * Kıymet Fiyatları (security_prices) tablosundaki kıymetlerden Kıymet İşlem Durum tablosundaki "Hukuki durumu TS veya IF, record_status=A, op_stat=ON"
				 * 
				 * durumunda olan kayıtların güncel tarih için fiyat bilgisi=0 olarak güncellenir.
				 */
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("SEC_OP_STATES tablosunda kayit mevcut"));
				StringBuilder queryLegalStateControl1Builder = new StringBuilder();
				queryLegalStateControl1Builder.append("    select                                    ");
				queryLegalStateControl1Builder.append("              sp                              ");
				queryLegalStateControl1Builder.append("      from                                    ");
				queryLegalStateControl1Builder.append("              SecurityPrice sp,               ");
				queryLegalStateControl1Builder.append("              SecOpState sos                  ");
				queryLegalStateControl1Builder.append("     where                                    ");
				queryLegalStateControl1Builder.append("              sp.isinMicOid=sos.isinMicOid    ");
				queryLegalStateControl1Builder.append("       and    sos.legalState in ('T','I')     ");
				queryLegalStateControl1Builder.append("       and   sos.opStat = 'ON'                ");
				queryLegalStateControl1Builder.append("       and                                    ");
				queryLegalStateControl1Builder.append("              sp.exchPriceDate = to_date(:exchPriceDate,'YYYYMMDD')  ");
				queryLegalStateControl1Builder.append("       and    sp.isinMicOid =:isinMicOid      ");
				
				Query<SecurityPrice> queryLegalStateControl1 = session.createQuery(queryLegalStateControl1Builder.toString());
				queryLegalStateControl1.setParameter(QUERY_PARAM_EXCH_PRICE_DATE, priceDate);
				queryLegalStateControl1.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
				
				List<SecurityPrice> queryLegalStateControl1List = queryLegalStateControl1.list();

				for(SecurityPrice securityPrice : queryLegalStateControl1List) {
					securityPrice.setWeightedAvgPrice(new BigDecimal(0));
					securityPrice.setClosingPriceS2(new BigDecimal(0));
					securityPrice.setDailyAvgPrice(new BigDecimal(0));
					EntityUtil.saveOrUpdateEntity(securityPrice);
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Hukuki Durum TS veya IF olanlar " + securityPrice.getIsinMicOid()));

				}
				/**
				 * Kıymet Fiyatları (security_prices) tablosundaki kıymetlerden Kıymet İşlem Durum tablosundaki "Hukuki durumu TS veya IF, record_status=A, op_stat=ON" durumunda ol ma yan kıymetlerin,
				 * güncel tarih için fiyat bilgileri (fiyat:Ağılıklı işlem fiyatı) kontrol edilir. Fiyat bilgisi=0 olan kayıtların bir önceki tanımlı fiyatları (sıfırdan farklı ilk fiyatları) alınır.
				 */
				
				StringBuilder queryLegalStateControl2Builder = new StringBuilder();
				queryLegalStateControl2Builder.append("    select                                                       ");
				queryLegalStateControl2Builder.append("             sp                                                  ");
				queryLegalStateControl2Builder.append("      from                                                       ");
				queryLegalStateControl2Builder.append("             SecurityPrice sp                                    ");
				queryLegalStateControl2Builder.append("     where                                                       ");
				queryLegalStateControl2Builder.append("             sp.isinMicOid                                       ");
				queryLegalStateControl2Builder.append("    not in                                                       ");
				queryLegalStateControl2Builder.append("         (                                                       ");
				queryLegalStateControl2Builder.append("    select                                                       ");
				queryLegalStateControl2Builder.append("             sos.isinMicOid                                      ");
				queryLegalStateControl2Builder.append("      from                                                       ");
				queryLegalStateControl2Builder.append("             SecOpState sos                                      ");
				queryLegalStateControl2Builder.append("     where                                                       ");
				queryLegalStateControl2Builder.append("             (sos.legalState in ('T','I')) and sos.opStat = 'ON' ");
				queryLegalStateControl2Builder.append("         )                                                       ");
				queryLegalStateControl2Builder.append("       and  sp.exchPriceDate = to_date(:exchPriceDate,'YYYYMMDD')");
				queryLegalStateControl2Builder.append("       and  sp.isinMicOid =:isinMicOid                           ");
				
				Query<SecurityPrice> queryLegalStateControl2 = session.createQuery(queryLegalStateControl2Builder.toString());
				queryLegalStateControl2.setParameter(QUERY_PARAM_EXCH_PRICE_DATE, priceDate);
				queryLegalStateControl2.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);				

				List<SecurityPrice> securityPriceList = queryLegalStateControl2.list();
				SecurityPrice nonzeroPrice;
				
				for(SecurityPrice securityPrice : securityPriceList) {
					nonzeroPrice = getNonZeroSecPriceExist(securityPrice.getIsinMicOid(), priceDate);
					if (null != nonzeroPrice) {
						securityPrice.setWeightedAvgPrice(null != nonzeroPrice.getWeightedAvgPrice() ? nonzeroPrice.getWeightedAvgPrice() : new BigDecimal(0));
						securityPrice.setClosingPriceS2(null != nonzeroPrice.getClosingPriceS2() ? nonzeroPrice.getClosingPriceS2() : new BigDecimal(0));
						securityPrice.setDailyAvgPrice(null != nonzeroPrice.getDailyAvgPrice() ? nonzeroPrice.getDailyAvgPrice() : new BigDecimal(0));
						EntityUtil.saveOrUpdateEntity(securityPrice);
						MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Hukuki Durum TS veya IF olmayanlar " + securityPrice.getIsinMicOid()));
					}
				}

				session.flush();
			}
			else {
				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("SEC_OP_STATES tablosunda kayit bulunamadi."));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	private static DistressSecurityPrice getDistressSecPrice(String isinMicOid, String priceDate) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String queryStr = "select secPrice from DistressSecurityPrice secPrice where secPrice.isinMicOid =:isinMicOid and secPrice.exchPriceDate =to_date(:exchPriceDate,'YYYYMMDD') ";
			Query<DistressSecurityPrice> query = session.createQuery(queryStr);

			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_EXCH_PRICE_DATE, priceDate);
			
			List<DistressSecurityPrice> listDistressSecurityPrice = query.list();
			
			if (!listDistressSecurityPrice.isEmpty())
				return listDistressSecurityPrice.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	private static SecurityPrice getSecPrice(String isinMicOid, String priceDate, boolean isPositive) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String queryStr = "select secPrice from SecurityPrice secPrice where secPrice.isinMicOid =:isinMicOid and secPrice.exchPriceDate =to_date(:exchPriceDate,'YYYYMMDD') ";
			if (isPositive)
				queryStr += "and secPrice.closingPriceS2 > 0";
			Query<SecurityPrice> query = session.createQuery(queryStr);

			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_EXCH_PRICE_DATE, priceDate);
			
			List<SecurityPrice> listSecurityPrice = query.list();

			if (!listSecurityPrice.isEmpty())
				return listSecurityPrice.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}

	@SuppressWarnings("unchecked")
	private static SecurityPrice getNonZeroSecPriceExist(String isinMicOid, String priceDate) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryStrBuilder = new StringBuilder();
			queryStrBuilder.append("    select                                                                ");
			queryStrBuilder.append("             secPrice                                                     ");
			queryStrBuilder.append("      from                                                                ");
			queryStrBuilder.append("             SecurityPrice secPrice                                       ");
			queryStrBuilder.append("     where                                                                ");
			queryStrBuilder.append("             secPrice.isinMicOid =:isinMicOid                             ");
			queryStrBuilder.append("       and   secPrice.exchPriceDate <=to_date(:exchPriceDate,'YYYYMMDD')  ");
			queryStrBuilder.append("       and   secPrice.closingPriceS2 > 0                                  ");
			queryStrBuilder.append("       and   secPrice.closingPriceS2 is not null                          ");
			queryStrBuilder.append("  order by   secPrice.exchPriceDate desc                                  ");
			
			Query<SecurityPrice> query = session.createQuery(queryStrBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_EXCH_PRICE_DATE, priceDate);
			query.setMaxResults(1);
			query.setReadOnly(true);
			
			List<SecurityPrice> listSecurityPrice = query.list();
			if (!listSecurityPrice.isEmpty())
				return listSecurityPrice.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	@SuppressWarnings("unchecked")
	private static void insertDistressSecPrice(String isinMicOid, String priceDate, String msgIdOid) throws KSPException {

		try {
			String logPrefix = "insertDistressSecPrice [ " + isinMicOid + arrow;

			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("    select                                                              ");
			queryBuilder.append("             secPrice                                                   ");
			queryBuilder.append("      from                                                              ");
			queryBuilder.append("             SecurityPrice secPrice                                     ");
			queryBuilder.append("     where                                                              ");
			queryBuilder.append("             secPrice.isinMicOid =:isinMicOid                           ");
			queryBuilder.append("       and   secPrice.exchPriceDate < to_date(:priceDate, 'YYYYMMDD')   ");
			queryBuilder.append("       and   secPrice.closingPriceS2 > 0                                ");
			queryBuilder.append("  order by   secPrice.exchPriceDate desc                                ");
			
			Query<SecurityPrice> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_PRICE_DATE, priceDate);
			query.setMaxResults(1);
			
			SecurityPrice securityPrice = null;
			List<SecurityPrice> listSecurityPrice = query.list();
			if(!listSecurityPrice.isEmpty())
				securityPrice = listSecurityPrice.get(0);
				
			IsinsMic isinsMic = SecuritiesUtil._getDefinedIsinMicByOid(isinMicOid);

			Currency currencyTRY = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY);

			if (isinsMic.getState().equals(SecuritiesConstants.STATE_KOD_DISI)) {
				DistressSecurityPrice distressSecurityPrice = new DistressSecurityPrice();
				distressSecurityPrice.setIsinMicOid(isinMicOid);
				distressSecurityPrice.setCurrCode(currencyTRY.getObjid());
				distressSecurityPrice.setExchPriceDate(priceDate);
				if (securityPrice != null) {
					if (securityPrice.getOriginalDate() == null)
						distressSecurityPrice.setOriginalDate(securityPrice.getExchPriceDate());
					else
						distressSecurityPrice.setOriginalDate(securityPrice.getOriginalDate());

					if (securityPrice.getClosingPriceS2().compareTo(new BigDecimal(1)) == 1)
						distressSecurityPrice.setDistressPrice(new BigDecimal(1));
					else
						distressSecurityPrice.setDistressPrice(securityPrice.getClosingPriceS2());
				}
				else {
					distressSecurityPrice.setDistressPrice(new BigDecimal(0));
				}

				distressSecurityPrice.setMsgIdOid(msgIdOid);
				session.save(distressSecurityPrice);
				session.flush();

				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Kot Dışı Kıymet için Haciz Fiyatı yaratıldı. Objid:" + distressSecurityPrice.getObjid()));
			}
			else {
				DistressSecurityPrice dsp = new DistressSecurityPrice();
				dsp.setIsinMicOid(isinMicOid);
				dsp.setCurrCode(currencyTRY.getObjid());
				dsp.setExchPriceDate(priceDate);
				if (securityPrice != null) {
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Geçmiş Tarihli Fiyat Bulundu."));

					if (securityPrice.getOriginalDate() == null)
						dsp.setOriginalDate(securityPrice.getExchPriceDate());
					else
						dsp.setOriginalDate(securityPrice.getOriginalDate());

					dsp.setDistressPrice(securityPrice.getClosingPriceS2());
				}
				else {
					MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Geçmiş Tarihli Fiyat Bulunamadi."));

					if (isinsMic.getGroupCode() != null) {
						if (isinsMic.getGroupCode().equals(KSPConstants.TAKAS_GRUP_KODU_MAKBUZ) || isinsMic.getGroupCode().equals(KSPConstants.TAKAS_GRUP_KODU_YENI)) {
							MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Grup Kodu Makbuz veya Yeni."));

							SP isinmic = new SP();
							isinmic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
							isinmic.put("EXCH_CODE", isinsMic.getExchCode());
							isinmic.put("TAKAS_GRUP_CODE", KSPConstants.TAKAS_GRUP_KODU_ESKI);
							isinmic = ServiceExecuter.execute(isinmic);

							if (!isinmic.existsKey(PARAM_KEY_ISIN_MIC_OID)) {
								MkkLogger.log(MkkLevel.INFO, "TM52LOG:Eski Grup Kodlu Kıymet Bulunamadı.");

								Query<String> queryIsin = session.createQuery("select im.objid from IsinsMic im where im.isin.mbrIdOid = :mbrIdOid and im.groupCode = :groupCode ");
								queryIsin.setParameter("mbrIdOid", isinsMic.getIsin().getMbrIdOid());
								queryIsin.setParameter("groupCode", KSPConstants.TAKAS_GRUP_KODU_ESKI);
								queryIsin.setMaxResults(1);
								List<String> ls = queryIsin.list();
								if (!ls.isEmpty()) {
									MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Üyeye ait Eski grup kodlu Kıymet Bulundu."));

									StringBuilder querySPIBuilder = new StringBuilder();
									querySPIBuilder.append("    select                                                            ");
									querySPIBuilder.append("            secPrice                                                  ");
									querySPIBuilder.append("      from                                                            ");
									querySPIBuilder.append("            SecurityPrice secPrice                                    ");
									querySPIBuilder.append("     where                                                            ");
									querySPIBuilder.append("            secPrice.isinMicOid =:isinMicOid                          ");
									querySPIBuilder.append("       and  secPrice.exchPriceDate < to_date(:priceDate, 'YYYYMMDD')  ");
									querySPIBuilder.append("       and  secPrice.closingPriceS2 > 0                               ");
									querySPIBuilder.append("  order by  secPrice.exchPriceDate desc                               ");
									Query<SecurityPrice> querySPI = session.createQuery(querySPIBuilder.toString());
									querySPI.setParameter(QUERY_PARAM_ISIN_MIC_OID, ls.get(0));
									querySPI.setParameter(QUERY_PARAM_PRICE_DATE, priceDate);
									querySPI.setMaxResults(1);
									
									SecurityPrice sprice = null;
									
									List<SecurityPrice> sPriceList = querySPI.list();
									if (!sPriceList.isEmpty()) {
										sprice = sPriceList.get(0);
										if (sprice.getClosingPriceS2().compareTo(new BigDecimal(1)) == 1)
											dsp.setDistressPrice(new BigDecimal(1));
										else
											dsp.setDistressPrice(sprice.getClosingPriceS2());
									}
									else {
										dsp.setDistressPrice(new BigDecimal(0));
									}
								}
								else {
									MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Üyeye ait Eski grup kodlu Kıymet Bulunamadı."));
									dsp.setDistressPrice(new BigDecimal(0));
								}
							}
							else {
								MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Eski Grup Kodlu Kıymet Bulundu."));
								StringBuilder querySPBuilder = new StringBuilder();
								querySPBuilder.append("     select                                                                ");
								querySPBuilder.append("              secPrice                                                     ");
								querySPBuilder.append("       from                                                                ");
								querySPBuilder.append("              SecurityPrice secPrice                                       ");
								querySPBuilder.append("      where                                                                ");
								querySPBuilder.append("              secPrice.isinMicOid =:isinMicOid                             ");
								querySPBuilder.append("        and   secPrice.exchPriceDate <= to_date(:priceDate, 'YYYYMMDD')    ");
								querySPBuilder.append("        and   secPrice.closingPriceS2 > 0                                  ");
								querySPBuilder.append("   order by   secPrice.exchPriceDate desc                                  ");
								
								Query<SecurityPrice> querySP = session.createQuery(querySPBuilder.toString());
								querySP.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinmic.getAsString(PARAM_KEY_ISIN_MIC_OID));
								querySP.setParameter(QUERY_PARAM_PRICE_DATE, priceDate);
								querySP.setMaxResults(1);

								SecurityPrice sprice = null;
								List<SecurityPrice> spriceList = querySP.list();
								if (!spriceList.isEmpty()) {
									sprice = spriceList.get(0);
									if (sprice.getClosingPriceS2().compareTo(new BigDecimal(1)) == 1)
										dsp.setDistressPrice(new BigDecimal(1));
									else
										dsp.setDistressPrice(sprice.getClosingPriceS2());
								}
								else {
									dsp.setDistressPrice(new BigDecimal(0));
								}
							}
						}
						else {
							if (isinsMic.getGroupCode().equals(KSPConstants.TAKAS_GRUP_KODU_IMTIYAZ)) {
								MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Grup Kodu İmtiyaz."));
								dsp.setDistressPrice(new BigDecimal(1));
							}
							else {
								MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Grup Kodu Diğer."));
								dsp.setDistressPrice(new BigDecimal(0));
							}
						}
					}
					else {
						MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Grup Kodu Boş"));
						dsp.setDistressPrice(new BigDecimal(0));
					}
				}

				dsp.setMsgIdOid(msgIdOid);
				session.save(dsp);
				session.flush();

				MkkLogger.log(MkkLevel.INFO, logPrefix.concat("Kot Dışı (olmayan) Kıymet için Haciz Fiyatı yaratıldı. Objid:" + dsp.getObjid()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}

	private String createDistressSecurityPrice(SecurityPrice securityPrice, String priceDate, String msgIdOid) throws KSPException {
		DistressSecurityPrice distressSecurityPrice = new DistressSecurityPrice();

		try {
			Currency currencyTRY = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY);

			distressSecurityPrice.setIsinMicOid(securityPrice.getIsinMicOid());
			distressSecurityPrice.setCurrCode(currencyTRY.getObjid());
			distressSecurityPrice.setExchPriceDate(priceDate);

			if (securityPrice.getOriginalDate() == null)
				distressSecurityPrice.setOriginalDate(securityPrice.getExchPriceDate());
			else
				distressSecurityPrice.setOriginalDate(securityPrice.getOriginalDate());

			if (!securityPrice.getCurrCode().equals(currencyTRY.getObjid())) {
				ExchangeRate exchangeRateForLimit = SecuritiesUtil._getExchangeRateList(securityPrice.getCurrCode(), securityPrice.getExchPriceDate());
				BigDecimal currRateLimit = exchangeRateForLimit.getForexBuying();
				BigDecimal amountEnd = securityPrice.getClosingPriceS2().multiply(currRateLimit);
				distressSecurityPrice.setDistressPrice(amountEnd);
			}
			else
				distressSecurityPrice.setDistressPrice(securityPrice.getClosingPriceS2());

			distressSecurityPrice.setMsgIdOid(msgIdOid);

			Session session = HibernateUtil.getSession();
			session.save(distressSecurityPrice);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return distressSecurityPrice.getObjid();
	}

	@SuppressWarnings("unchecked")
	private boolean isSecOpStateExists(String isinMicOid) throws KSPException {
		try {
			Query<Integer> secOpStateQuery = HibernateUtil.getSession().createQuery("select 1 from SecOpState sos where sos.isinMicOid =:isinMicOid ");
			secOpStateQuery.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			List<Integer> listSecOpStateQuery = secOpStateQuery.list();
			if(!listSecOpStateQuery.isEmpty())
				return true;
			
			return false;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
}