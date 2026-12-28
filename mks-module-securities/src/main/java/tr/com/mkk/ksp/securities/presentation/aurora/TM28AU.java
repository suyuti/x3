package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.redemption.orm.VarantKiymetItfaDetay;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.MicEndeks;
import tr.com.mkk.ksp.securities.orm.VarantDesc;

public class TM28AU extends AuroraScreenUI {

	/**
	 * SECURITIES_VARANT_TM28_DETAIL_CONTROL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.SECURITIES_VARANT_TM28_DETAIL_CONTROL, messagePurpose = AuroraPurposeEnum.PURPOSE_SECURITIES_VARANT_TM28_DETAIL_CONTROL)
 public static CSBag controlVarantExistDetail(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();
		boolean exist = false;
		try {
			session = HibernateUtil.getSession();
			int selectedRow = Integer.parseInt(inbag.get("SATIR").toString());
			String vdObjid = inbag.get("GUNC_LIST", selectedRow, "OBJID").toString();
			Query<VarantKiymetItfaDetay> query2 = session.createQuery("select vkid from VarantKiymetItfaDetay vkid where vkid.varantDescOid = :varantDescOid ");
			query2.setParameter("varantDescOid", vdObjid);
			List<VarantKiymetItfaDetay> resultList = query2.list();
			if (resultList.size() > 0) {
				exist = true;
				bagout.put("DETAY", exist);

				VarantKiymetItfaDetay detayList = null;
				Isin vkidIsin = null;
				MicEndeks vkidEndeks = null;

				for (int i = 0; i < resultList.size(); i++) {
					detayList = resultList.get(i);
					bagout.put("DETAY_TABLO", i, "KIYMET_DEGISIM_ORANI", detayList.getRatio().toString());
					if (StringUtils.isNotBlank(detayList.getRedemptionIsinOid())) {
						vkidIsin = SecuritiesUtil._getIsin("", detayList.getRedemptionIsinOid());
						bagout.put("DETAY_TABLO", i, "ISIN", vkidIsin.getIsin());
						bagout.put("DETAY_TABLO", i, "FLAG", "I");
					}
					else if (StringUtils.isNotBlank(detayList.getRedemptionCurrencyOid())) {
						bagout.put("DETAY_TABLO", i, "ISIN", SecuritiesUtil.getCurrCode(detayList.getRedemptionCurrencyOid()).getCurrencyCode());
						bagout.put("DETAY_TABLO", i, "FLAG", "D");
					}
					else if (StringUtils.isNotBlank(detayList.getRedemptionEmtiaOid())) {
						bagout.put("DETAY_TABLO", i, "ISIN", SecuritiesUtil.getDefinedEmtia("", detayList.getRedemptionEmtiaOid()).getEmtiaCode());
						bagout.put("DETAY_TABLO", i, "FLAG", "M");
					}
					else if (StringUtils.isNotBlank(detayList.getRedemptionEndeksOid())) {
						vkidEndeks = SecuritiesUtil._getEndeks("", detayList.getRedemptionEndeksOid());
						bagout.put("DETAY_TABLO", i, "ISIN", vkidEndeks.getEndeksCode());
						bagout.put("DETAY_TABLO", i, "FLAG", "E");
					}

				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}

	/**
	 * SECURITIES_VARANT_TM28_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_SECURITIES_VARANT_TM28_PROCESS)
 public static CSBag varantApproveCancelProcess(CSBag inbag) throws CSException {
		CSBag bagout = new CSBag();
		SP spout = new SP();

		String type = inbag.get("PROCESS_TYPE").toString();
		try {
			if (type.equals(SecuritiesConstants.VARANT_LOAD)) {
				bagout = getVarant(KSPConstants.OP_STAT_GIRIS, null, false);

				// Pagination parameters
				setPaginationParams(bagout, "TM28_PAGE_SIZE", "TM28_MAX_ROW_COUNT", "TM28_SELECT_ALL_ALLOWED");
			}
			else if (type.equals("COMPARE")) {
				bagout = compareValues(inbag);
			}
			else {
				String purpose = "";
				if (type.equals(SecuritiesConstants.VARANT_APPROVE))
					purpose = SecuritiesConstants.PURPOSE_APPROVE_VARANT_INFO;
				else if (type.equals(SecuritiesConstants.VARANT_CANCEL))
					purpose = SecuritiesConstants.PURPOSE_CANCEL_VARANT_INFO;
				else
					ExceptionHandler.throwCSException("İşlem Tanımsız.");

				SP messageSP = createMessage(inbag, KSPConstants.KIYMET_TANIMLAMA, purpose);
				boolean selected = false;

				for (int i = 0; i < inbag.getSize("GUNC_LIST"); i++) {
					if (inbag.get("GUNC_LIST", i, "SELECTION").toString().equals("1")) {
						selected = true;
						spout.clear();
						CSBag cBag = new CSBag();
						cBag.put("SATIR", i);
						cBag.put("GUNC_LIST", i, "OBJID", inbag.get("GUNC_LIST", i, "OBJID").toString());
						cBag = controlVarantExistDetail(cBag);
						SPUtil.copyCSBagIntoSP(cBag, spout);
						spout.putAll(messageSP);
						spout.put("VARANT_OBJID", inbag.get("GUNC_LIST", i, "OBJID").toString());
						spout.put("IHRACCI_UYE", inbag.get("GUNC_LIST", i, "IHRACCI_UYE").toString());
						spout.put("ISIN", inbag.get("GUNC_LIST", i, "ISIN").toString());
						spout.put("KIYMET_ADI", inbag.get("GUNC_LIST", i, "KIYMET_ADI").toString());
						spout.put("OP_TYPE", inbag.get("GUNC_LIST", i, "OP_TYPE").toString());
						spout.put("KIYMET_TURU", inbag.get("GUNC_LIST", i, "KIYMET_TURU").toString());
						spout.put("BORSA_KODU", inbag.get("GUNC_LIST", i, "BORSA_KODU").toString());
						spout.put("ITFA_VADE_TARIHI", inbag.get("GUNC_LIST", i, "ITFA_VADE_TARIHI").toString());
						spout.put("HALKA_ARZ_TARIHI", inbag.get("GUNC_LIST", i, "HALKA_ARZ_TARIHI").toString());
						spout.put("IHRAC_NOMINAL", inbag.get("GUNC_LIST", i, "IHRAC_NOMINAL").toString());
						spout.put("SON_ISLEM_TARIHI", inbag.get("GUNC_LIST", i, "SON_ISLEM_TARIHI").toString());
						spout.put("NAKAVT_TARIHI", inbag.get("GUNC_LIST", i, "NAKAVT_TARIHI").toString());
						spout.put("KULLANIM_FIYATI", inbag.get("GUNC_LIST", i, "KULLANIM_FIYATI").toString());
						spout.put("BARIYER", inbag.get("GUNC_LIST", i, "BARIYER").toString());
						spout.put("UST_LIMIT", inbag.get("GUNC_LIST", i, "UST_LIMIT").toString());
						spout.put("DAYANAK_VARLIK", inbag.get("GUNC_LIST", i, "DAYANAK_VARLIK").toString());
						spout.put("YATARC_KIYM_DEG_ORANI", inbag.get("GUNC_LIST", i, "YATARC_KIYM_DEG_ORANI").toString());
						spout.put("KURUL_KAYGEC_SURESI", inbag.get("GUNC_LIST", i, "KURUL_KAYGEC_SURESI").toString());
						spout.put("ITFA_YONT_CESIT", inbag.get("GUNC_LIST", i, "ITFA_YONT_CESIT").toString());
						spout.put("PIYASA_YAPICI", inbag.get("GUNC_LIST", i, "PIYASA_YAPICI").toString());
						if (inbag.get("GUNC_LIST", i, "VARANT_TIPI").toString().equals("Amerikan Tipi")) {
							spout.put("VARANT_TIPI", "1");
						}
						if (inbag.get("GUNC_LIST", i, "VARANT_TIPI").toString().equals("Avrupa Tipi")) {
							spout.put("VARANT_TIPI", "2");
						}
						spout.put("DEG_FIYAT_MATRIS", inbag.get("GUNC_LIST", i, "DEG_FIYAT_MATRIS").toString());
						spout.put("MSG_FUNCTION", SecuritiesConstants.PURPOSE_TM28_VARANT_TANIMLAMA_GUNCELLEME_ONAY);
						spout.put("CFI", inbag.get("GUNC_LIST", i, "CFI").toString());
						if (type.equals("APPROVE"))
							spout.setServiceName(MksServiceEnum.SECURITIES_TM28_PROCESS_APPROVE_VARANT);
						else if (type.equals("CANCEL"))
							spout.setServiceName(MksServiceEnum.SECURITIES_TM28_PROCESS_CANCEL_VARANT);
						ServiceExecuter.execute(spout);
					}
				}
				if (selected) {
					createSuccessScreenMessage(bagout, spout.getAsString("MESSAGE_ID"));
				}
				else {
					createScreenMessage(bagout, "İşlem yapılması için en az bir kayıt seçilmelidir.");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return bagout;
	}

	private static CSBag compareValues(CSBag inbag) throws Exception, KSPException, CSException {
		CSBag candidate = getVarant(KSPConstants.OP_STAT_GIRIS, inbag.get("ISIN").toString(), true);
		candidate.put("GUNC_LIST", 0, "ESKI_YENI", "YENİ");
		CSBag current = getVarant(KSPConstants.OP_STAT_ONAY, inbag.get("ISIN").toString(), true);
		current.put("GUNC_LIST", 0, "ESKI_YENI", "ESKİ");

		CSBag bagout = new CSBag();

		addFormattedValuesIntoBag(bagout, "OBJID", current, candidate);
		addFormattedValuesIntoBag(bagout, "ISIN", current, candidate);
		addFormattedValuesIntoBag(bagout, "KIYMET_ADI", current, candidate);
		addFormattedValuesIntoBag(bagout, "KIYMET_TURU", current, candidate);
		addFormattedValuesIntoBag(bagout, "VARANT_TIPI", current, candidate);
		addFormattedValuesIntoBag(bagout, "IHRACCI_UYE", current, candidate);
		addFormattedValuesIntoBag(bagout, "PIYASA_YAPICI", current, candidate);
		addFormattedValuesIntoBag(bagout, "BORSA_KODU", current, candidate);
		addFormattedValuesIntoBag(bagout, "ITFA_VADE_TARIHI", current, candidate);
		addFormattedValuesIntoBag(bagout, "ITFA_YONT_CESIT", current, candidate);
		addFormattedValuesIntoBag(bagout, "HALKA_ARZ_TARIHI", current, candidate);
		addFormattedValuesIntoBag(bagout, "IHRAC_NOMINAL", current, candidate);
		addFormattedValuesIntoBag(bagout, "SON_ISLEM_TARIHI", current, candidate);
		addFormattedValuesIntoBag(bagout, "NAKAVT_TARIHI", current, candidate);
		addFormattedValuesIntoBag(bagout, "KULLANIM_FIYATI", current, candidate);
		addFormattedValuesIntoBag(bagout, "BARIYER", current, candidate);
		addFormattedValuesIntoBag(bagout, "UST_LIMIT", current, candidate);
		addFormattedValuesIntoBag(bagout, "DAYANAK_VARLIK", current, candidate);
		addFormattedValuesIntoBag(bagout, "YATARC_KIYM_DEG_ORANI", current, candidate);
		addFormattedValuesIntoBag(bagout, "KURUL_KAYGEC_SURESI", current, candidate);
		addFormattedValuesIntoBag(bagout, "DEG_FIYAT_MATRIS", current, candidate);
		addFormattedValuesIntoBag(bagout, "ESKI_YENI", current, candidate);

		return bagout;
	}

	@SuppressWarnings("unchecked")
	private static CSBag getVarant(String opStat, String isinCode, boolean returnFirst) throws Exception, KSPException, CSException {
		String senderMbrID = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

		Session session = HibernateUtil.getSession();

		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("select vrntDesc from VarantDesc vrntDesc ");
		queryBuilder.append(" where vrntDesc.opStat = :opStat ");
		if (StringUtils.isNotBlank(isinCode))
			queryBuilder.append("and vrntDesc.isin.isin = :isinCode ");
		
		if (!KSPConstants.MKK_CODE.equals(senderMbrID))
			queryBuilder.append(" and vrntDesc.isin.mbrIdOid = :senderMbrOid ");

		CSBag bagout = new CSBag();
		Query<VarantDesc> query = session.createQuery(queryBuilder.toString());
		query.setReadOnly(true);
		// Ilk kaydi dönüyoruz
		if (returnFirst)
			query.setMaxResults(1);

		query.setParameter("opStat", opStat);

		if (StringUtils.isNotBlank(isinCode))
			query.setParameter("isinCode", isinCode);

		if (!KSPConstants.MKK_CODE.equals(senderMbrID))
			query.setParameter("senderMbrOid", new MemberModel().findByMbrId(senderMbrID).getObjid());

		List<VarantDesc> list = query.list();
		int index = 0;
		SP isinsMic = null;
		for (VarantDesc vrntDesc : list) {
			isinsMic = ServiceExecuter.execute(new SP()
			        .setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
			        .put("ISIN", vrntDesc.getIsin().getIsin())
			        .put("MIC", KSPConstants.MICS_XIST));

			if (isinsMic.existsKey("ISIN_MIC_OID")) {
				bagout.put("GUNC_LIST", index, "OBJID", vrntDesc.getObjid());
				bagout.put("GUNC_LIST", index, "ISIN", vrntDesc.getIsin().getIsin());
				bagout.put("GUNC_LIST", index, "ISIN_OID", vrntDesc.getIsin().getObjid());

				if (vrntDesc.getOpType().equals("T"))
					bagout.put("GUNC_LIST", index, "OP_TYPE", "T");
				else
					bagout.put("GUNC_LIST", index, "OP_TYPE", "D");

				bagout.put("GUNC_LIST", index, "KIYMET_ADI", vrntDesc.getIsin().getIsinDesc());
				bagout.put("GUNC_LIST", index, "KIYMET_TURU", vrntDesc.getIsin().getDetClassCode());

				if (vrntDesc.getVarantTipi() != null) {
					if (vrntDesc.getVarantTipi().intValue() == 1)
						bagout.put("GUNC_LIST", index, "VARANT_TIPI", "Amerikan Tipi");
					else if (vrntDesc.getVarantTipi().intValue() == 2)
						bagout.put("GUNC_LIST", index, "VARANT_TIPI", "Avrupa Tipi");
				}

				if (vrntDesc.getIsin().getMbrIdOid() != null)
					bagout.put("GUNC_LIST", index, "IHRACCI_UYE", getMemberId(vrntDesc.getIsin().getMbrIdOid()));

				if (vrntDesc.getPiyasaYapici() != null)
					bagout.put("GUNC_LIST", index, "PIYASA_YAPICI", getMemberId(vrntDesc.getPiyasaYapici()));

				bagout.put("GUNC_LIST", index, "BORSA_KODU", isinsMic.getAsString("EXCH_CODE"));
				bagout.put("GUNC_LIST", index, "DAYANAK_VARLIK", vrntDesc.getDayanakVarlik());
				bagout.put("GUNC_LIST", index, "ITFA_YONT_CESIT", vrntDesc.getItfaYontemCesidi());
				bagout.put("GUNC_LIST", index, "DEG_FIYAT_MATRIS", vrntDesc.getDegFiyatMatrisi());

				if (vrntDesc.getItfaVadeTarihi() != null)
					bagout.put("GUNC_LIST", index, "ITFA_VADE_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getItfaVadeTarihi()));

				if (vrntDesc.getHalkaArzTarihi() != null)
					bagout.put("GUNC_LIST", index, "HALKA_ARZ_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getHalkaArzTarihi()));

				if (vrntDesc.getIhracNominal() != null)
					bagout.put("GUNC_LIST", index, "IHRAC_NOMINAL", vrntDesc.getIhracNominal().toString());

				if (vrntDesc.getSonIslemTarihi() != null)
					bagout.put("GUNC_LIST", index, "SON_ISLEM_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getSonIslemTarihi()));

				if (vrntDesc.getNakavtTarihi() != null)
					bagout.put("GUNC_LIST", index, "NAKAVT_TARIHI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getNakavtTarihi()));

				if (vrntDesc.getKullanimFiyati() != null)
					bagout.put("GUNC_LIST", index, "KULLANIM_FIYATI", vrntDesc.getKullanimFiyati().toString());

				if (vrntDesc.getBariyer() != null)
					bagout.put("GUNC_LIST", index, "BARIYER", vrntDesc.getBariyer().toString());

				if (vrntDesc.getUstLimit() != null)
					bagout.put("GUNC_LIST", index, "UST_LIMIT", vrntDesc.getUstLimit().toString());

				if (vrntDesc.getYatArcKiymDegOrani() != null)
					bagout.put("GUNC_LIST", index, "YATARC_KIYM_DEG_ORANI", vrntDesc.getYatArcKiymDegOrani().toString());

				if (vrntDesc.getKurulKytGecSuresi() != null)
					bagout.put("GUNC_LIST", index, "KURUL_KAYGEC_SURESI", MKKDateTimeUtil.formatAsMKKDate(vrntDesc.getKurulKytGecSuresi()));

				if (vrntDesc.getIsin().getCfi() != null)
					bagout.put("GUNC_LIST", index, "CFI", vrntDesc.getIsin().getCfi());

				index++;
			}
		}

		bagout.put("ROW_COUNT", index);

		return bagout;
	}

	private static void addFormattedValuesIntoBag(CSBag bagout, String key,
	        CSBag current, CSBag candidate) throws KSPException, CSException {
		String cur = (current.existsBagKey("GUNC_LIST", 0, key) && StringUtils.isNotBlank(current.get("GUNC_LIST", 0, key).toString()))
		        ? current.get("GUNC_LIST", 0, key).toString()
		        : "";
		String can = (candidate.existsBagKey("GUNC_LIST", 0, key) && StringUtils.isNotBlank(candidate.get("GUNC_LIST", 0, key).toString()))
		        ? candidate.get("GUNC_LIST", 0, key).toString()
		        : "";
		putIntoOutbag(bagout, "GUNC_LIST", key, formatPair(cur, can));
	}

	private static void putIntoOutbag(CSBag outBag, String table,
	        String key, String[] pair/* {current,candidate} */) {
		outBag.put(table, 0, key, pair[1]);
		outBag.put(table, 1, key, pair[0]);
	}

	/**
	 * 
	 * @param currentVal
	 * @param candidateVal
	 * @return String[]{formattedCurrent, formattedCandidate}
	 */
	private static String[] formatPair(String currentVal, String candidateVal) {

		boolean isCurrentEmpty = StringUtils.isEmpty(currentVal);
		boolean isCandidateEmpty = StringUtils.isEmpty(candidateVal);

		if (isCurrentEmpty && isCandidateEmpty) {
			return new String[] { "", "" };
		}
		else if (isCurrentEmpty && !isCandidateEmpty) {
			return new String[] { "", candidateVal };
		}
		else if (!isCurrentEmpty && isCandidateEmpty) {
			return new String[] { currentVal, "SİLİNDİ" };
		}
		else {
			if (candidateVal.equals(currentVal))
				return new String[] { currentVal, "" };
			else
				return new String[] { currentVal, candidateVal };
		}
	}

	private static String getMemberId(String memberOid) {
		return CacheHelper.getCacheByOid(memberOid, Member.class).getMbrId();
	}
}