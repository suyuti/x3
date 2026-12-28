package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.redemption.orm.VarantKiymetItfaDetay;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.MicEndeks;
import tr.com.mkk.ksp.securities.orm.VarantDesc;

public class TM26AU extends AuroraScreenUI {

	/**
	 * SECURITIES_VARANT_TM26_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_VARANT_TM26_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_SECURITIES_VARANT_TM26_PROCESS)
 public static CSBag varantProcess(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();
		SP spout = new SP();

		String type = inbag.get("PROCESS_TYPE").toString();
		try {
			session = HibernateUtil.getSession();
			String enableUpdate = "F";
			if (type.equals(SecuritiesConstants.VARANT_LOAD)) {
				String isinOid = "";
				String isin = inbag.get("ISIN").toString();

				Isin isn = SecuritiesUtil._getIsin(isin, "");
				if (isn == null) {
					ExceptionHandler.throwCSException("ISIN Kodu alımında hata!");
				}
				else {
					isinOid = isn.getObjid();
					bagout.put("ISIN", isn.getIsin());
					bagout.put("KIYMET_ADI", isn.getIsinDesc());
					bagout.put("KIYMET_TURU", isn.getDetClassCode());

					if (isn.getMbrIdOid() != null) {
						SP mbrSp = ServiceExecuter.execute(new SP()
								.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
								.put("OID", isn.getMbrIdOid()));
						bagout.put("IHRACCI_UYE", mbrSp.getAsString("MBR_ID"));
					}
					SP isinMicSp = ServiceExecuter.execute(new SP()
							.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
							.put("ISIN_OID", isn.getObjid())
							.put("MIC", KSPConstants.MICS_XIST));
					if (isinMicSp.existsKey("ISIN_MIC_OID"))
						bagout.put("BORSA_KODU", isinMicSp.getAsString("EXCH_CODE"));

					// if(isn.getVadesi() != null &&
					// !isn.getVadesi().equals(""))
					// bagout.put("SON_ISLEM_TARIHI", isn.getVadesi());
					if (isn.getCapital() != null)
						bagout.put("IHRAC_NOMINAL", isn.getCapital().toString());

					Query<?> query = session.createQuery("select vd from VarantDesc vd where vd.isin.objid = :isinOid and vd.opStat = 'ON' ");
					query.setParameter("isinOid", isinOid);
					List list = query.list();
					Isin vkidIsin = null;
					MicEndeks vkidEndeks = null;
					if (list.size() == 1) {
						VarantDesc vrntDesc = (VarantDesc) list.get(0);
						bagout.put("VD_OBJID", vrntDesc.getObjid());
						if (vrntDesc.getHalkaArzTarihi() != null)
							bagout.put("HALKA_ARZ_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getHalkaArzTarihi()));
						// if(vrntDesc.getIhracNominal() != null)
						// bagout.put("IHRAC_NOMINAL",
						// vrntDesc.getIhracNominal().toString());
						if (vrntDesc.getSonIslemTarihi() != null)
							bagout.put("SON_ISLEM_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getSonIslemTarihi()));
						if (vrntDesc.getNakavtTarihi() != null)
							bagout.put("NAKAVT_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getNakavtTarihi()));
						if (vrntDesc.getItfaVadeTarihi() != null)
							bagout.put("ITFA_VADE_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getItfaVadeTarihi()));
						if (vrntDesc.getKullanimFiyati() != null)
							bagout.put("KULLANIM_FIYATI", vrntDesc.getKullanimFiyati().toString());
						if (vrntDesc.getBariyer() != null)
							bagout.put("BARIYER", vrntDesc.getBariyer().toString());
						if (vrntDesc.getUstLimit() != null)
							bagout.put("UST_LIMIT", vrntDesc.getUstLimit().toString());
						bagout.put("DAYANAK_VARLIK", vrntDesc.getDayanakVarlik());
						if (vrntDesc.getYatArcKiymDegOrani() != null)
							bagout.put("YATARC_KIYM_DEG_ORANI", vrntDesc.getYatArcKiymDegOrani().toString());

						if (bagout.existsBagKey("YATARC_KIYM_DEG_ORANI"))
							bagout.put("NAKDI_UZLASI_KATSAYISI", "1");
						else
							bagout.put("NAKDI_UZLASI_KATSAYISI", "0");

						if (vrntDesc.getItfaYontemCesidi() != null) {
							bagout.put("ITFA_YONT_CESIT", vrntDesc.getItfaYontemCesidi());
							if (StringUtils.equals(vrntDesc.getItfaYontemCesidi(), SecuritiesConstants.KIYMET_ODEME) ||
									StringUtils.equals(vrntDesc.getItfaYontemCesidi(), SecuritiesConstants.NAKIT_KIYMET_ODEME) ||
									StringUtils.equals(vrntDesc.getItfaYontemCesidi(), SecuritiesConstants.NAKIT_ODEME)) {

								Query<?> query2 = session.createQuery("select vkid from VarantKiymetItfaDetay vkid " +
										"where vkid.varantDescOid = :varantDescOid ");
								query2.setParameter("varantDescOid", vrntDesc.getObjid());
								List resultList = query2.list();
								VarantKiymetItfaDetay detayList = null;

								if (resultList.size() > 0) {
									for (int i = 0; i < resultList.size(); i++) {
										detayList = (VarantKiymetItfaDetay) resultList.get(i);
										bagout.put("DETAY_TABLO", i, "KIYMET_DEGISIM_ORANI", detayList.getRatio().toString());
										bagout.put("DETAY_TABLO", i, "OBJID", detayList.getObjid());
										if (StringUtils.isNotBlank(detayList.getRedemptionIsinOid())) {
											vkidIsin = SecuritiesUtil._getIsin("", detayList.getRedemptionIsinOid());
											bagout.put("DETAY_TABLO", i, "ENDEKS_ISIN", vkidIsin.getIsin());
											bagout.put("DETAY_TABLO", i, "FLAG", "I");
										}
										else if (StringUtils.isNotBlank(detayList.getRedemptionCurrencyOid())) {
											bagout.put("DETAY_TABLO", i, "ENDEKS_ISIN",
													SecuritiesUtil.getCurrCode(detayList.getRedemptionCurrencyOid()).getCurrencyCode());
											bagout.put("DETAY_TABLO", i, "FLAG", "D");
										}
										else if (StringUtils.isNotBlank(detayList.getRedemptionEmtiaOid())) {
											bagout.put("DETAY_TABLO", i, "ENDEKS_ISIN",
													SecuritiesUtil.getDefinedEmtia("", detayList.getRedemptionEmtiaOid()).getEmtiaCode());
											bagout.put("DETAY_TABLO", i, "FLAG", "M");
										}
										else {
											vkidEndeks = SecuritiesUtil._getEndeks("", detayList.getRedemptionEndeksOid());
											bagout.put("DETAY_TABLO", i, "ENDEKS_ISIN", vkidEndeks.getEndeksCode());
											bagout.put("DETAY_TABLO", i, "FLAG", "E");
										}
									}

									if (StringUtils.equals(vrntDesc.getItfaYontemCesidi(), SecuritiesConstants.KIYMET_ODEME)
											|| StringUtils.equals(vrntDesc.getItfaYontemCesidi(), SecuritiesConstants.NAKIT_KIYMET_ODEME)) {
										if (detayList.getDistMbrIdOid() != null) { // dist
																					// mbr
																					// olabilir
																					// yada
																					// olmayabilir
											SP memberSp = SecuritiesUtil.getMember(detayList.getDistMbrIdOid(), "");
											if (memberSp.existsKey("MBR_ID")) {
												String distMbrId = memberSp.getAsString("MBR_ID");
												bagout.put("DIST_MEMBER_ID", distMbrId);
												String distMbrTitle = memberSp.getAsString("MBR_TITLE");
												bagout.put("DIST_MEMBER_TITLE", distMbrTitle);
											}
										}
										if (detayList.getDistAccOid() != null) { // dist
																					// mbr
																					// olabilir
																					// yada
																					// olmayabilir
											SP spAcc = new SP();
											spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
											spAcc.put("OID", detayList.getDistAccOid());
											SP tempSp = ServiceExecuter.execute(spAcc);

											String distAccNo = "";
											if (tempSp.existsKey("ACC_NO")) {
												distAccNo = tempSp.getAsString("ACC_NO");
												bagout.put("DIST_ACCOUNT_NO", distAccNo);
											}
										}
									}
								}
							}
						}
						if (vrntDesc.getKurulKytGecSuresi() != null)
							bagout.put("KURUL_KAYGEC_SURESI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getKurulKytGecSuresi()));

						bagout.put("DEG_FIYAT_MATRIS", vrntDesc.getDegFiyatMatrisi());

						if (vrntDesc.getVarantTipi() != null) {
							bagout.put("VARANT_TIPI", vrntDesc.getVarantTipi().toString());
						}

						if (vrntDesc.getPiyasaYapici() != null) {
							SP mbrSp = ServiceExecuter.execute(new SP()
									.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER)
									.put("OID", vrntDesc.getPiyasaYapici()));
							bagout.put("PIYASA_YAPICI", mbrSp.getAsString("MBR_ID"));
						}

						if (vrntDesc.getOranFlag() != null) {
							bagout.put("ORAN_FLAG", vrntDesc.getOranFlag().toString());
						}

						// VARANT_DESC'den kayıt gelirse UPDATE butonu aktif
						// olsun yoksa inaktif olarak kalsın
						enableUpdate = "T";
					}
				}
				bagout.put("ENABLE_UPDATE", enableUpdate);
			}
			else if (type.equals(SecuritiesConstants.VARANT_NEW)) {
				String itfaYontCesit = inbag.get("ITFA_YONT_CESIT").toString();
				String tableIsin = "";
				String tableKiymetDegisimOrani = "";
				if (inbag.getSize("DETAY_TABLO") > 0) {
					tableIsin = inbag.get("DETAY_TABLO", 0, "ENDEKS_ISIN").toString();
					tableKiymetDegisimOrani = inbag.get("DETAY_TABLO", 0, "KIYMET_DEGISIM_ORANI").toString();
				}
				if (StringUtils.isEmpty(itfaYontCesit))
					ExceptionHandler.throwCSException("Uzlaşı yöntemi zorunlu alandır.");

				if (StringUtils.equals(itfaYontCesit, SecuritiesConstants.KIYMET_ODEME)
						|| StringUtils.equals(itfaYontCesit, SecuritiesConstants.NAKIT_KIYMET_ODEME)
						|| StringUtils.equals(itfaYontCesit, SecuritiesConstants.NAKIT_ODEME)) {
					if (!StringUtils.isEmpty(tableIsin) && StringUtils.isEmpty(tableKiymetDegisimOrani))
						ExceptionHandler.throwCSException("Dayanak Varlık ve Dönüşüm Katsayısı alanlarından biri dolu ise diğeride dolu olmalıdır.");
					if (StringUtils.isEmpty(tableIsin) && !StringUtils.isEmpty(tableKiymetDegisimOrani))
						ExceptionHandler.throwCSException("Dayanak Varlık ve Dönüşüm Katsayısı alanlarından biri dolu ise diğeride dolu olmalıdır.");
				}

				String purpose = SecuritiesConstants.PURPOSE_NEW_VARANT_INFO;
				SPUtil.copyCSBagIntoSP(inbag, spout);
				if (StringUtils.isEmpty(spout.getAsString("ITFA_VADE_TARIHI")) || StringUtils.isEmpty(spout.getAsString("SON_ISLEM_TARIHI")))
					ExceptionHandler.throwCSException("İtfa ödeme tarihi ve son işlem tarihi zorunlu alanlardır.");

				spout.putAll(createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose));
				spout.setServiceName(MksServiceEnum.SECURITIES_TM26_PROCESS_NEW_VARANT);
				ServiceExecuter.execute(spout);

				createSuccessScreenMessage(bagout, spout.getAsString("MESSAGE_ID"));
			}
			else if (type.equals(SecuritiesConstants.VARANT_UPDATE)) {
				String itfaYontCesit = inbag.get("ITFA_YONT_CESIT").toString();
				String tableIsin = "";
				String tableKiymetDegisimOrani = "";
				if (inbag.getSize("DETAY_TABLO") > 0) {
					tableIsin = inbag.get("DETAY_TABLO", 0, "ENDEKS_ISIN").toString();
					tableKiymetDegisimOrani = inbag.get("DETAY_TABLO", 0, "KIYMET_DEGISIM_ORANI").toString();
				}
				if (StringUtils.isEmpty(itfaYontCesit))
					ExceptionHandler.throwCSException("Uzlaşı yöntemi zorunlu alandır.");

				if (StringUtils.equals(itfaYontCesit, SecuritiesConstants.KIYMET_ODEME)
						|| StringUtils.equals(itfaYontCesit, SecuritiesConstants.NAKIT_KIYMET_ODEME)
						|| StringUtils.equals(itfaYontCesit, SecuritiesConstants.NAKIT_ODEME)) {
					if (!StringUtils.isEmpty(tableIsin) && StringUtils.isEmpty(tableKiymetDegisimOrani))
						ExceptionHandler.throwCSException("Dayanak Varlık ve Dönüşüm Katsayısı alanlarından biri dolu ise diğeride dolu olmalıdır.");
					if (StringUtils.isEmpty(tableIsin) && !StringUtils.isEmpty(tableKiymetDegisimOrani))
						ExceptionHandler.throwCSException("Dayanak Varlık ve Dönüşüm Katsayısı alanlarından biri dolu ise diğeride dolu olmalıdır.");
				}

				String purpose = SecuritiesConstants.PURPOSE_UPDATE_VARANT_INFO;
				SPUtil.copyCSBagIntoSP(inbag, spout);
				if (StringUtils.isEmpty(spout.getAsString("ITFA_VADE_TARIHI")) || StringUtils.isEmpty(spout.getAsString("SON_ISLEM_TARIHI")))
					ExceptionHandler.throwCSException("İtfa ödeme tarihi ve son işlem tarihi zorunlu alanlardır.");

				spout.putAll(createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose));
				spout.setServiceName(MksServiceEnum.SECURITIES_TM26_PROCESS_UPDATE_VARANT);
				ServiceExecuter.execute(spout);

				createSuccessScreenMessage(bagout, spout.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return bagout;
	}

}
