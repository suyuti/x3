package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BARIYER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORSA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DAYANAK_VARLIK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DEG_FIYAT_MATRIS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAY_TABLO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HALKA_ARZ_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRAC_NOMINAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_VADE_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITFA_YONT_CESIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_DEGISIM_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KULLANIM_FIYATI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KURUL_KAYGEC_SURESI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAKAVT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORAN_FLAG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PIYASA_YAPICI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SON_ISLEM_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UST_LIMIT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VARANT_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YATARC_KIYM_DEG_ORANI;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_STATUS2;

import java.math.BigDecimal;
import java.util.HashSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.redemption.orm.VarantKiymetItfaDetay;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.MicEndeks;
import tr.com.mkk.ksp.securities.orm.VarantDesc;

@Component(name = MksComponent.Securities)
public class TM26 {

	/**
	 * SECURITIES_TM26_PROCESS_NEW_VARANT
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM26_PROCESS_NEW_VARANT)
	public SP processNewVarant(SP spin) throws KSPException {

		try {
			SecuritiesUtil.checkUserPrivilage(spin.getAsString(PARAM_KEY_SENDER), spin.getAsString(PARAM_KEY_SENDER_MEMBER), spin.getAsString(PARAM_KEY_TYPE), spin.getAsString(PARAM_KEY_PURPOSE));
			
			Session session = HibernateUtil.getSession();
			
			String exchTranDate = spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI);
			String xMarket      = KSPConstants.HISSE_SENEDI_PIYASASI;
			String isinCode     = spin.getAsString(PARAM_KEY_ISIN);
			String mic          = KSPConstants.MICS_XIST;
			Isin isin           = getIsin(isinCode);

			if (!StringUtils.isEmpty((spin.getAsString(PARAM_KEY_BORSA_KODU))))
				chechIsinMic(isinCode);

			checkSettlementDate(exchTranDate, mic, xMarket);
			
			Query<?> query = session.createQuery("select vrntDesc from VarantDesc vrntDesc where vrntDesc.isin.objid = :isinOid and (vrntDesc.opStat = :status or vrntDesc.opStat = :status2) ");
			query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
			query.setParameter(QUERY_PARAM_STATUS  , SecuritiesConstants.OP_STAT_ENTRY);
			query.setParameter(QUERY_PARAM_STATUS2 , SecuritiesConstants.OP_STAT_APPROVE);
			List<?> list = query.list();
			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.TM688_errorCode, "VARANT_DESC listesinde ISIN kodu için İşlem Türü=T-Tanım ve durum kodu GR –Giriş- veya ON -Onay- olan kayıt olmamalıdır.");

			if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI))) {
				MKKDateTime itfaTarihi = new MKKDateTime(spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI));
				if (MKKDateTimeUtil.isBeforeDate(itfaTarihi, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.TM689_errorCode, "İtfa ödeme tarihi güncel tarihten küçük olmamalıdır.");
			}

			if (!spin.existsAndNotEmpty(PARAM_KEY_NAKAVT_TARIHI))
				SecuritiesUtil.checkDateTM008(spin);

			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)), new MKKDateTime(isin.getVadesi()))) 
				throw new KSPException(ErrorConstants.TM590_errorCode, "");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)), new MKKDateTime(isin.getExportDate())))
				throw new KSPException(ErrorConstants.TM595_errorCode, "");

			HashSet<String> hs = new HashSet<>();
			for (int i = 0; i < spin.getSize(PARAM_KEY_DETAY_TABLO); i++) {
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN)) && !StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI))) {
					if (!hs.add(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN)))
						throw new KSPException(ErrorConstants.TM710_errorCode, "Dağıtım karşılığı verilen ISIN/Endeks kodları birbirinden farklı olmalıdır.");
					
					if (isinCode.equals(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN)))
						throw new KSPException(ErrorConstants.H231_errorCode, "ISIN kodu ile Dayanak ISIN farklı olmalıdır.");
				}
			}

			// 1. VARANT_DESC listesine ekrandan girilen bilgiler ile İşlem Türü= T Tanım, durum kodu = GR Giriş olan bir kayıt eklenir.
			VarantDesc vrntDesc = new VarantDesc();
			vrntDesc.setIsin(isin);
			if (spin.existsAndNotBlank(PARAM_KEY_ITFA_VADE_TARIHI))
				vrntDesc.setItfaVadeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI)));
			if (spin.existsAndNotBlank(PARAM_KEY_SON_ISLEM_TARIHI))
				vrntDesc.setSonIslemTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)));
			if (spin.existsAndNotBlank(PARAM_KEY_NAKAVT_TARIHI))
				vrntDesc.setNakavtTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_NAKAVT_TARIHI)));
			if (spin.existsAndNotBlank(PARAM_KEY_HALKA_ARZ_TARIHI))
				vrntDesc.setHalkaArzTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_HALKA_ARZ_TARIHI)));
			if (spin.existsAndNotBlank(PARAM_KEY_IHRAC_NOMINAL))
				vrntDesc.setIhracNominal(new BigDecimal(spin.getAsString(PARAM_KEY_IHRAC_NOMINAL)));
			if (spin.existsAndNotBlank(PARAM_KEY_KULLANIM_FIYATI))
				vrntDesc.setKullanimFiyati(spin.get(PARAM_KEY_KULLANIM_FIYATI).toBigDecimal());
			if (spin.get(PARAM_KEY_UST_LIMIT).toBigDecimal().compareTo(BigDecimal.ZERO) != 0)
				vrntDesc.setUstLimit(spin.get(PARAM_KEY_UST_LIMIT).toBigDecimal());
			if (spin.get(PARAM_KEY_BARIYER).toBigDecimal().compareTo(BigDecimal.ZERO) != 0)
				vrntDesc.setBariyer(spin.get(PARAM_KEY_BARIYER).toBigDecimal());
			
			vrntDesc.setDayanakVarlik(spin.getAsString(PARAM_KEY_DAYANAK_VARLIK));
			if (spin.get(PARAM_KEY_ORAN_FLAG).toBoolean()) {
				vrntDesc.setOranFlag(new BigDecimal(1));
				if (spin.existsAndNotBlank(PARAM_KEY_YATARC_KIYM_DEG_ORANI))
					vrntDesc.setYatArcKiymDegOrani(spin.get(PARAM_KEY_YATARC_KIYM_DEG_ORANI).toBigDecimal());
				else
					vrntDesc.setYatArcKiymDegOrani(null);
			}
			else {
				vrntDesc.setOranFlag(null);
				vrntDesc.setYatArcKiymDegOrani(null);
			}

			String yontemCesidi = spin.getAsString(PARAM_KEY_ITFA_YONT_CESIT);
			vrntDesc.setItfaYontemCesidi(yontemCesidi);

			if (StringUtils.equals(yontemCesidi, SecuritiesConstants.KIYMET_ODEME) || StringUtils.equals(yontemCesidi, SecuritiesConstants.NAKIT_KIYMET_ODEME)) {
				boolean hisseSenediVar = false;
				for (int i = 0; i < spin.getSize(PARAM_KEY_DETAY_TABLO); i++) {
					Isin redIsin = getIsin(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN));
					if (redIsin.getDetClassCode().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI)) {
						hisseSenediVar = true;
						break; // en az bir tane olması yeterli
					}
				}
				
				if (!hisseSenediVar) // dayanak isinlarda hisse senedi yok
					throw new KSPException(ErrorConstants.TM650_errorCode, "Uzlaşı Yöntemi Kıymet Ödeme ve Nakit+Kıymet Ödeme ise Dayanak Varlık alanına en az bir hisse senedi sınıflı ISIN tanımlanmış olmalıdır.");
			}

			if (spin.existsAndNotBlank(PARAM_KEY_KURUL_KAYGEC_SURESI))
				vrntDesc.setKurulKytGecSuresi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_KURUL_KAYGEC_SURESI)));
			
			vrntDesc.setDegFiyatMatrisi(spin.getAsString(PARAM_KEY_DEG_FIYAT_MATRIS));
			if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_VARANT_TIPI)))
				vrntDesc.setVarantTipi(new BigDecimal(spin.getAsString(PARAM_KEY_VARANT_TIPI)));

			if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_PIYASA_YAPICI))) {
				String piyasaYapiciOid = getMbrOid(spin.getAsString(PARAM_KEY_PIYASA_YAPICI));
				vrntDesc.setPiyasaYapici(piyasaYapiciOid);
			}

			if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_ORAN_FLAG))) {
				boolean flag = spin.get(PARAM_KEY_ORAN_FLAG).toBoolean();
				if (flag)
					vrntDesc.setOranFlag(new BigDecimal(1));
				else
					vrntDesc.setOranFlag(null);
			}

			vrntDesc.setOpStat(SecuritiesConstants.OP_STAT_ENTRY);
			vrntDesc.setOpType(SecuritiesConstants.OP_TYPE_DESC);
			vrntDesc.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			vrntDesc.setEntMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
			EntityUtil.saveOrUpdateEntity(vrntDesc);
			
			session.flush();

			// 2. Kıymet Ödemesine ilişkin detay bilgiler girilmişse VARANT_KIYMET_ITFA_DETAYI tablosuna yeni bir kayıt eklenir.
			VarantKiymetItfaDetay vkid = null;
			Isin redIsin = null;
			MicEndeks redEndeks = null;
			String flag = "";

			for (int i = 0; i < spin.getSize(PARAM_KEY_DETAY_TABLO); i++) {
				flag = spin.get(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_FLAG).toString();
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN)) && !StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI))) {

					vkid = new VarantKiymetItfaDetay();
					vkid.setVarantDescOid(vrntDesc.getObjid());
					if (flag.equals("E")) {
						redEndeks = (SecuritiesUtil._getEndeks(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), ""));
						String redEndeksOid = redEndeks.getObjid();
						vkid.setRedemptionEndeksOid(redEndeksOid);
					}
					else if (flag.equals("D")) {
						vkid.setRedemptionCurrencyOid(SecuritiesUtil.getCurrencyOid(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN)));
					}
					else if (flag.equals("M")) {
						vkid.setRedemptionEmtiaOid(SecuritiesUtil.getDefinedEmtia(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), "").getObjid());
					}
					else {
						redIsin = SecuritiesUtil._getIsin(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), "");
						String redIsinOid = redIsin.getObjid();
						vkid.setRedemptionIsinOid(redIsinOid);
					}
					
					vkid.setRatio(spin.get(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI).toBigDecimal());
					
					EntityUtil.saveOrUpdateEntity(vkid);
				}
			}
			
			session.flush();

			// Mesaj BILDIRIM sistemine iletilir.
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * SECURITIES_TM26_PROCESS_UPDATE_VARANT
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM26_PROCESS_UPDATE_VARANT)
	public SP processUpdateVarant(SP spin) throws KSPException {

		SP spout = new SP();
		
		try {
			String from         = spin.existsKey(PARAM_KEY_FROM) ? spin.getAsString(PARAM_KEY_FROM) : "TM26";
			String exchTranDate = spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI);
			String xMarket      = KSPConstants.HISSE_SENEDI_PIYASASI;
			String isinCode     = spin.getAsString(PARAM_KEY_ISIN);
			String mic          = KSPConstants.MICS_XIST;		
			Isin isin           = getIsin(isinCode);
			
			SecuritiesUtil.checkUserPrivilage(spin.getAsString(PARAM_KEY_SENDER), spin.getAsString(PARAM_KEY_SENDER_MEMBER), spin.getAsString(PARAM_KEY_TYPE), spin.getAsString(PARAM_KEY_PURPOSE));

			if (!StringUtils.isEmpty((spin.getAsString(PARAM_KEY_BORSA_KODU))))
				chechIsinMic(isinCode);
			
			checkSettlementDate(exchTranDate, mic, xMarket);

			Session session = HibernateUtil.getSession();
			
			Query<?> query = session.createQuery("select vrntDesc from VarantDesc vrntDesc where vrntDesc.isin.objid = :isinOid and vrntDesc.opStat = :statu ");
			query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
			query.setParameter("statu", SecuritiesConstants.OP_STAT_ENTRY);
			List<?> list = query.list();
			if (!list.isEmpty())
				throw new KSPException(ErrorConstants.TM690_errorCode, "VARANT_DESC listesinde ISIN kodu için İşlem Türü=D-Düzeltme ve durum kodu GR –Giriş- olan kayıt olmamalıdır.");

			if (spin.existsAndNotBlank(PARAM_KEY_ITFA_VADE_TARIHI)) {
				MKKDateTime itfaTarihi = new MKKDateTime(spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI));
				if (MKKDateTimeUtil.isBeforeDate(itfaTarihi, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.TM689_errorCode, "İtfa ödeme tarihi güncel tarihten küçük olmamalıdır.");
			}

			if (!spin.existsAndNotEmpty(PARAM_KEY_NAKAVT_TARIHI))
				SecuritiesUtil.checkDateTM008(spin);

			HashSet<String> hs = new HashSet<>();
			for (int i = 0; i < spin.getSize(PARAM_KEY_DETAY_TABLO); i++) {
				if (spin.existsAndNotEmpty(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN) &&
						spin.existsAndNotEmpty(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI)) {
					if (!hs.add(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN)))
						throw new KSPException(ErrorConstants.TM710_errorCode, "Dağıtım karşılığı verilen ISIN/Endeks kodları birbirinden farklı olmalıdır.");

					if (isinCode.equals(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN)))
						throw new KSPException(ErrorConstants.H231_errorCode, "ISIN kodu ile Dayanak ISIN farklı olmalıdır.");
				}
			}
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)), new MKKDateTime(isin.getVadesi())))
				throw new KSPException(ErrorConstants.TM590_errorCode, "");

			if (MKKDateTimeUtil.isBeforeDate(new MKKDateTime(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)), new MKKDateTime(isin.getExportDate())))
				throw new KSPException(ErrorConstants.TM595_errorCode, "");

			Query<VarantDesc> varantQuery = session.createQuery("select vd from VarantDesc vd where vd.isin.objid = :isinOid and vd.opStat = 'ON' ");
			varantQuery.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
			List<VarantDesc> varantList = varantQuery.list();
			VarantDesc vrntDescOld = null;
			if (!varantList.isEmpty())
				vrntDescOld = varantList.get(0);

			// 1. VARANT_DESC listesine ekrandan girilen bilgiler ile İşlem Türü= D- Düzeltme, durum kodu = GR Giriş olan bir kayıt eklenir
			VarantDesc vrntDesc = new VarantDesc();
			vrntDesc.setIsin(isin);
			if ("TM26_CSV".equals(from)) {
				if (!spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI).equals("")) {
					vrntDesc.setItfaVadeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI)));
				}
				else if (spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI).equals("") && null != vrntDescOld.getItfaVadeTarihi()) {
					vrntDesc.setItfaVadeTarihi(vrntDescOld.getItfaVadeTarihi());
				}

				if (!spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI).equals("")) {
					vrntDesc.setSonIslemTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)));
				}
				else if (spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI).equals("") && null != vrntDescOld.getSonIslemTarihi()) {
					vrntDesc.setSonIslemTarihi(vrntDescOld.getSonIslemTarihi());
				}

				if (!spin.getAsString(PARAM_KEY_NAKAVT_TARIHI).equals("")) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_NAKAVT_TARIHI))) {
						vrntDesc.setNakavtTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_NAKAVT_TARIHI)));
					}
				}
				else if (spin.getAsString(PARAM_KEY_NAKAVT_TARIHI).equals("") && null != vrntDescOld.getNakavtTarihi()) {
					vrntDesc.setNakavtTarihi(vrntDescOld.getNakavtTarihi());
				}

				if (!spin.getAsString(PARAM_KEY_HALKA_ARZ_TARIHI).equals("")) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_HALKA_ARZ_TARIHI))) {
						vrntDesc.setHalkaArzTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_HALKA_ARZ_TARIHI)));
					}
				}
				else if (spin.getAsString(PARAM_KEY_HALKA_ARZ_TARIHI).equals("") && null != vrntDescOld.getHalkaArzTarihi()) {
					vrntDesc.setHalkaArzTarihi(vrntDescOld.getHalkaArzTarihi());
				}

				if (!spin.getAsString(PARAM_KEY_IHRAC_NOMINAL).equals("")) {
					vrntDesc.setIhracNominal(new BigDecimal(spin.getAsString(PARAM_KEY_IHRAC_NOMINAL)));
				}
				else if (spin.getAsString(PARAM_KEY_IHRAC_NOMINAL).equals("") && null != vrntDescOld.getIhracNominal()) {
					vrntDesc.setIhracNominal(vrntDescOld.getIhracNominal());
				}

				if (!spin.getAsString(PARAM_KEY_KULLANIM_FIYATI).equals("")) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_KULLANIM_FIYATI))) {
						vrntDesc.setKullanimFiyati(new BigDecimal(spin.getAsString(PARAM_KEY_KULLANIM_FIYATI)));
					}
				}
				else if (spin.getAsString(PARAM_KEY_KULLANIM_FIYATI).equals("") && null != vrntDescOld.getKullanimFiyati()) {
					vrntDesc.setKullanimFiyati(vrntDescOld.getKullanimFiyati());
				}

				if (!spin.getAsString(PARAM_KEY_BARIYER).equals("")) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_BARIYER))) {
						vrntDesc.setBariyer(new BigDecimal(spin.getAsString(PARAM_KEY_BARIYER)));
					}
				}
				else if (spin.getAsString(PARAM_KEY_BARIYER).equals("") && null != vrntDescOld.getBariyer()) {
					vrntDesc.setBariyer(vrntDescOld.getBariyer());
				}

				if (!spin.getAsString(PARAM_KEY_UST_LIMIT).equals("")) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_UST_LIMIT))) {
						vrntDesc.setUstLimit(new BigDecimal(spin.getAsString(PARAM_KEY_UST_LIMIT)));
					}
				}
				else if (spin.getAsString(PARAM_KEY_UST_LIMIT).equals("") && null != vrntDescOld.getUstLimit()) {
					vrntDesc.setUstLimit(vrntDescOld.getUstLimit());
				}

				if (!spin.getAsString(PARAM_KEY_DAYANAK_VARLIK).equals("")) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_DAYANAK_VARLIK))) {
						vrntDesc.setDayanakVarlik(spin.getAsString(PARAM_KEY_DAYANAK_VARLIK));
					}
				}
				else if (spin.getAsString(PARAM_KEY_DAYANAK_VARLIK).equals("") && null != vrntDescOld.getDayanakVarlik()) {
					vrntDesc.setDayanakVarlik(vrntDescOld.getDayanakVarlik());
				}

				if (!spin.getAsString(PARAM_KEY_YATARC_KIYM_DEG_ORANI).equals("")) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_YATARC_KIYM_DEG_ORANI))) {
						vrntDesc.setYatArcKiymDegOrani(new BigDecimal(spin.getAsString(PARAM_KEY_YATARC_KIYM_DEG_ORANI)));
					}
				}
				else if (spin.getAsString(PARAM_KEY_YATARC_KIYM_DEG_ORANI).equals("") && null != vrntDescOld.getYatArcKiymDegOrani()) {
					vrntDesc.setYatArcKiymDegOrani(vrntDescOld.getYatArcKiymDegOrani());
				}

				if (!"".equals(spin.getAsString(PARAM_KEY_ITFA_YONT_CESIT))) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_ITFA_YONT_CESIT))) {
						vrntDesc.setItfaYontemCesidi(spin.getAsString(PARAM_KEY_ITFA_YONT_CESIT));
					}
				}
				else if ("".equals(spin.getAsString(PARAM_KEY_ITFA_YONT_CESIT)) && null != vrntDescOld.getItfaYontemCesidi()) {
					vrntDesc.setItfaYontemCesidi(vrntDescOld.getItfaYontemCesidi());
				}

				if (!spin.getAsString(PARAM_KEY_KURUL_KAYGEC_SURESI).equals("")) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_KURUL_KAYGEC_SURESI))) {
						vrntDesc.setKurulKytGecSuresi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_KURUL_KAYGEC_SURESI)));
					}
				}
				else if (spin.getAsString(PARAM_KEY_KURUL_KAYGEC_SURESI).equals("") && null != vrntDescOld.getKurulKytGecSuresi()) {
					vrntDesc.setKurulKytGecSuresi(vrntDescOld.getKurulKytGecSuresi());
				}

				if (!"".equals(spin.getAsString(PARAM_KEY_DEG_FIYAT_MATRIS))) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_DEG_FIYAT_MATRIS)))
						vrntDesc.setDegFiyatMatrisi(spin.getAsString(PARAM_KEY_DEG_FIYAT_MATRIS));
				}
				else if ("".equals(spin.getAsString(PARAM_KEY_DEG_FIYAT_MATRIS)) && null != vrntDescOld.getDegFiyatMatrisi()) {
					vrntDesc.setDegFiyatMatrisi(vrntDescOld.getDegFiyatMatrisi());
				}

				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_VARANT_TIPI))) {
					if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_VARANT_TIPI))) {
						vrntDesc.setVarantTipi(new BigDecimal(spin.getAsString(PARAM_KEY_VARANT_TIPI)));
					}
				}
				else if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_VARANT_TIPI)) && null != vrntDescOld.getVarantTipi()) {
					vrntDesc.setVarantTipi(vrntDescOld.getVarantTipi());
				}
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_PIYASA_YAPICI))) {
					String piyasaYapiciOid = getMbrOid(spin.getAsString(PARAM_KEY_PIYASA_YAPICI));
					vrntDesc.setPiyasaYapici(piyasaYapiciOid);
				}
				else if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_PIYASA_YAPICI)) && null != vrntDescOld.getPiyasaYapici()) {
					vrntDesc.setPiyasaYapici(vrntDescOld.getPiyasaYapici());
				}
			}
			else if ("TM26".equals(from)) {
				if (spin.existsAndNotBlank(PARAM_KEY_ITFA_VADE_TARIHI))
					vrntDesc.setItfaVadeTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_ITFA_VADE_TARIHI)));
				if (spin.existsAndNotBlank(PARAM_KEY_SON_ISLEM_TARIHI))
					vrntDesc.setSonIslemTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_SON_ISLEM_TARIHI)));
				if (spin.existsAndNotBlank(PARAM_KEY_NAKAVT_TARIHI))
					vrntDesc.setNakavtTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_NAKAVT_TARIHI)));
				if (spin.existsAndNotBlank(PARAM_KEY_HALKA_ARZ_TARIHI))
					vrntDesc.setHalkaArzTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_HALKA_ARZ_TARIHI)));
				if (spin.existsAndNotBlank(PARAM_KEY_IHRAC_NOMINAL))
					vrntDesc.setIhracNominal(spin.get(PARAM_KEY_IHRAC_NOMINAL).toBigDecimal());
				if (spin.existsAndNotBlank(PARAM_KEY_KULLANIM_FIYATI))
					vrntDesc.setKullanimFiyati(spin.get(PARAM_KEY_KULLANIM_FIYATI).toBigDecimal());
				if (spin.get(PARAM_KEY_UST_LIMIT).toBigDecimal().compareTo(BigDecimal.ZERO) != 0)
					vrntDesc.setUstLimit(spin.get(PARAM_KEY_UST_LIMIT).toBigDecimal());
				if (spin.get(PARAM_KEY_BARIYER).toBigDecimal().compareTo(BigDecimal.ZERO) != 0)
					vrntDesc.setBariyer(spin.get(PARAM_KEY_BARIYER).toBigDecimal());
				
				vrntDesc.setDayanakVarlik(spin.getAsString(PARAM_KEY_DAYANAK_VARLIK));

				if (spin.get(PARAM_KEY_ORAN_FLAG).toBoolean()) {
					vrntDesc.setOranFlag(new BigDecimal(1));
					if (spin.existsAndNotBlank(PARAM_KEY_YATARC_KIYM_DEG_ORANI))
						vrntDesc.setYatArcKiymDegOrani(spin.get(PARAM_KEY_YATARC_KIYM_DEG_ORANI).toBigDecimal());
					else
						vrntDesc.setYatArcKiymDegOrani(null);
				}
				else {
					vrntDesc.setOranFlag(null);
					vrntDesc.setYatArcKiymDegOrani(null);
				}

				String yontemCesidi = spin.getAsString(PARAM_KEY_ITFA_YONT_CESIT);
				vrntDesc.setItfaYontemCesidi(yontemCesidi);
				if (StringUtils.equals(yontemCesidi, SecuritiesConstants.KIYMET_ODEME) || StringUtils.equals(yontemCesidi, SecuritiesConstants.NAKIT_KIYMET_ODEME)) {
					boolean hisseSenediVar = false;
					for (int i = 0; i < spin.getSize(PARAM_KEY_DETAY_TABLO); i++) {
						Isin redIsin = getIsin(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN));
						if (redIsin.getDetClassCode().equals(SecuritiesConstants.SECURITY_TYPE_HISSE_SENEDI)) {
							hisseSenediVar = true;
							break; // en az bir tane olması yeterli
						}
					}
					
					if (!hisseSenediVar) // dayanak isinlarda hisse senedi yok
						throw new KSPException(ErrorConstants.TM650_errorCode, "Uzlaşı Yöntemi Kıymet Ödeme ve Nakit+Kıymet Ödeme ise Dayanak Varlık alanına en az bir hisse senedi sınıflı ISIN tanımlanmış olmalıdır.");
				}

				if (spin.existsAndNotBlank(PARAM_KEY_KURUL_KAYGEC_SURESI))
					vrntDesc.setKurulKytGecSuresi(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString(PARAM_KEY_KURUL_KAYGEC_SURESI)));
				
				vrntDesc.setDegFiyatMatrisi(spin.getAsString(PARAM_KEY_DEG_FIYAT_MATRIS));
				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_VARANT_TIPI)))
					vrntDesc.setVarantTipi(new BigDecimal(spin.getAsString(PARAM_KEY_VARANT_TIPI)));

				if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_PIYASA_YAPICI))) {
					String piyasaYapiciOid = getMbrOid(spin.getAsString(PARAM_KEY_PIYASA_YAPICI));
					vrntDesc.setPiyasaYapici(piyasaYapiciOid);
				}
			}

			vrntDesc.setOpStat(SecuritiesConstants.OP_STAT_ENTRY);
			vrntDesc.setOpType(SecuritiesConstants.OP_TYPE_UPDATE);
			vrntDesc.setEntMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
			EntityUtil.saveOrUpdateEntity(vrntDesc);
			session.flush();

			Isin redIsin = null;
			MicEndeks redEndeks = null;
			String flag = null;
			if (spin.getSize(PARAM_KEY_DETAY_TABLO) > 0 ) {

				SP userSP = new SP();  
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP.put(PARAM_KEY_USER_CODE, spin.getAsString(PARAM_KEY_SENDER));
				userSP = ServiceExecuter.execute(userSP);
				
				String userType = userSP.getAsString(PARAM_KEY_USER_TYPE);
				
				// 2. Kıymet Ödemesine ilişkin detay bilgiler girilerek güncelleme yapılmışsa VARANT_KIYMET_ITFA_DETAYI tablosuna yeni kayıt eklenir.
				VarantKiymetItfaDetay vkid = null;
				VarantKiymetItfaDetay vkidOld = null;
				for (int i = 0; i < spin.getSize(PARAM_KEY_DETAY_TABLO); i++) {
					if (StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_OBJID))) {
						// yeni kayıt eklenmiş
						if (!StringUtils.equals(KSPConstants.MKK_KULLANICISI, userType))
							throw new KSPException(ErrorConstants.TM037_errorCode, "");
						else {
							vkid = new VarantKiymetItfaDetay();
							vkid.setVarantDescOid(vrntDesc.getObjid());
							if (spin.existsAndNotEmpty(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN) &&
									spin.existsAndNotEmpty(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI)) {
								flag = spin.get(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_FLAG).toString();
								if (flag.equals("E")) {
									redEndeks = (SecuritiesUtil._getEndeks(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), ""));
									String redEndeksOid = redEndeks.getObjid();
									vkid.setRedemptionEndeksOid(redEndeksOid);
								}
								else if (flag.equals("D")) {
									vkid.setRedemptionCurrencyOid(SecuritiesUtil.getCurrencyOid(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN)));
								}
								else if (flag.equals("M")) {
									vkid.setRedemptionEmtiaOid(SecuritiesUtil.getDefinedEmtia(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), "").getObjid());
								}
								else {
									redIsin = SecuritiesUtil._getIsin(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), "");
									String redIsinOid = redIsin.getObjid();
									vkid.setRedemptionIsinOid(redIsinOid);
								}
							}
							if (spin.existsAndNotEmpty(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI))
								vkid.setRatio(spin.get(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI).toBigDecimal());
							else
								vkid.setRatio(new BigDecimal(0));

							EntityUtil.saveOrUpdateEntity(vkid);
						}
					}
					else {
						vkidOld = session.get(VarantKiymetItfaDetay.class, spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_OBJID));

						vkid = new VarantKiymetItfaDetay();
						vkid.setVarantDescOid(vrntDesc.getObjid());
						if (!StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN))
								&& !StringUtils.isEmpty(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI))) {
							flag = spin.get(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_FLAG).toString();
							if (flag.equals("E")) {
								redEndeks = (SecuritiesUtil._getEndeks(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), ""));
								String redEndeksOid = redEndeks.getObjid();
								if (!StringUtils.equals(vkidOld.getRedemptionEndeksOid(), redEndeksOid)) {
									if (StringUtils.equals(KSPConstants.MKK_KULLANICISI, userType))
										vkid.setRedemptionEndeksOid(redEndeksOid);
									else
										throw new KSPException(ErrorConstants.TM037_errorCode, "");
								}
								else
									vkid.setRedemptionEndeksOid(redEndeksOid);

							}
							else if (flag.equals("D")) {
								String currencyOid = SecuritiesUtil.getCurrencyOid(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN));

								if (!(StringUtils.equals(vkidOld.getRedemptionCurrencyOid(), currencyOid))) {
									if (StringUtils.equals(KSPConstants.MKK_KULLANICISI, userType))
										vkid.setRedemptionCurrencyOid(currencyOid);
									else
										throw new KSPException(ErrorConstants.TM037_errorCode, "");
								}
								else
									vkid.setRedemptionCurrencyOid(currencyOid);
							}
							else if (flag.equals("M")) {
								String emtia = SecuritiesUtil.getDefinedEmtia(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), "").getObjid();
								if (!StringUtils.equals(vkidOld.getRedemptionEmtiaOid(), emtia)) {
									if (StringUtils.equals(KSPConstants.MKK_KULLANICISI, userType))
										vkid.setRedemptionEmtiaOid(emtia);
									else
										throw new KSPException(ErrorConstants.TM037_errorCode, "");
								}
								else
									vkid.setRedemptionEmtiaOid(emtia);
							}
							else {
								redIsin = SecuritiesUtil._getIsin(spin.getAsString(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_ENDEKS_ISIN), "");
								String redIsinOid = redIsin.getObjid();
								if (!StringUtils.equals(vkidOld.getRedemptionIsinOid(), redIsinOid)) {
									if (StringUtils.equals(KSPConstants.MKK_KULLANICISI, userType))
										vkid.setRedemptionIsinOid(redIsinOid);
									else
										throw new KSPException(ErrorConstants.TM037_errorCode, "");
								}
								else
									vkid.setRedemptionIsinOid(redIsinOid);

							}
						}
						
						vkid.setRatio(spin.get(PARAM_KEY_DETAY_TABLO, i, PARAM_KEY_KIYMET_DEGISIM_ORANI).toBigDecimal());
						vkid.setDistAccOid(vkidOld.getDistAccOid());
						vkid.setDistMbrIdOid(vkidOld.getDistMbrIdOid());
						EntityUtil.saveOrUpdateEntity(vkid);
					}
				}
				
				session.flush();
			}

			// Mesaj BILDIRIM sistemine iletilir.
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		
		return spout;
	}
	
	private static Isin getIsin(String isinCode) throws KSPException {
		Isin isin = SecuritiesUtil._getIsin(isinCode, "");
		if (isin == null)
			throw new KSPException(ErrorConstants.H049_errorCode, "Isin kodu tanımlı olmalıdır.");
		
		return isin;
	}
	
	private static String getMbrOid(String mbrId) throws KSPException {
		String mbrOid = SecuritiesUtil.getMember("", mbrId).getAsStringNotFound(PARAM_KEY_MBR_OID);
		if (mbrOid == null)
			throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");

		return mbrOid;
	}
	
	private static void chechIsinMic(String isinCode) throws KSPException {
		SP isinsMic = ServiceExecuter.execute(new SP()
				.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
				.put(PARAM_KEY_ISIN, isinCode)
				.put(PARAM_KEY_MIC, KSPConstants.MICS_XIST));
		
		if (!isinsMic.existsKey(PARAM_KEY_ISIN_MIC_OID))
			throw new KSPException(ErrorConstants.H010_errorCode, "ISIN + MIC kodu, MENKUL KIYMET listesinde bulunmalıdır.");
	}
	
	private static void checkSettlementDate(String exchTranDate, String mic, String xMarket) throws KSPException {
		if (!SettlementCalendarUtil.isExchangeDateDefined(exchTranDate, mic, xMarket)) {
			throw new KSPException(ErrorConstants.TM749_errorCode, "Son İşlem Tarihi Takas Günü olmalıdır.");
		}
	}
}