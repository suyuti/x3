package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BARIYER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DAYANAK_VARLIK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEG_FIYAT_MATRIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAY_TABLO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_CSV;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HALKA_ARZ_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_NOMINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_VADE_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_YONT_CESIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_DEGISIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KULLANIM_FIYATI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUL_KAYGEC_SURESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAKAVT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORAN_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PIYASA_YAPICI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REDEMPTION_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SON_ISLEM_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UST_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VARANT_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YATARC_KIYM_DEG_ORANI;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.redemption.orm.VarantKiymetItfaDetay;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Emtia;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.MicEndeks;
import tr.com.mkk.ksp.securities.orm.VarantDesc;

@Component(name = MksComponent.Securities)
public class TM26CSV {

	/**
	 * 
	 * @param spIn
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM26_PROCESS_NEW_VARANT_CSV)
	public SP processCSV(SP spIn) throws KSPException {

		CsvReader csv = null;
		Integer orderIndex = Integer.valueOf(0);
		String[] firstRow  = new String[] {};
		
		try {
			csv = CsvReader.parse(spIn.getAsString(PARAM_KEY_CSV));

			SP orderSP = createSPWithDefaultMessageParameters(spIn);
			orderSP.setServiceName(MksServiceEnum.SECURITIES_TM26_PROCESS_NEW_VARANT_CSV_ROW);
			
			/**** GELEN CSV'YI UYGUN BIR FORMATA CEVIR *****/
			Map<Integer, TreeMap<Integer, String>> msgMap = validateAndGetCsvValues(csv, true);
			
			String csvRow = "";
			boolean isError = false;
			for (Map.Entry<Integer, TreeMap<Integer, String>> orderEntry : msgMap.entrySet()) {

				isError = false;
				orderIndex = orderEntry.getKey();

				TreeMap<Integer, String> orderMap = orderEntry.getValue();

				// ortak yerleri firstRow'dan al
				firstRow = deserialize(orderMap.get(orderMap.keySet().iterator().next()));
				csvRow = serialize(firstRow);
				
				setCommonParameters(orderSP, firstRow, orderIndex.toString(), csvRow);
				
				String uzlasiYontemi = firstRow[9];	// 9 Uzlasi Yöntemi

				int detayCount = 0;
				boolean hisseSenediVar = false;
				for (Iterator<?> emirIter = orderMap.keySet().iterator(); emirIter.hasNext();) { // sirali olarak
					String[] orderDetail = deserialize(orderMap.get(emirIter.next()));
					
					String dayanakIsin   	  = orderDetail[15];// 17 Dayanak ISIN
					String dayanakEndeks 	  = orderDetail[16];// 18 Dayanak Endeks
					String dayanakDoviz  	  = orderDetail[17];// 19 Dayanak Döviz
					String dayanakEmtia 	  = orderDetail[18];// 20 Dayanak Emtia
					String kiymetDegisimOrani = orderDetail[19];// 21 Donusum Katsayisi
						
					// Common validations
					hisseSenediVar = makeCommonValidations(hisseSenediVar, dayanakIsin, dayanakEndeks, dayanakEmtia, dayanakDoviz, uzlasiYontemi, kiymetDegisimOrani);
					
					checkAndGetIsin(orderSP.getAsString(PARAM_KEY_ISIN));
					
					if (StringUtils.isNotBlank(kiymetDegisimOrani) && (StringUtils.isBlank(dayanakIsin)
					        && StringUtils.isBlank(dayanakEndeks) && StringUtils.isBlank(dayanakDoviz)) && StringUtils.isBlank(dayanakEmtia)) {
						throw new KSPException(ErrorConstants.H183_errorCode, "Dönüşüm Katsayısı bilgisi girildiğinde Dayanak Varlık ISIN/Endeks/Döviz bilgisi de girilmelidir.");
					}
					else {
						// hata almazsa, isin ve kiymet degisim orani varsa detay tabloya ekle
						if (!"".equals(dayanakIsin))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_ENDEKS_ISIN, dayanakIsin);
						else if (!"".equals(dayanakEndeks))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_ENDEKS_ISIN, dayanakEndeks);
						else if (!"".equals(dayanakDoviz))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_ENDEKS_ISIN, dayanakDoviz);
						else if (!"".equals(dayanakEmtia))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_ENDEKS_ISIN, dayanakEmtia);
						
						if (!"".equals(kiymetDegisimOrani))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_KIYMET_DEGISIM_ORANI, kiymetDegisimOrani);
						
						if (!"".equals(dayanakIsin))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_FLAG, "I");
						else if (!"".equals(dayanakEndeks))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_FLAG, "E");
						else if (!"".equals(dayanakDoviz))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_FLAG, "D");
						else if (!"".equals(dayanakEmtia))
							orderSP.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_FLAG, "M");
						
						detayCount++;
					}

					if ((!"".equals(dayanakIsin) || !"".equals(dayanakEndeks) || !"".equals(dayanakDoviz) || !"".equals(dayanakEmtia)) 
							&& "".equals(kiymetDegisimOrani))
						throw new KSPException(ErrorConstants.H196_errorCode, "Dayanak Varlık ISIN/Dayanak Varlık Endeks bilgisi girildiginde Donusum Katsayisi bilgisi de girilmelidir. Hata Kodu =H196");
				}

				try {
					ServiceExecuter.executeInNewTx(orderSP);
				}
				catch (Exception e) {
					isError = true;
				}
				
				if (!isError)
					MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString(PARAM_KEY_MESSAGE_OID), orderIndex.toString(), csvRow, null);
			}
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(PARAM_KEY_MESSAGE_OID), orderIndex.toString(), serialize(firstRow), e);
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		
		return new SP();
	}

	/**
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM26_PROCESS_NEW_VARANT_CSV_ROW)
	public SP processRow(SP spIn) throws KSPException {
		try {
			SP tm26ServiceSP = new SP(spIn);

			SP mbrSp = SecuritiesUtil.getMember("", tm26ServiceSP.getAsString(PARAM_KEY_IHRACCI_UYE));
			if (!mbrSp.existsKey(PARAM_KEY_MBR_OID) || !KSPConstants.IHRACCI.equals(mbrSp.getAsString(PARAM_KEY_MBR_CLASS_CODE)))
				throw new KSPException(ErrorConstants.H160_errorCode, "IHRAÇÇI ÜYE TANIMLI OLMALIDIR.");

			if (!tm26ServiceSP.getAsString(PARAM_KEY_SENDER_MEMBER).equals(KSPConstants.MKK_CODE) && !tm26ServiceSP.getAsString(PARAM_KEY_SENDER_MEMBER).equals(tm26ServiceSP.getAsString(PARAM_KEY_IHRACCI_UYE)))
				throw new KSPException(ErrorConstants.H161_errorCode, "Ihraççi Üye, mesaji gönderen kullanicinin bagli oldugu üye olmalidir.");

			Isin isin = checkAndGetIsin(tm26ServiceSP.getAsString(PARAM_KEY_ISIN));

			if (!isin.getMbrIdOid().equals(mbrSp.getAsString(PARAM_KEY_MBR_OID)))
				throw new KSPException(ErrorConstants.H162_errorCode, "ISIN ilgili ihraççiya ait olmalidir.");
			
			tm26ServiceSP.put(PARAM_KEY_IHRAC_NOMINAL, isin.getCapital());

			SP imSP = SecuritiesUtil.getDefinedIsinMic(SPUtil.copyValuesIntoSP(tm26ServiceSP, new SP(), new String[] { PARAM_KEY_ISIN }));
			tm26ServiceSP.put(PARAM_KEY_BORSA_KODU, imSP.get(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_EXCH_CODE));

			if (!tm26ServiceSP.existsKey(PARAM_KEY_ITFA_VADE_TARIHI) || "".equals(tm26ServiceSP.getAsString(PARAM_KEY_ITFA_VADE_TARIHI)))
				throw new KSPException(ErrorConstants.H163_errorCode, "Itfa Ödeme Tarihi zorunludur.");

			if (!tm26ServiceSP.existsKey(PARAM_KEY_SON_ISLEM_TARIHI) || "".equals(tm26ServiceSP.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)))
				throw new KSPException(ErrorConstants.H185_errorCode, "Son Islem Tarihi zorunludur.");

			if ((SecuritiesConstants.KIYMET_ODEME.equals(tm26ServiceSP.getAsString("ITFA_YONT_CESIT"))) && !"".equals(tm26ServiceSP.getAsString("YATARC_KIYM_DEG_ORANI")))
				throw new KSPException(ErrorConstants.H181_errorCode,  "Uzlasi Yöntemi 'Kıymet Ödeme (KO)' ise 'Nakdi Uzlasi Orani' bilgisi girilmemelidir.");

			if (!"".equals(tm26ServiceSP.getAsString("YATARC_KIYM_DEG_ORANI")))
				tm26ServiceSP.put(PARAM_KEY_ORAN_FLAG, "1");
			else
				tm26ServiceSP.put(PARAM_KEY_ORAN_FLAG, "");

			// ATS veya STS tipleri için ust_limit bilgisi olmamalıdır. varsa da boşaltılır hata verilmez
			if (isin.getDetClassCode().equals(SecuritiesConstants.DET_CLASS_CODE_TURBO_ALIM) || isin.getDetClassCode().equals(SecuritiesConstants.DET_CLASS_CODE_TURBO_SATIM)) {
				tm26ServiceSP.put(PARAM_KEY_UST_LIMIT, ""); 
			}
			// IS tipi için bariyer ve nakavt tarihi bilgisi olmamalıdır. varsada boşaltılır hata verilmez
			else if (isin.getDetClassCode().equals(SecuritiesConstants.DET_CLASS_CODE_ISKONTOLU)) {
				tm26ServiceSP.put(PARAM_KEY_BARIYER, ""); 
				tm26ServiceSP.put(PARAM_KEY_NAKAVT_TARIHI, "");
			}
			else {
				tm26ServiceSP.put(PARAM_KEY_UST_LIMIT, "");
				tm26ServiceSP.put(PARAM_KEY_BARIYER, "");
				tm26ServiceSP.put(PARAM_KEY_NAKAVT_TARIHI, "");
			}

			tm26ServiceSP.setServiceName(MksServiceEnum.SECURITIES_TM26_PROCESS_NEW_VARANT);
			ServiceExecuter.execute(tm26ServiceSP);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(PARAM_KEY_MESSAGE_OID), spIn.getAsString(PARAM_KEY_ORDER_INDEX), spIn.getAsString(PARAM_KEY_CSV_ROW), e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * 
	 * @param orderSP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM26_PROCESS_UPDATE_VARANT_CSV)
	public SP processUpdateCSV(SP orderSP) throws KSPException {
		
		CsvReader csv = null;
		Integer orderIndex = Integer.valueOf(0);
		String[] firstRow = new String[] {};
		
		try {
			csv = CsvReader.parse(orderSP.getAsString(PARAM_KEY_CSV));
			
			SP spOut = SPUtil.copyValuesIntoSP(orderSP, new SP(), new String[] { PARAM_KEY_MESSAGE_OID, PARAM_KEY_SENDER, PARAM_KEY_SENDER_TYPE, PARAM_KEY_SENDER_MEMBER, PARAM_KEY_MSG_FUNCTION_OID, PARAM_KEY_PURPOSE, PARAM_KEY_TYPE });
			spOut.setServiceName(MksServiceEnum.SECURITIES_TM26_PROCESS_UPDATE_VARANT_CSV_ROW);

			/**** GELEN CSV'YI UYGUN BIR FORMATA CEVIR *****/
			Map<Integer, TreeMap<Integer, String>> msgMap = validateAndGetCsvValues(csv, false);
			
			String csvRow = "";
			boolean isError = false;
			for (Map.Entry<Integer, TreeMap<Integer, String>> orderEntry : msgMap.entrySet()) {

				isError = false;
				orderIndex = orderEntry.getKey();
				TreeMap<Integer, String> orderMap = orderEntry.getValue();

				// ortak yerleri firstRow'dan al
				firstRow = deserialize(orderMap.get(orderMap.keySet().iterator().next()));
				csvRow = serialize(firstRow);

				String isinCode       = firstRow[3];
				String itfaVadeTarihi = firstRow[4];
				String sonIslemTarihi = firstRow[6];
				String uzlasiYontemi  = firstRow[9];// 9 Uzlasi Yöntemi
				
				setCommonParameters(spOut, firstRow, orderIndex.toString(), csvRow);
				
				// detaylar icin
				int detayCount = 0;
				boolean hisseSenediVar = false;
				
				for (Iterator<?> emirIter = orderMap.keySet().iterator(); emirIter.hasNext();) {
					String[] orderDetail = deserialize(orderMap.get(emirIter.next()));
					
					String dayanakIsin        = orderDetail[15];// 17 Dayanak Varlık ISIN
					String dayanakEndeks      = orderDetail[16];// 18 Dayanak Varlık Endeks
					String dayanakDoviz 	  = orderDetail[17];// 19 Dayanak Varlık  Döviz
					String dayanakEmtia       = orderDetail[18];
					String kiymetDegisimOrani = orderDetail[19];// 20 Donusum Katsayisi

					if (!"".equals(spOut.getAsString("YATARC_KIYM_DEG_ORANI")))
						spOut.put(PARAM_KEY_ORAN_FLAG, "1");
					else
						spOut.put(PARAM_KEY_ORAN_FLAG, "");

					String varantKiymetItfaDetayObjid = "";
					Isin vkidIsin = null;
					boolean kiymetDegisimChangeOldValue = false;
					
					VarantDesc vrntDesc = getVarantDesc(isinCode);
					if(vrntDesc != null) {
						if (StringUtils.isBlank(itfaVadeTarihi)) {
							itfaVadeTarihi = MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getItfaVadeTarihi());
							spOut.put(PARAM_KEY_ITFA_VADE_TARIHI, itfaVadeTarihi);// 4 Itfa Ödeme
						}
						
						if (StringUtils.isBlank(sonIslemTarihi)) {
							sonIslemTarihi = MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getSonIslemTarihi());
							spOut.put(PARAM_KEY_SON_ISLEM_TARIHI, sonIslemTarihi);// 6 Son Islem Tarihi
						}

						if (vrntDesc.getItfaYontemCesidi() != null) {
							VarantKiymetItfaDetay varantItfaDetay = getVarantKiymetItfaDetay(vrntDesc.getObjid());
							
							if (varantItfaDetay != null) {
								varantKiymetItfaDetayObjid = varantItfaDetay.getObjid();
								if (StringUtils.isBlank(kiymetDegisimOrani))
									kiymetDegisimOrani = varantItfaDetay.getRatio().toString();
								else
									kiymetDegisimChangeOldValue = true;

								if (StringUtils.isBlank(dayanakIsin) && StringUtils.isBlank(dayanakEndeks) && StringUtils.isBlank(dayanakDoviz) && StringUtils.isBlank(dayanakEmtia)) {
									if (StringUtils.isBlank(dayanakEndeks) && StringUtils.isNotBlank(varantItfaDetay.getRedemptionEndeksOid()))
										dayanakEndeks = SecuritiesUtil._getEndeks("", varantItfaDetay.getRedemptionEndeksOid()).getEndeksCode();
									else if (StringUtils.isBlank(dayanakDoviz) && StringUtils.isNotBlank(varantItfaDetay.getRedemptionCurrencyOid()))
										dayanakDoviz = SecuritiesUtil.getCurrCode(varantItfaDetay.getRedemptionCurrencyOid()).getCurrencyCode();
									else if (StringUtils.isBlank(dayanakEmtia) && StringUtils.isNotBlank(varantItfaDetay.getRedemptionEmtiaOid()))
										dayanakEmtia = SecuritiesUtil.getDefinedEmtia("", varantItfaDetay.getRedemptionEmtiaOid()).getEmtiaCode();

									// dayanakIsin ,dayanakEndeks , dayanakDoviz , dayanakEmtia
									if (StringUtils.isNotBlank(varantItfaDetay.getRedemptionIsinOid())) {
										vkidIsin = SecuritiesUtil._getIsin("", varantItfaDetay.getRedemptionIsinOid());
										if (StringUtils.isBlank(dayanakIsin))
											dayanakIsin = vkidIsin.getIsin();
									}
								}
							}
						}
					}

					SP mbrSp = SecuritiesUtil.getMember("", spOut.getAsString(PARAM_KEY_IHRACCI_UYE));
					if (!mbrSp.existsKey(PARAM_KEY_MBR_OID) || !KSPConstants.IHRACCI.equals(mbrSp.getAsString(PARAM_KEY_MBR_CLASS_CODE)))
						throw new KSPException(ErrorConstants.H160_errorCode, "IHRAÇÇI ÜYE TANIMLI OLMALIDIR.");

					if (!KSPConstants.MKK_CODE.equals(spOut.getAsString(PARAM_KEY_SENDER_MEMBER))  && !spOut.getAsString(PARAM_KEY_SENDER_MEMBER).equals(spOut.getAsString(PARAM_KEY_IHRACCI_UYE)))
						throw new KSPException(ErrorConstants.H161_errorCode, "Ihraççi Üye, mesaji gönderen kullanicinin bagli oldugu üye olmalidir.");

					// Common validations
					hisseSenediVar = makeCommonValidations(hisseSenediVar, dayanakIsin, dayanakEndeks, dayanakEmtia, dayanakDoviz, uzlasiYontemi, kiymetDegisimOrani);
					
					Isin isin = checkAndGetIsin(spOut.getAsString(PARAM_KEY_ISIN));
					
					if (!isin.getMbrIdOid().equals(mbrSp.getAsString(PARAM_KEY_MBR_OID)))
						throw new KSPException(ErrorConstants.H162_errorCode, "ISIN ilgili ihraççiya ait olmalidir.");
					
					spOut.put(PARAM_KEY_IHRAC_NOMINAL, isin.getCapital());

					SP vrntSP = SecuritiesUtil.getVarantDescByIsinOid(SPUtil.copyValuesIntoSP(spOut, new SP(), new String[] { PARAM_KEY_ISIN }));
					Set<String> varantDescOidSet = new HashSet<>();
					if (vrntSP.getSize(PARAM_KEY_LIST) > 0) {
						for (int i = 0; i < vrntSP.getSize(PARAM_KEY_LIST); i++)
							varantDescOidSet.add(vrntSP.getAsString(PARAM_KEY_LIST, i, "VARANT_DESC_OBJID"));
					}
					else
						throw new KSPException(ErrorConstants.H190_errorCode, "ISIN, Varant listesinde tanımlı olmalıdır. ");

					// "Dağıtıma Aracı Üye Kodu", "Dağıtım Hesap No", "Dayanak Varlık ISIN" veya "Dayanak Varlık Endeks", "Kıymet Değişim Oranı" bilgilerinden hiç biri NULL girilMEmelidir. Hata Kodu "H191"
					if ("NULL".equalsIgnoreCase(dayanakIsin) || "NULL".equalsIgnoreCase(dayanakEndeks) || "NULL".equalsIgnoreCase(dayanakDoviz) || "NULL".equalsIgnoreCase(dayanakEmtia) || "NULL".equalsIgnoreCase(kiymetDegisimOrani))
						throw new KSPException(ErrorConstants.H191_errorCode, "");
					
					if ((!"".equals(kiymetDegisimOrani) && kiymetDegisimChangeOldValue)  && ("".equals(dayanakIsin) && "".equals(dayanakEndeks) && "".equals(dayanakDoviz) && "".equals(dayanakEmtia)))
						throw new KSPException(ErrorConstants.H192_errorCode, "Kıymet Değişim Oranı güncellenecekse Dayanak ISIN/Dayanak Varlık Endeks bilgisi girilmelidir.");

					// Dayanak ISIN, ilgili ISIN'da tanımlı olmalıdır. Hata Kodu ="H193"
					if (!"".equals(dayanakIsin) && !StringUtils.equals(KSPConstants.MKK_KULLANICISI, orderSP.getAsString(PARAM_KEY_SENDER_TYPE))) {
						SP vddSP = SecuritiesUtil.getVarantDescDetail(new SP().put(PARAM_KEY_REDEMPTION_ISIN, dayanakIsin));
						boolean isMatch = false;
						for (int i = 0; i < vddSP.getSize(PARAM_KEY_LIST); i++) {
							if (!varantDescOidSet.add(vddSP.getAsString(PARAM_KEY_LIST, i, "VARANT_DESC_OBJID"))) {
								isMatch = true;
								break;
							}
						}
						
						if (!isMatch)
							throw new KSPException(ErrorConstants.H193_errorCode, "Dayanak ISIN, ilgili ISIN'da tanımlı olmalıdır.");
					}

					// "Donusum Katsayisi" bilgisi girildiginde Dayanak ISIN/Endeks/Döviz bilgisi de girilmelidir. Hata Kodu ="H183"
					if ((kiymetDegisimChangeOldValue && StringUtils.isNotBlank(kiymetDegisimOrani)) && (StringUtils.isBlank(dayanakIsin) && StringUtils.isBlank(dayanakEndeks) && StringUtils.isBlank(dayanakDoviz)
					                && StringUtils.isBlank(dayanakEmtia))) {
						throw new KSPException(ErrorConstants.H183_errorCode, "Dönüşüm Katsayısı bilgisi girildiğinde Dayanak Varlık ISIN/Endeks/Döviz bilgisi de girilmelidir.");
					}
					else {
						spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_OBJID, varantKiymetItfaDetayObjid);
						
						if (!"".equals(dayanakIsin))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_ENDEKS_ISIN, dayanakIsin);
						else if (!"".equals(dayanakEndeks))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_ENDEKS_ISIN, dayanakEndeks);
						else if (!"".equals(dayanakDoviz))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_ENDEKS_ISIN, dayanakDoviz);
						else if (!"".equals(dayanakEmtia))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_ENDEKS_ISIN, dayanakEmtia);

						if (!"".equals(kiymetDegisimOrani))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_KIYMET_DEGISIM_ORANI, kiymetDegisimOrani);
						if (!"".equals(dayanakIsin))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_FLAG, "I");
						else if (!"".equals(dayanakEndeks))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_FLAG, "E");
						else if (!"".equals(dayanakDoviz))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_FLAG, "D");
						else if (!"".equals(dayanakEmtia))
							spOut.put(PARAM_KEY_DETAY_TABLO, detayCount, PARAM_KEY_FLAG, "M");
						
						detayCount++;
					}
				}
				
				try {
					ServiceExecuter.executeInNewTx(spOut);
				}
				catch (Exception e) {
					isError = true;
				}
				
				if (!isError)
					MessageDetailUtil.createMessageDetailWithNewTrx(spOut.getAsString(PARAM_KEY_MESSAGE_OID), orderIndex.toString(), csvRow, null);
			}
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(orderSP.getAsString(PARAM_KEY_MESSAGE_OID), orderIndex.toString(), serialize(firstRow), e);
			ExceptionHandler.throwException(e);
		}
		finally {
			if (csv != null)
				csv.close();
		}
		
		return new SP();
	}

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM26_PROCESS_UPDATE_VARANT_CSV_ROW)
	public SP processUpdateRow(SP spIn) throws KSPException {

		try {
			SP tm26ServiceSP = new SP(spIn);

			SP imSP = SecuritiesUtil.getDefinedIsinMic(SPUtil.copyValuesIntoSP(tm26ServiceSP, new SP(), new String[] { PARAM_KEY_ISIN }));
			tm26ServiceSP.put(PARAM_KEY_BORSA_KODU, imSP.get(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_EXCH_CODE));

			if ((SecuritiesConstants.KIYMET_ODEME.equals(tm26ServiceSP.getAsString("ITFA_YONT_CESIT"))) && !"".equals(tm26ServiceSP.getAsString("YATARC_KIYM_DEG_ORANI")))
				throw new KSPException(ErrorConstants.H181_errorCode, "Uzlasi Yöntemi 'Kıymet Ödeme (KO)' ise 'Nakdi Uzlasi Orani' bilgisi girilmemelidir.");

			Isin isn = checkAndGetIsin(tm26ServiceSP.getAsString(PARAM_KEY_ISIN));

			// ATS veya STS tipleri için ust_limit bilgisi olmamalıdır. varsa da boşaltılır hata verilmez
			if (isn.getDetClassCode().equals(SecuritiesConstants.DET_CLASS_CODE_TURBO_ALIM) || isn.getDetClassCode().equals(SecuritiesConstants.DET_CLASS_CODE_TURBO_SATIM)) {
				tm26ServiceSP.put(PARAM_KEY_UST_LIMIT, ""); 
			}
			// IS tipi için bariyer ve nakavt  tarihi bilgisi olmamalıdır. varsa da boşaltılır hata verilmez
			else if (isn.getDetClassCode().equals(SecuritiesConstants.DET_CLASS_CODE_ISKONTOLU)) {
				tm26ServiceSP.put(PARAM_KEY_BARIYER, ""); 
				tm26ServiceSP.put(PARAM_KEY_NAKAVT_TARIHI, "");
			}
			else {
				tm26ServiceSP.put(PARAM_KEY_UST_LIMIT, "");
				tm26ServiceSP.put(PARAM_KEY_BARIYER, "");
				tm26ServiceSP.put(PARAM_KEY_NAKAVT_TARIHI, "");
			}

			tm26ServiceSP.setServiceName(MksServiceEnum.SECURITIES_TM26_PROCESS_UPDATE_VARANT);
			tm26ServiceSP.put(PARAM_KEY_FROM, "TM26_CSV");
			ServiceExecuter.execute(tm26ServiceSP);
		}
		catch (Exception e) {
			MessageDetailUtil.createMessageDetailWithNewTrx(spIn.getAsString(PARAM_KEY_MESSAGE_OID), spIn.getAsString(PARAM_KEY_ORDER_INDEX), spIn.getAsString(PARAM_KEY_CSV_ROW), e);
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	private static Map<Integer, TreeMap<Integer, String>> validateAndGetCsvValues(CsvReader csv, boolean checkH189) throws KSPException {
		Map<Integer, TreeMap<Integer, String>> parameterMap = new TreeMap<>();
		
		try {
			Integer  msgNo;
			String[] firstRow;
			while (csv.readRecord()) {

				msgNo = new Integer(csv.get(0));
				Integer emirNo = new Integer(csv.get(1));

				if (emirNo.compareTo(Integer.valueOf(5)) > 0)
					throw new KSPException(ErrorConstants.H184_errorCode, "Bir mesajın içinde en fazla 5 emir bulunabilir.");

				TreeMap<Integer, String> orderMap = null;
				if (parameterMap.containsKey(msgNo)) {
					orderMap = parameterMap.get(msgNo);
					if (orderMap.containsKey(emirNo))
						throw new KSPException(ErrorConstants.M068_errorCode, "Mesaj içerisinde aynı mesaj ve emir numarasına sahip başka bir emir olmamalıdır.");

					
					if(checkH189) {
						firstRow = deserialize(orderMap.get(orderMap.keySet().iterator().next()));
						for (int i = 2; i <= 16; i++) {
							if (!firstRow[i].equals(csv.get(i)))
								throw new KSPException(ErrorConstants.H189_errorCode, "Aynı mesaj numarasına sahip satırdaki datalar (Dayanak ISIN ve Kıymet Değişim Oranı haricindeki) birbirinin aynısı olmalıdır.");
						}	
					}
				}
				else {
					orderMap = new TreeMap<>();
					parameterMap.put(msgNo, orderMap);
				}

				if (orderMap.containsKey(emirNo))
					throw new KSPException(ErrorConstants.M068_errorCode, "Mesaj içerisinde aynı mesaj ve emir numarasına sahip başka bir emir olmamalıdır.");
				else
					orderMap.put(emirNo, serialize(csv.getValues()));
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return parameterMap;
	}
	
	private static boolean makeCommonValidations(boolean hisseSenediVar, String dayanakIsin, String dayanakEndeks, String dayanakEmtia, String dayanakDoviz, String uzlasiYontemi, String kiymetDegisimOrani) throws KSPException {
		
		// ISIN veya Endeks'ten en fazla biri girilebilir. Hata Kodu="H197"
		if (StringUtils.isNotBlank(dayanakIsin) && StringUtils.isNotBlank(dayanakEndeks)
		        || StringUtils.isNotBlank(dayanakIsin)   && StringUtils.isNotBlank(dayanakDoviz)
		        || StringUtils.isNotBlank(dayanakEndeks) && StringUtils.isNotBlank(dayanakDoviz)
		        || StringUtils.isNotBlank(dayanakIsin)   && StringUtils.isNotBlank(dayanakEmtia)
		        || StringUtils.isNotBlank(dayanakEndeks) && StringUtils.isNotBlank(dayanakEmtia)
		        || StringUtils.isNotBlank(dayanakDoviz)  && StringUtils.isNotBlank(dayanakEmtia))
			throw new KSPException(ErrorConstants.H197_errorCode, "Dayanak Varlık ISIN, Dayanak Varlık Döviz Kodu veya Dayanak Varlık Endeks bilgilerinden en fazla biri girilebilir.");
		
		if (SecuritiesConstants.KIYMET_ODEME.equals(uzlasiYontemi) || SecuritiesConstants.NAKIT_KIYMET_ODEME.equals(uzlasiYontemi)) {
			if ("".equals(dayanakIsin) || "".equals(dayanakEndeks) || "".equals(dayanakDoviz) || "".equals(dayanakEmtia)) {
				if (!"".equals(kiymetDegisimOrani)) {
					if (StringUtils.isEmpty(kiymetDegisimOrani)) {
						throw new KSPException(ErrorConstants.H182_errorCode, "Dayanak ISIN, Kiymet Degisim Orani bilgilerinden en az biri girildiyse digerleri de girilmelidir.");
					}
				}
			}
		}
		
		if (!"".equals(dayanakIsin)) {
			Isin dayanakIsn = checkAndGetIsin(dayanakIsin);

			if (dayanakIsn.getDetClassCode().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI))
				hisseSenediVar = true;
		}

		if (!"".equals(dayanakEndeks)) {
			MicEndeks endeks = SecuritiesUtil._getEndeks(dayanakEndeks, "");
			if (endeks == null)
				throw new KSPException(ErrorConstants.TM271_errorCode, "Endeks kodu ENDEKSLER listesinde tanımlı olmalıdır.");
		}

		if (!"".equals(dayanakDoviz)) {
			String curr = SecuritiesUtil.getCurrencyOid(dayanakDoviz);
			if (curr == null)
				throw new KSPException(ErrorConstants.H179_errorCode, "H179", new String[] { dayanakDoviz });
		}

		if (!"".equals(dayanakEmtia)) {
			Emtia endeks = SecuritiesUtil.getDefinedEmtia(dayanakEmtia, "");
			if (endeks == null)
				throw new KSPException(ErrorConstants.H221_errorCode, "Emtia Kodu (EMTIA listesinde) tanımlı olmalıdır.", new String[] { dayanakEmtia });
		}

		if (SecuritiesConstants.KIYMET_ODEME.equals(uzlasiYontemi) && !"".equals(dayanakEndeks))
			throw new KSPException(ErrorConstants.H201_errorCode, "Uzlaşı Yöntemi:Kıymet Ödeme ise Dayanak Varlık Endeks bilgisi girilemez. Hata Kodu=H201");
		
		// dayanak isinlarda hisse senedi yok
		if (!hisseSenediVar
		        && StringUtils.equals(uzlasiYontemi, SecuritiesConstants.KIYMET_ODEME) || StringUtils.equals(uzlasiYontemi, SecuritiesConstants.NAKIT_KIYMET_ODEME)) {
			throw new KSPException(ErrorConstants.TM650_errorCode, "Uzlaşı Yöntemi Kıymet Ödeme ve Nakit+Kıymet Ödeme ise Dayanak Varlık alanına en az bir hisse senedi sınıflı ISIN tanımlanmış olmalıdır.");
		}

		return hisseSenediVar;
	}
	
	private static void setCommonParameters(SP spOut, String[] firstRow, String orderIndex, String csvRow) {
		spOut.put(PARAM_KEY_IHRACCI_UYE				, firstRow[2]); //  2 Ihraççi Üye
		spOut.put(PARAM_KEY_ISIN					, firstRow[3]); //  3 ISIN
		spOut.put(PARAM_KEY_ITFA_VADE_TARIHI		, firstRow[4]); //  4 Itfa Ödeme Tarihi
		spOut.put(PARAM_KEY_HALKA_ARZ_TARIHI		, firstRow[5]); //  5 Halka Arz Tarihi
		spOut.put(PARAM_KEY_SON_ISLEM_TARIHI		, firstRow[6]); //  6 Son Islem Tarihi
		spOut.put(PARAM_KEY_KULLANIM_FIYATI			, firstRow[7]); //  7 Kullanim Fiyati
		spOut.put(PARAM_KEY_DAYANAK_VARLIK			, firstRow[8]); //  8 Aciklama
		spOut.put(PARAM_KEY_ITFA_YONT_CESIT			, firstRow[9]); //  9 Uzlasi Yöntemi
		spOut.put(PARAM_KEY_YATARC_KIYM_DEG_ORANI	, firstRow[10]);// 10 Nakdi Uzlasi Orani
		spOut.put(PARAM_KEY_VARANT_TIPI				, firstRow[11]);// 11 Varant Tipi
		spOut.put(PARAM_KEY_PIYASA_YAPICI			, firstRow[12]);// 12 Piyasa Yapici
		spOut.put(PARAM_KEY_DEG_FIYAT_MATRIS		, firstRow[13]);// 13 Degerleme Fiyat Matrisi
		spOut.put(PARAM_KEY_KURUL_KAYGEC_SURESI		, firstRow[14]);// 14 Kurul Kayit Geçerlilik Süresi
		spOut.put(PARAM_KEY_BARIYER					, firstRow[20]);
		spOut.put(PARAM_KEY_NAKAVT_TARIHI			, firstRow[21]);
		spOut.put(PARAM_KEY_UST_LIMIT				, firstRow[22]);
		spOut.put(PARAM_KEY_FROM_CSV				, "1");
		spOut.put(PARAM_KEY_CSV_ROW					, csvRow);
		spOut.put(PARAM_KEY_ORDER_INDEX				, orderIndex);
	}
	
	private static String serialize(String[] strings) {
		return StringUtils.join(strings, ',');
	}

	private static String[] deserialize(String str) {
		return StringUtils.splitPreserveAllTokens(str, ',');
	}
	
	private static Isin checkAndGetIsin(String isinCode) throws KSPException {
		Isin isin = SecuritiesUtil._getIsin(isinCode, "");
		if (isin == null)
			throw new KSPException(ErrorConstants.H049_errorCode, "Isin kodu tanımlı olmalıdır.");
		
		return isin;
	}
	
	@SuppressWarnings("unchecked")
	private static VarantDesc getVarantDesc(String isinCode) throws KSPException {
		try {
			Query<VarantDesc> queryVarantDesc = HibernateUtil.getSession().createQuery("select vd from VarantDesc vd where vd.isin.isin = :isin and vd.opStat = 'ON' ");
			queryVarantDesc.setParameter("isin", isinCode);
			List<VarantDesc> list = queryVarantDesc.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}
	
	@SuppressWarnings("unchecked")
	private static VarantKiymetItfaDetay getVarantKiymetItfaDetay(String varantDescOid) throws KSPException {
		try {
			Query<VarantKiymetItfaDetay> queryVarantKiymetItfaDetay = HibernateUtil.getSession().createQuery("select vkid from VarantKiymetItfaDetay vkid where vkid.varantDescOid = :varantDescOid ");
			queryVarantKiymetItfaDetay.setParameter("varantDescOid", varantDescOid);
			List<VarantKiymetItfaDetay> list = queryVarantKiymetItfaDetay.list();
			if (!list.isEmpty())
				return list.get(0);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return null;
	}

	private static SP createSPWithDefaultMessageParameters(SP spIn) throws KSPException {
		return SPUtil.copyValuesIntoSP(spIn, new SP(), new String[] { PARAM_KEY_MESSAGE_OID, PARAM_KEY_SENDER, PARAM_KEY_SENDER_TYPE, PARAM_KEY_SENDER_MEMBER, PARAM_KEY_MSG_FUNCTION_OID, PARAM_KEY_PURPOSE, PARAM_KEY_TYPE });
	}
}