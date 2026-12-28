package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACCOUNT_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_CLASS;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CAPITAL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CH_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FAIZ_ODEME_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_FIELD_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MKK_INST_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEND_OR_RECEIVE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.orm.MsgFunction;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.common.orm.EngineIsinsMic;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;
import tr.com.mkk.ksp.income.orm.GipIsin;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.internal.UsufructConstants;
import tr.com.mkk.ksp.securities.orm.FonCouponDesc;
import tr.com.mkk.ksp.securities.orm.FonCouponDescEntry;
import tr.com.mkk.ksp.securities.orm.FonDesc;
import tr.com.mkk.ksp.securities.orm.FonDescEntry;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.LmtIssueSubLimit;
import tr.com.mkk.ksp.securities.orm.OSTCouponDesc;
import tr.com.mkk.ksp.securities.orm.OSTDesc;
import tr.com.mkk.ksp.securities.orm.SecurityEntry;
import tr.com.mkk.ksp.securities.orm.SecurityPrice;
import tr.com.mkk.ksp.securities.orm.VDMKCouponDesc;
import tr.com.mkk.ksp.securities.orm.VDMKDesc;
import tr.com.mkk.ksp.securities.orm.VarantDesc;
import tr.com.mkk.ksp.securities.orm.Xmarket;

@Component(name = MksComponent.Securities)
public class TM11 {
	
	private static final String ALO_MKK_NO_TANIMLI_OLMAMALIDIR  = "ALO MKK no tanımlı olmamalıdır.";
	private static final String ISIN_MIC_ADINA_BAKIYE_MEVCUT_OLMAMALIDIR  =  "isin, mic adına bakiye mevcut olmamalıdır.";
	private static final String ONAYLANMAK_ISTENEN_KAYIT_TANIMLI_OLMALIDIR  = "Onaylanmak istenen kayıt tanımlı olmalıdır.";
	private static final String YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE  = "Yatırım Fonu yada Yatırım ortaklığı ise; Takas Üye koduna sahip açık hesap (3,8,10,11 hesap sınıflı) olmamalıdır.";
	private static final String TM10 ="TM10";
	
	private static final String SQL_SEC_ENTRY  = " select se from SecurityEntry se  where se.objid = :objid ";

	@SuppressWarnings("unchecked")
	public static SP approveUpdateIsin(SP spin) throws KSPException {

		Session session = null;
		String isinVadesiOld = "";
		String isinVadesiNew = "";
		String oldMarketType = "";

		try {
			SecurityEntry entry = null;
			session = HibernateUtil.getSession();

			Isin isin = SecuritiesUtil._getIsin(spin.getAsString(PARAM_KEY_ISIN), "");
			String secClassCodeOld = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_SEC_TYPE_CODE, isin.getDetClassCode())).getAsString(PARAM_KEY_SEC_CLASS_CODE);
			isinVadesiOld = isin.getVadesi();
			
			Query<SecurityEntry> querySecEnt = session.createQuery(SQL_SEC_ENTRY);
			querySecEnt.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
			
			List<SecurityEntry> list = querySecEnt.list();
			if (list.size() == 1) {
				entry = list.get(0);
				// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
				EntityUtil.lockObjectWithNoWait(entry);
			}
			if (entry == null)
				throw new KSPException(ErrorConstants.TM030_errorCode, "Onaylanmak istenen kayıt tanımlı  olmalıdır.");

			if (!(StringUtils.equals(entry.getOpStat(), "GN"))) {
				throw new KSPException(ErrorConstants.TM025_errorCode, "");
			}

			IsinsMic im = SecuritiesUtil._getDefinedOBj(spin.getAsString(PARAM_KEY_ISIN), "");
			if (im == null)
				throw new KSPException(ErrorConstants.H001_errorCode);
			String entryGroupCode = null != entry.getGroupCode() ? entry.getGroupCode() : "";
			String entryMic = null != entry.getMic().getMic() ? entry.getMic().getMic() : "";
			String entryChSecCode = null != entry.getChSecCode() ? entry.getChSecCode() : "";
			String entryExchCode = null != entry.getExchCode() ? entry.getExchCode() : "";
			String imGroupCode = null != im.getGroupCode() ? im.getGroupCode() : "";
			String imMic = null != im.getMic().getMic() ? im.getMic().getMic() : "";
			String imChSecCode = null != im.getChSecCode() ? im.getChSecCode() : "";
			String imExchCode = null != im.getChSecCode() ? im.getChSecCode() : "";

			boolean changeControlH007 = !entryGroupCode.equals(imGroupCode) ||
			        !entryMic.equals(imMic) ||
			        !entryChSecCode.equals(imChSecCode);

			if (!"".equals(entryGroupCode) && !"".equals(entryChSecCode) &&
			        changeControlH007 &&
			        (SecuritiesUtil._isMicAndBorsaDefined(entryMic, entryChSecCode,
			                entryGroupCode))
			        && (!(entryGroupCode.equals("")))) {
				throw new KSPException(ErrorConstants.H007_errorCode, "MIC Kodu +Takas kodu + Takas Grup Kodu, sistemde tanımlı olmamalıdır.");
			}

			boolean changeControlH012 = !entryGroupCode.equals(imGroupCode) ||
			        !entryMic.equals(imMic) ||
			        !entryExchCode.equals(imExchCode);

			if (!"".equals(entryGroupCode) && !"".equals(entryExchCode) &&
			        changeControlH012 &&
			        (SecuritiesUtil._isMicAndTakasAndGrupDefined(entryMic, entryExchCode, entryGroupCode) && (!(entryGroupCode.equals(""))))) {
				throw new KSPException(ErrorConstants.H012_errorCode,
				        "MIC Kodu + Borsa Kodu+ Takas Grup Kodu, (Borsa kodu ve Takas grup kodu boş değil ise) sistemde tanımlı olmamalıdır.");
			}

			// Update edilecek kayıt, birbirini ezme durumunu engellemek için  kilitlenir.
			EntityUtil.lockObjectWithNoWait(isin);

			String cfiString = entry.getCfi();

			SP memberValidSP = new SP();
			SP memberValidSPout = null;
			String secClassCode = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_SEC_TYPE_CODE, entry.getDetClassCode())).getAsString(PARAM_KEY_SEC_CLASS_CODE);
			if (!secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				SP id = SecuritiesUtil.getMember(entry.getMbrIdOid(), "");
				memberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				memberValidSP.put(PARAM_KEY_MEMBER_ID, id.get(PARAM_KEY_MBR_ID));
				memberValidSP.put(PARAM_KEY_USER_TYPE, spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE));
				memberValidSP.put(PARAM_KEY_MSG_TYPE, spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
				memberValidSP.put(PARAM_KEY_MSG_FUNCTION, spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
				memberValidSP.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);

				memberValidSPout = ServiceExecuter.execute(memberValidSP);
				memberValidSP.putAll(memberValidSPout);
			}
			else
				memberValidSP.put("MBR_OID", entry.getMbrIdOid());
 
			
			if (isin.getAlomkk() != null) {
				if (!isin.getAlomkk().toString().equals(entry.getAlomkk().toString()) &&
					  (SecuritiesUtil.isDefined(new BigDecimal(entry.getAlomkk().toString()), ""))) {
						throw new KSPException(ErrorConstants.H006_errorCode, ALO_MKK_NO_TANIMLI_OLMAMALIDIR);
					}
			}
			else {
				if (SecuritiesUtil.isDefined(new BigDecimal(entry.getAlomkk().toString()), "")) {
					throw new KSPException(ErrorConstants.H006_errorCode, ALO_MKK_NO_TANIMLI_OLMAMALIDIR);
				}
			}

			if ((isin.getIvrCode() != null && !isin.getIvrCode().equals(entry.getIvrCode()))
			        && (SecuritiesUtil.isDefined(null, entry.getIvrCode()))) {
				throw new KSPException(ErrorConstants.H084_errorCode, "IVR Tanımı tanımlı olmamalıdır.");
			}

			compareLogIsin(entry, isin, im.getObjid(), spin.getAsString(PARAM_KEY_MESSAGE_OID));

			if (null != entry.getVadesi()) {
				if (entry.getVadesi().length() == 8)
					isin.setVadesi(entry.getVadesi());
			}
			else {
				isin.setVadesi(null);
			}

			if ((null != entry.getTtsgDate())
			        && (entry.getTtsgDate().length() == 8)) {
				isin.setTtsgDate(entry.getTtsgDate());
			}

			boolean isCapitalChange = false;
			if ((null != isin.getCapital() && null == entry.getCapital()) || (null != entry.getCapital() && null == isin.getCapital())
			        || (isin.getCapital().compareTo(entry.getCapital()) != 0))
				isCapitalChange = true;

			isin.setCfi(cfiString);
			isin.setLei(entry.getLei());
			isin.setMbrIdOid(entry.getMbrIdOid());
			isin.setIsinDesc(entry.getIsinDesc());
			isin.setAlomkk(entry.getAlomkk());
			isin.setIvrCode(entry.getIvrCode());
			isin.setKiymetYoneticisi(entry.getKiymetYoneticisi());
			isin.setSermayeTuru(entry.getSermayeTuru());
			isin.setTtsgNo(entry.getTtsgNo());
			isin.setBagliGrupDesc(entry.getBagliGrupDesc());
			isin.setDetClassCode(entry.getDetClassCode());
			isin.setExportDate(entry.getExportDate());
			isin.setMaturityStartDate(entry.getMaturityStartDate());
			isin.setIhracDovizKuru(entry.getIhracDovizKuru());
			isin.setRegFeeType(entry.getRegFeeType());
			if (null == entry.getRegCapitalCeiling()) {
				isin.setRegCapitalCeiling(new BigDecimal(0));
			}
			else {
				isin.setRegCapitalCeiling(entry.getRegCapitalCeiling());
			}

			isin.setRegValue(entry.getRegValue());
			isin.setSeriesGroup(entry.getSeriesGroup());
			isin.setSatisSekli(null != entry.getSatisSekli() ? entry.getSatisSekli() : "");
			isin.setSalePlace(entry.getSalePlace());
			isin.setKaydiIhrac(entry.getKaydiIhrac());
			isin.setYyfCodeOid(entry.getYyfCode());
			isin.setOdemeTuru(entry.getOdemeTuru());
			if (!KSPConstants.SECURITY_CLASS_CODE_DIBS.equals(spin.getAsString("KIYMET_SINIFI")))
				isin.setKuponSayisi(entry.getKuponSayisi());

			if (!KSPConstants.SECURITY_CLASS_CODE_DIBS.equals(spin.getAsString("KIYMET_SINIFI")))
				isin.setTaksitSayisi(entry.getTaksitSayisi());

			boolean makeUpdateNotif = false;
			boolean makeChangeNotif = false;
			boolean makeNotif = false;
			if (StringUtils.isNotBlank(isin.getMarketType())
			        && (isin.getMarketType().equals(KSPConstants.GELISEN_ISLETMELER_PLATFORMU) || isin.getMarketType().equals(KSPConstants.SERBEST_ISLEM_PLATFORMU))
			        && (StringUtils.isBlank(entry.getMarketType()) || entry.getMarketType().equals(KSPConstants.HALKA_ARZ_OLUNMUS_ORTAKLIKLAR))) {
				makeUpdateNotif = true;
			}
			else if (StringUtils.isNotBlank(isin.getMarketType()) && StringUtils.isNotBlank(entry.getMarketType())
			        && (entry.getMarketType().equals(KSPConstants.GELISEN_ISLETMELER_PLATFORMU) || entry.getMarketType().equals(KSPConstants.SERBEST_ISLEM_PLATFORMU))
			        && (!isin.getMarketType().equals(entry.getMarketType()))) {
				makeChangeNotif = true;
			}
			else if (StringUtils.isBlank(isin.getMarketType()) && StringUtils.isNotBlank(entry.getMarketType())
			        && (entry.getMarketType().equals(KSPConstants.GELISEN_ISLETMELER_PLATFORMU) || entry.getMarketType().equals(KSPConstants.SERBEST_ISLEM_PLATFORMU))) {
				makeNotif = true;
			}

			oldMarketType = isin.getMarketType();
			isin.setMarketType(entry.getMarketType());
			isin.setMaturityStartDate(entry.getMaturityStartDate());
			isin.setSatisSekli(null != entry.getSatisSekli() ? entry.getSatisSekli() : "");
			isin.setSalePlace(entry.getSalePlace());
			isin.setKaydiIhrac(entry.getKaydiIhrac());
			isin.setKitleFonlama(entry.getKitleFonlama());
			
			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode) && 
					isin.getSpanRef() != null && !StringUtils.equals(entry.getSpanRef(), isin.getSpanRef())
					&& SecuritiesUtil.lmtOperationExist(isin)) {
					throw new KSPException(ErrorConstants.TM996_errorCode," İlgili ISIN ihraç edilmiş ise Tertip İhraç Limiti alanı güncellenemez.");
			}
			
			isin.setSpanRef(entry.getSpanRef());
			isin.setProjectId(entry.getProjectId());
			isin.setProjectStartDate(entry.getProjectStartDate());

			entry.setOpStat(SecuritiesConstants.STAT_ONAY);
			entry.setApprovelDate(new MKKDateTime().getDateTime());
			SP isinMicSP = approveUpdateIsinMic(spin, entry, isin, oldMarketType);
			isin = (Isin) session.merge(isin);
			session.update(isin);
			session.flush();

			if (isCapitalChange) {
				SecuritiesUtil.updateIsinCapital(new SP()
				        .put(PARAM_KEY_ISIN, isin.getIsin())
				        .put(PARAM_KEY_CAPITAL, entry.getCapital())
				        .put(PARAM_KEY_MSG_FUNCTION_OID, spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID))
				        .put(PARAM_KEY_MSG_ID_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID))
				        .put(PARAM_KEY_MSG_PURPOSE, "ISIN Kod Güncelleme")
				        .put(PARAM_KEY_ISIN_MIC_OID, isinMicSP.existsAndNotBlank(PARAM_KEY_ISIN_MIC_OID) ? isinMicSP.getAsString(PARAM_KEY_ISIN_MIC_OID) : "")
				        .put(PARAM_KEY_CHANNEL, "TM11"));
			}

			Query<?> query = session.createQuery(
			        "select sc.secClassCode from  SecType st, SecClasses sc where st.secClassCodeOid = sc.objid and st.secTypeCode = :secTypeCode");
			query.setParameter("secTypeCode", entry.getDetClassCode());
			List qList = query.list();

			if (!qList.isEmpty() && ((String) qList.get(0)).equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
				Query<?> query1 = session.createQuery("select vd from VarantDesc vd where vd.opStat=:opStat and vd.isin.objid=:isinOid ");
				query1.setParameter("opStat", "ON");
				query1.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				List vdList = query1.list();

				if (!vdList.isEmpty()) {
					query1 = session
					        .createQuery("select se from SecurityEntry se where se.opStat='ON' and se.isin=:isin order by se.approvelDate desc ");
					query1.setParameter("isin", isin.getIsin());
					query1.setMaxResults(2);
					List seList = query1.list();

					SecurityEntry se1 = null;
					SecurityEntry se2 = null;
					if (seList.size() == 2) {
						se1 = (SecurityEntry) seList.get(0);
						se2 = (SecurityEntry) seList.get(1);

						if (areSecurityEntitiesSame(se1, se2)) {

							SP msgFunctionSp = new SP();
							msgFunctionSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
							msgFunctionSp.put(PARAM_KEY_MSG_FUNC_CODE, SecuritiesConstants.PURPOSE_TM11_VARANT_GUNCELLEME_ONAY);
							msgFunctionSp.put(PARAM_KEY_MSG_TYPE_CODE, KSPConstants.KIYMET_TANIMLAMA);
							msgFunctionSp = ServiceExecuter.execute(msgFunctionSp);
							spin.put(PARAM_KEY_MSG_FUNCTION_OID, msgFunctionSp.getAsString("MSG_FUNC_OID"));
							spin.put(PARAM_KEY_MSG_FUNC_CODE, msgFunctionSp.getAsString(PARAM_KEY_MSG_FUNC_CODE));

							spin.put(PARAM_KEY_CFI, isin.getCfi());
							spin.put(PARAM_KEY_MBR_ID_OID, isin.getMbrIdOid());
							Member m = session.get(Member.class, isin.getMbrIdOid());
							spin.put("MBR_TITLE", m.getTitle());
							spin.put("ISIN_DESC", isin.getIsinDesc());
							spin.put(PARAM_KEY_CAPITAL, isin.getCapital());
							spin.put("DET_CLASS_CODE", isin.getDetClassCode());
							spin.put("EXCH_CODE", entry.getExchCode());
							spin.put("IHRACCI_UYE_KODU", m.getMbrId());

							/**
							 * TM11_VARANT_GUNCELLEME_ONAY mesaj fonksiyonuyla yeni bir bildirim kaydı atılır.
							 */
							SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode,
							        KSPConstants.NOTIFY_SUCCESS_MESSAGE);

						}
					}

					else
						throw new IllegalArgumentException();

				}
			}

			if (secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
			        || secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || secClassCodeOld.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)
			        || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)
			        || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				SP notifSp = new SP();
				isinVadesiNew = isin.getVadesi();
				spin.put(PARAM_KEY_ISIN_OID, isin.getObjid());
				spin.put("ISIN_VADESI_NEW", isinVadesiNew != null ? isinVadesiNew : "");
				spin.put("ISIN_VADESI_OLD", isinVadesiOld != null ? isinVadesiOld : "");
				spin.put("SEC_CLASS_CODE_NEW", secClassCode);
				spin.put("SEC_CLASS_CODE_OLD", secClassCodeOld);
				spin.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_GUNCELLEME);
				spin.put(PARAM_KEY_SEC_CLASS_CODE, secClassCode);
				spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI, isSecTypeSSBOrSBB(spin) ? "" : new MKKDateTime(isinVadesiNew).toDateStringAs("-"));
				notifSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_ISIN);
				notifSp.putAll(spin);
				ServiceExecuter.execute(notifSp);
			}

			if (makeUpdateNotif || makeChangeNotif || makeNotif) {
				String purpose = "";
				if (makeChangeNotif)
					purpose = SecuritiesConstants.PURPOSE_STATEMENT_OF_MARKET_CHANGE_NOTIF;
				else if (makeUpdateNotif)
					purpose = SecuritiesConstants.PURPOSE_STATEMENT_OF_MARKET_UPDATE_NOTIF;
				else if (makeNotif)
					purpose = SecuritiesConstants.PURPOSE_STATEMENT_OF_MARKET_NOTIF;
				spin.put(PARAM_KEY_PURPOSE, purpose);
				spin.put(PARAM_KEY_TYPE, KSPConstants.KIYMET_TANIMLAMA);

				if (spin.existsKey(PARAM_KEY_MSG_FUNCTION_OID))
					spin.remove(PARAM_KEY_MSG_FUNCTION_OID);

				SecuritiesUtil.call_NOTIFICATION(
				        spin,
				        "1",
				        ErrorConstants._0000_errorCode,
				        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return new SP();
	}

	public static void compareLogIsin(SecurityEntry entry, Isin isin, String isinMicOid, String msgIdOid) throws KSPException {
		SP tempSP = new SP();
		tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		tempSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
		tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);

		try {

			if (!StringUtils.equals(entry.getKitleFonlama(), isin.getKitleFonlama())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ISIN_NEDEN);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getKitleFonlama());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getKitleFonlama());
				ServiceExecuter.execute(tempSP);
			}

			if (!StringUtils.equals(entry.getCfi(), isin.getCfi())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_CFI);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getCfi());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getCfi());
				ServiceExecuter.execute(tempSP);
			}

			if (!StringUtils.equals(entry.getIsin(), isin.getIsin())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ISIN);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getIsin());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getIsin());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getMbrIdOid(), isin.getMbrIdOid())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_MBR_ID);
				tempSP.put(PARAM_KEY_OLD_VALUE,
				        StringUtils.isNotBlank(isin.getMbrIdOid()) ? SecuritiesUtil.getMember(isin.getMbrIdOid(), "").getAsString(PARAM_KEY_MBR_ID) : "");
				tempSP.put(PARAM_KEY_NEW_VALUE,
				        StringUtils.isNotBlank(entry.getMbrIdOid()) ? SecuritiesUtil.getMember(entry.getMbrIdOid(), "").getAsString(PARAM_KEY_MBR_ID) : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getIsinDesc(), isin.getIsinDesc())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ISIN_DESC);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getIsinDesc());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getIsinDesc());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getVadesi(), isin.getVadesi())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_VADESI);
				tempSP.put(PARAM_KEY_OLD_VALUE, StringUtils.isNotEmpty(isin.getVadesi())
				        ? MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(isin.getVadesi()))
				        : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, StringUtils.isNotEmpty(entry.getVadesi())
				        ? MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(entry.getVadesi()))
				        : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getBagliGrupDesc(), isin.getBagliGrupDesc())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_BAGLI_GRUP_DESC);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getBagliGrupDesc());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getBagliGrupDesc());
				ServiceExecuter.execute(tempSP);
			}
			if (entry.getAlomkk() != null && isin.getAlomkk() != null) {
				if (entry.getAlomkk().compareTo(isin.getAlomkk()) != 0) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ALOMKK);
					tempSP.put(PARAM_KEY_OLD_VALUE, isin.getAlomkk().toString());
					tempSP.put(PARAM_KEY_NEW_VALUE, entry.getAlomkk().toString());
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (entry.getAlomkk() != null || isin.getAlomkk() != null) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ALOMKK);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getAlomkk() != null ? isin.getAlomkk().toString() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getAlomkk() != null ? entry.getAlomkk().toString() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getTtsgNo(), isin.getTtsgNo())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TTSG_NO);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getTtsgNo());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getTtsgNo());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getTtsgDate(), isin.getTtsgDate())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TTSG_DATE);
				tempSP.put(PARAM_KEY_OLD_VALUE, StringUtils.isNotEmpty(isin.getTtsgDate())
				        ? MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(isin.getTtsgDate()))
				        : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, StringUtils.isNotEmpty(entry.getTtsgDate())
				        ? MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(entry.getTtsgDate()))
				        : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getKiymetYoneticisi(), isin.getKiymetYoneticisi())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KIYMET_YONETICISI);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getKiymetYoneticisi());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getKiymetYoneticisi());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getSermayeTuru(), isin.getSermayeTuru())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_SERMAYE_TURU);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getSermayeTuru());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getSermayeTuru());
				ServiceExecuter.execute(tempSP);
			}
			if (entry.getRegCapitalCeiling() != null && isin.getRegCapitalCeiling() != null) {
				if (entry.getRegCapitalCeiling().compareTo(isin.getRegCapitalCeiling()) != 0) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_REG_CAPITAL_CEILING);
					tempSP.put(PARAM_KEY_OLD_VALUE, isin.getRegCapitalCeiling().toString());
					tempSP.put(PARAM_KEY_NEW_VALUE, entry.getRegCapitalCeiling().toString());
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (entry.getRegCapitalCeiling() != null || isin.getRegCapitalCeiling() != null) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_REG_CAPITAL_CEILING);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getRegCapitalCeiling() != null ? isin.getRegCapitalCeiling().toString() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getRegCapitalCeiling() != null ? entry.getRegCapitalCeiling().toString() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getDetClassCode(), isin.getDetClassCode())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_DET_CLASS_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getDetClassCode());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getDetClassCode());
				ServiceExecuter.execute(tempSP);
			}
			if (entry.getRegValue() != null && isin.getRegValue() != null) {
				if (entry.getRegValue().compareTo(isin.getRegValue()) != 0) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_REG_VALUE);
					tempSP.put(PARAM_KEY_OLD_VALUE, isin.getRegValue());
					tempSP.put(PARAM_KEY_NEW_VALUE, entry.getRegValue());
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (entry.getRegValue() != null || isin.getRegValue() != null) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_REG_VALUE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getRegValue() != null ? isin.getRegValue().toString() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getRegValue() != null ? entry.getRegValue().toString() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getIvrCode(), isin.getIvrCode())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_IVR_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getIvrCode());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getIvrCode());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getSeriesGroup(), isin.getSeriesGroup())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_SERIES_GROUP);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getSeriesGroup());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getSeriesGroup());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getSatisSekli(), isin.getSatisSekli())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_PRIV_PLACEMENT_FLAG);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getSatisSekli());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getSatisSekli());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getOdemeTuru(), isin.getOdemeTuru())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ODEME_TURU);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getOdemeTuru());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getOdemeTuru());
				ServiceExecuter.execute(tempSP);
			}
			if (null != entry.getKuponSayisi() && null != isin.getKuponSayisi() && !entry.getKuponSayisi().equals(isin.getKuponSayisi())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KUPON_SAYISI);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getKuponSayisi());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getKuponSayisi());
				ServiceExecuter.execute(tempSP);
			}
			if (null != entry.getTaksitSayisi() && null != isin.getTaksitSayisi() && !entry.getTaksitSayisi().equals(isin.getTaksitSayisi())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TAKSIT_SAYISI);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getTaksitSayisi());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getTaksitSayisi());
				ServiceExecuter.execute(tempSP);
			}
			if (isin.getExportDate() != null && entry.getExportDate() != null) {
				if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(isin.getExportDate(), entry.getExportDate())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_EXP_DATE);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(isin.getExportDate()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(entry.getExportDate()));
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (entry.getExportDate() != null || isin.getExportDate() != null) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_EXP_DATE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getExportDate() != null ? MKKDateTimeUtil.formatAsDateSlash(isin.getExportDate()) : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getExportDate() != null ? MKKDateTimeUtil.formatAsDateSlash(entry.getExportDate()) : "");
				ServiceExecuter.execute(tempSP);
			}


			if (!StringUtils.equals(isin.getMarketType(), entry.getMarketType())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_MARKET_TYPE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isin.getMarketType());
				tempSP.put(PARAM_KEY_NEW_VALUE, entry.getMarketType());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getYyfCode(), isin.getYyfCodeOid())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_YYF_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE, null != isin.getYyfCodeOid() ? SecuritiesUtil.getYyfCode(isin.getYyfCodeOid()).getYyfCode() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, null != entry.getYyfCode() ? SecuritiesUtil.getYyfCode(entry.getYyfCode()).getYyfCode() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getRegFeeType(), isin.getRegFeeType())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KURUL_KAYIT_UCRETI);
				tempSP.put(PARAM_KEY_OLD_VALUE, null != isin.getRegFeeType() ? isin.getRegFeeType() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, null != entry.getRegFeeType() ? entry.getRegFeeType() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getMaturityStartDate(), isin.getMaturityStartDate())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_VADE_BASLANGIC_TARIHI);
				tempSP.put(PARAM_KEY_OLD_VALUE, null != isin.getMaturityStartDate() ? isin.getMaturityStartDate() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, null != entry.getMaturityStartDate() ? entry.getMaturityStartDate() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getSpanRef(), isin.getSpanRef())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_TERTIP_ONAY_TARIHI_REFERANSI);
				tempSP.put(PARAM_KEY_OLD_VALUE, null != isin.getSpanRef() ? isin.getSpanRef() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, null != entry.getSpanRef() ? entry.getSpanRef() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getProjectId(), isin.getProjectId())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_PROJECT_ID);
				tempSP.put(PARAM_KEY_OLD_VALUE, null != isin.getProjectId() ? isin.getProjectId() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, null != entry.getProjectId() ? entry.getProjectId() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(entry.getProjectStartDate(), isin.getProjectStartDate())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_PROJECT_START_DATE);
				tempSP.put(PARAM_KEY_OLD_VALUE, null != isin.getProjectStartDate() ? isin.getProjectStartDate() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, null != entry.getProjectStartDate() ? entry.getProjectStartDate() : "");
				ServiceExecuter.execute(tempSP);
			}
			
			
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	private static boolean areSecurityEntitiesSame(SecurityEntry se1, SecurityEntry se2) {
		return (!StringUtils.equals(se1.getCfi(), se2.getCfi())
		        || !StringUtils.equals(se1.getMbrIdOid(), se2.getMbrIdOid())
		        || !StringUtils.equals(se1.getIsinDesc(), se2.getIsinDesc())
		        || (se1.getCapital() != null && se2.getCapital() != null && se1.getCapital().compareTo(se2.getCapital()) != 0)
		        || !StringUtils.equals(se1.getDetClassCode(), se2.getDetClassCode()) || !StringUtils.equals(se1.getExchCode(), se2.getExchCode()));

	}

	@SuppressWarnings("unchecked")
	public static SP approveUpdateIsinMic(SP spin, SecurityEntry relatedEntry, Isin isin, String oldMarketType) throws KSPException {

		Session session = null;
		SP outSP = new SP();

		try {
			session = HibernateUtil.getSession();
			IsinsMic isinmic = SecuritiesUtil._getDefinedOBj(spin.getAsString(PARAM_KEY_ISIN), "");
			
			EntityUtil.lockObjectWithNoWait(isinmic);

			if (!(relatedEntry.getMic().getMic().equals(isinmic.getMic().getMic()))) {

				SP balanceControl = new SP();
				balanceControl.put(PARAM_KEY_ISIN_MIC_OID, isinmic.getObjid());
				balanceControl.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

				balanceControl = ServiceExecuter.execute(balanceControl);

				if ((balanceControl.existsKey(PARAM_KEY_EXIST))
				        && (balanceControl.getAsString(PARAM_KEY_EXIST).equals("Y")
				                && !(StringUtils.equals(isinmic.getIsin().getDetClassCode(), KSPConstants.DET_CLASS_CODE_GIRISIM_SERMAYESI_YATIRIM_FONU)
				                        || StringUtils.equals(isinmic.getIsin().getDetClassCode(), KSPConstants.DET_CLASS_CODE_GAYRIMENKUL_YATIRIM_FONU)))) {
					throw new KSPException(ErrorConstants.TM08_errorCode, ISIN_MIC_ADINA_BAKIYE_MEVCUT_OLMAMALIDIR);
				}
			}
			Xmarket xmarket = relatedEntry.getXmarket();

			if (relatedEntry.getDetClassCode().charAt(0) == 'F'
			        && !StringUtils.equals(SecuritiesConstants.DET_CLASS_CODE_BYF, relatedEntry.getDetClassCode())) {

				if ((isinmic.getChSecCode() != null && relatedEntry.getChSecCode() != null)
				        && (!isinmic.getChSecCode().equals(relatedEntry.getChSecCode()))) {
					SP updateAccMbrSP = new SP();
					updateAccMbrSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_SETTLEMENT_MEMBER_CODE);
					updateAccMbrSP.put("OLD_MBR_ID", isinmic.getChSecCode());
					updateAccMbrSP.put("NEW_MBR_ID", relatedEntry.getChSecCode());
					updateAccMbrSP.put(PARAM_KEY_SENDER, spin.getAsString(PARAM_KEY_SENDER));
					updateAccMbrSP.put("SENDER_MBR", spin.getAsString(PARAM_KEY_SENDER_MEMBER));
					updateAccMbrSP.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
					updateAccMbrSP.put("OP_TYPE", TM10);
					ServiceExecuter.execute(updateAccMbrSP);
				}
			}
			else {
				SP tempSP = new SP();
				tempSP.put("OID", isin.getMbrIdOid());
				tempSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				tempSP = ServiceExecuter.execute(tempSP);
				if (tempSP.getAsString("MBR_TYPE_CODE").equals(KSPConstants.YATIRIM_ORTAKLIGI)) {
					SP updateAccMbrSP = new SP();
					updateAccMbrSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_SETTLEMENT_MEMBER_CODE);
					updateAccMbrSP.put("OLD_MBR_ID", isinmic.getChSecCode());
					updateAccMbrSP.put("NEW_MBR_ID", relatedEntry.getChSecCode());
					updateAccMbrSP.put(PARAM_KEY_SENDER, spin.getAsString(PARAM_KEY_SENDER));
					updateAccMbrSP.put("SENDER_MBR", spin.getAsString(PARAM_KEY_SENDER_MEMBER));
					updateAccMbrSP.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
					updateAccMbrSP.put("OP_TYPE", TM10);
					ServiceExecuter.execute(updateAccMbrSP);
				}

			}

			compareLogIsinMic(relatedEntry, isinmic, spin.getAsString(PARAM_KEY_MESSAGE_OID));

			if (!StringUtils.equals(relatedEntry.getMarketType(), oldMarketType)) {
				if ((null == oldMarketType)
				        && relatedEntry.getMarketType() != null
				        && (relatedEntry.getMarketType().equals(KSPConstants.SERBEST_ISLEM_PLATFORMU)
				                || relatedEntry.getMarketType().equals(KSPConstants.HALKA_ARZ_OLUNMUS_ORTAKLIKLAR)
				                || relatedEntry.getMarketType().equals(KSPConstants.GELISEN_ISLETMELER_PLATFORMU)
				                || relatedEntry.getMarketType().equals(KSPConstants.KITLE_FONLAMA))) {
					GipIsin gi = new GipIsin();
					gi.setIsinMicOid(isinmic.getObjid());
					if (relatedEntry.getMarketType().equals(KSPConstants.KITLE_FONLAMA)) {
						gi.setCommisionMultiplier(new BigDecimal(CacheUtil.getGeneralParamByKeyCode("COMM_KFO_MULTIPLIER", "0.1").getKeyValue()));
					}
					else {
						gi.setCommisionMultiplier(new BigDecimal(CacheUtil.getGeneralParamByKeyCode("COMMISSION_MULTIPLIER", "0.1").getKeyValue()));

					}
					gi.setEntryDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
					gi.setCancelDate(MKKDateTimeUtil.parseMKKDateFormattedString("20991231"));
					gi.setMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
					session.save(gi);
					session.flush();
				}
				else if (null == relatedEntry.getMarketType() || relatedEntry.getMarketType().equals(KSPConstants.HALKA_ARZ_OLUNMUS_ORTAKLIKLAR)) {
					String sqlStr = "select gi " +
					        "from GipIsin gi, IsinsMic im " +
					        "where gi.isinMicOid = im.objid " +
					        (StringUtils.isNotBlank(isin.getIsin()) ? "and im.isin.isin=:isin " : "");

					Query<GipIsin> q = session.createQuery(sqlStr);
					if (StringUtils.isNotBlank(isin.getIsin()))
						q.setParameter("isin", isin.getIsin());

					List<GipIsin> l = q.list();
					if (!l.isEmpty()) {
						GipIsin gi = l.get(0);
						String today = new MKKDateTime(true).toDateString();
						String entryDate = new MKKDateTime(gi.getEntryDate()).toString();
						if (StringUtils.equals(today, entryDate))
							gi.setRecordStatus(KSPConstants.STATUS_DELETED);
						else
							gi.setCancelDate(MKKDateTimeUtil.parseMKKDateFormattedString(MKKDateTimeUtil.addDays(-1).toString()));

						session.update(gi);
					}
				}
			}

			isinmic.setMic(relatedEntry.getMic());
			isinmic.setExchCode(relatedEntry.getExchCode());
			isinmic.setCurrCode(relatedEntry.getCurrCode());
			isinmic.setGroupCode(relatedEntry.getGroupCode());
			isinmic.setJointDeclarationCode(relatedEntry.getJointDeclarationCode());
			isinmic.setSecBanStat(relatedEntry.getSecBanStat());
			isinmic.setChSecCode(relatedEntry.getChSecCode());
			isinmic.setSecStat(relatedEntry.getSecStat());
			isinmic.setMinOpNumber(relatedEntry.getMinOpNumber());
			isinmic.setCommissionState(relatedEntry.getCommissionState());
			isinmic.setValidity(relatedEntry.getValidity());
			isinmic.setInvalidity(relatedEntry.getInvalidity());
			isinmic.setXmarket(xmarket);
			session.update(isinmic);

			relatedEntry.setAppMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
			EntityUtil.saveOrUpdateEntity(relatedEntry);
			session.flush();

			outSP.put(PARAM_KEY_ISIN_MIC_OID, isinmic.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return outSP;
	}

	public static String padRight(String s, int n) {
		return String.format("%1$-" + n + "s", s);
	}

	public static void compareLogIsinMic(SecurityEntry relatedEntry, IsinsMic isinmic, String msgIdOid) throws KSPException {

		SP tempSP = new SP();
		try {
			tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinmic.getObjid());
			tempSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
			if (relatedEntry.getXmarket() != null && isinmic.getXmarket() != null) {
				if (!StringUtils.equals(relatedEntry.getXmarket().getXmarketCode(), isinmic.getXmarket().getXmarketCode())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_XMARKET_CODE);
					tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getXmarket().getXmarketDesc());
					tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getXmarket().getXmarketDesc());
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (relatedEntry.getXmarket() != null || isinmic.getXmarket() != null) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_XMARKET_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getXmarket() != null ? isinmic.getXmarket().getXmarketDesc() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getXmarket() != null ? relatedEntry.getXmarket().getXmarketDesc() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(relatedEntry.getExchCode(), isinmic.getExchCode())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_EXCH_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getExchCode());
				tempSP.put(PARAM_KEY_NEW_VALUE, padRight(relatedEntry.getExchCode(), 5) + padRight(relatedEntry.getChSecCode(), 5));
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(relatedEntry.getChSecCode(), isinmic.getChSecCode())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_CH_SEC_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getChSecCode());
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getChSecCode());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(relatedEntry.getGroupCode(), isinmic.getGroupCode())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_GROUP_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getGroupCode());
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getGroupCode());
				ServiceExecuter.execute(tempSP);
			}
			if (StringUtils.isNotEmpty(isinmic.getCurrCode()) && StringUtils.isNotEmpty(relatedEntry.getCurrCode())) {
				Currency isinMicCurrency = SecuritiesUtil.getCurrCode(isinmic.getCurrCode());
				Currency relatedEntryCurrency = SecuritiesUtil.getCurrCode(relatedEntry.getCurrCode());
				if (!StringUtils.equals(isinMicCurrency.getCurrencyCode(), relatedEntryCurrency.getCurrencyCode())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_CURR_CODE);
					tempSP.put(PARAM_KEY_OLD_VALUE, isinMicCurrency.getCurrencyDesc());
					tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntryCurrency.getCurrencyDesc());
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (StringUtils.isNotEmpty(isinmic.getCurrCode()) || StringUtils.isNotEmpty(relatedEntry.getCurrCode())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_CURR_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE,
				        StringUtils.isNotEmpty(isinmic.getCurrCode()) ? SecuritiesUtil.getCurrCode(isinmic.getCurrCode()).getCurrencyDesc() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, StringUtils.isNotEmpty(relatedEntry.getCurrCode())
				        ? SecuritiesUtil.getCurrCode(relatedEntry.getCurrCode()).getCurrencyDesc()
				        : "");
				ServiceExecuter.execute(tempSP);
			}
			if ((isinmic.getMic() != null && StringUtils.isNotEmpty(isinmic.getMic().getMic())) && StringUtils.isNotEmpty(relatedEntry.getMic().getMic())) {
				if (!StringUtils.equals(isinmic.getMic().getMic(), relatedEntry.getMic().getMic())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_MIC);
					tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getMic().getMic());
					tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getMic().getMic());
					ServiceExecuter.execute(tempSP);
				}
			}
			else if ((isinmic.getMic() != null && StringUtils.isNotEmpty(isinmic.getMic().getMic())) || StringUtils.isNotEmpty(relatedEntry.getMic().getMic())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_MIC);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getMic() != null ? isinmic.getMic().getMic() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getMic() != null ? relatedEntry.getMic().getMic() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(relatedEntry.getSecBanStat(), isinmic.getSecBanStat())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_SEC_BAN_STAT);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getSecBanStat());
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getSecBanStat());
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(relatedEntry.getSecStat(), isinmic.getSecStat())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_SEC_STAT);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getSecStat());
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getSecStat());
				ServiceExecuter.execute(tempSP);
			}
			if (relatedEntry.getMinOpNumber() != null && isinmic.getMinOpNumber() != null) {
				if (relatedEntry.getMinOpNumber().compareTo(isinmic.getMinOpNumber()) != 0) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_MIN_OP_NUMBER);
					tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getMinOpNumber().toString());
					tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getMinOpNumber().toString());
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (relatedEntry.getMinOpNumber() != null || isinmic.getMinOpNumber() != null) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_REG_CAPITAL_CEILING);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getMinOpNumber() != null ? isinmic.getMinOpNumber().toString() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getMinOpNumber() != null ? relatedEntry.getMinOpNumber().toString() : "");
				ServiceExecuter.execute(tempSP);
			}
			if (isinmic.getValidity() != null && relatedEntry.getValidity() != null) {
				if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(isinmic.getValidity(), relatedEntry.getValidity())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_VALIDITY);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(isinmic.getValidity()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(relatedEntry.getValidity()));
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (isinmic.getValidity() != null || relatedEntry.getValidity() != null) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_VALIDITY);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getValidity() != null ? MKKDateTimeUtil.formatAsDateSlash(isinmic.getValidity()) : "");
				tempSP.put(PARAM_KEY_NEW_VALUE,
				        relatedEntry.getValidity() != null ? MKKDateTimeUtil.formatAsDateSlash(relatedEntry.getValidity()) : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(relatedEntry.getCommissionState(), isinmic.getCommissionState())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_COMMISSION_STATE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getCommissionState());
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getCommissionState());
				ServiceExecuter.execute(tempSP);
			}
			if (isinmic.getInvalidity() != null && relatedEntry.getInvalidity() != null) {
				if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(isinmic.getInvalidity(), relatedEntry.getInvalidity())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_INVALIDITY);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(isinmic.getInvalidity()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(relatedEntry.getInvalidity()));
					ServiceExecuter.execute(tempSP);
				}
			}
			else if (isinmic.getInvalidity() != null || relatedEntry.getInvalidity() != null) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_INVALIDITY);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getInvalidity() != null ? MKKDateTimeUtil.formatAsDateSlash(isinmic.getInvalidity()) : "");
				tempSP.put(PARAM_KEY_NEW_VALUE,
				        relatedEntry.getInvalidity() != null ? MKKDateTimeUtil.formatAsDateSlash(relatedEntry.getInvalidity()) : "");
				ServiceExecuter.execute(tempSP);
			}
			if (!StringUtils.equals(relatedEntry.getJointDeclarationCode(), isinmic.getJointDeclarationCode())) {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_JOINT_DECLARATION_CODE);
				tempSP.put(PARAM_KEY_OLD_VALUE, isinmic.getJointDeclarationCode() != null ? isinmic.getJointDeclarationCode() : "");
				tempSP.put(PARAM_KEY_NEW_VALUE, relatedEntry.getJointDeclarationCode());
				ServiceExecuter.execute(tempSP);
			}

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	@SuppressWarnings("unchecked")
	public static SP approveDeleteIsin(SP spin) throws KSPException {
		SecurityEntry entry = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Isin isin = SecuritiesUtil._getIsin(spin.getAsString(PARAM_KEY_ISIN), "");
			Query<SecurityEntry> querySecEnt = session.createQuery(SQL_SEC_ENTRY);
			querySecEnt.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
			List<SecurityEntry> list = querySecEnt.list();
			if (list.size() == 1) {
				entry =  list.get(0);
				// Update edilecek kayıt, birbirini ezme durumunu engellemek  için kilitlenir.
				EntityUtil.lockObjectWithNoWaitByServiceCall(entry);
			}
			if (entry == null)
				throw new KSPException(ErrorConstants.TM030_errorCode, ONAYLANMAK_ISTENEN_KAYIT_TANIMLI_OLMALIDIR);

			if (!(entry.getOpStat().equals("SG"))) {
				throw new KSPException(ErrorConstants.TM026_errorCode, "");
			}

			EntityUtil.lockObjectWithNoWaitByServiceCall(isin);
			/**
			 * İlgili ISIN için IsınMic tablosunda kayıt olmamalıdır.
			 */
			Query<IsinsMic> query = session.createQuery("select isinmic from IsinsMic isinmic where isinmic.isin.isin =:isin ");
			query.setParameter("isin", isin.getIsin());
			List<IsinsMic> iter = query.list();

			IsinsMic isinMic = null;

			for (int j = 0; j < iter.size(); j++) {
				isinMic =  iter.get(0);
			 
				EntityUtil.lockObjectWithNoWaitByServiceCall(isinMic);

				SP balanceControl = new SP();
				balanceControl.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
				balanceControl.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

				balanceControl = ServiceExecuter.execute(balanceControl);

				if ((balanceControl.existsKey(PARAM_KEY_EXIST)) && (balanceControl.getAsString(PARAM_KEY_EXIST).equals("Y"))) {
						throw new KSPException(ErrorConstants.TM08_errorCode, ISIN_MIC_ADINA_BAKIYE_MEVCUT_OLMAMALIDIR);
					}
				 
				/**
				 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
				 */
				SP instructionControl = new SP();
				instructionControl.put(PARAM_KEY_MKK_INST_ISIN_MIC_OID, isinMic.getObjid());
				instructionControl.put(PARAM_KEY_MKK_INST_TYPE, "I");

				instructionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

				instructionControl = ServiceExecuter.execute(instructionControl);

				if (!instructionControl.isEmpty()) {
					throw new KSPException(ErrorConstants.TM08_errorCode, ISIN_MIC_ADINA_BAKIYE_MEVCUT_OLMAMALIDIR);
				}

				/**
				 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
				 */
				SP transactionControl = new SP();
				transactionControl.put(PARAM_KEY_MKK_INST_ISIN_MIC_OID, isinMic.getObjid());
				transactionControl.put(PARAM_KEY_MKK_INST_TYPE, "T");

				transactionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

				transactionControl = ServiceExecuter.execute(transactionControl);

				if (!transactionControl.isEmpty()) {
					throw new KSPException(ErrorConstants.TM08_errorCode, ISIN_MIC_ADINA_BAKIYE_MEVCUT_OLMAMALIDIR);
				}
				if (isin.getDetClassCode().charAt(0) == 'F' || isin.getDetClassCode().charAt(0) == 'O') {
					SP accountClassSP = new SP();
					SP accountClassSPout = null;
					accountClassSP.put(PARAM_KEY_CH_MBR_CODE, isinMic.getChSecCode());
					accountClassSP.put(PARAM_KEY_ACC_CLASS, "3");
					accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

					accountClassSPout = ServiceExecuter.execute(accountClassSP);
					accountClassSP.putAll(accountClassSPout);

					if (accountClassSP.existsKey(PARAM_KEY_ACCOUNT_NO)) {
						throw new KSPException(ErrorConstants.H072_errorCode, YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE);
					}

					accountClassSP = new SP();
					accountClassSP.put(PARAM_KEY_CH_MBR_CODE, isinMic.getChSecCode());
					accountClassSP.put(PARAM_KEY_ACC_CLASS, "8");
					accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

					accountClassSPout = ServiceExecuter.execute(accountClassSP);
					accountClassSP.putAll(accountClassSPout);

					if (accountClassSP.existsKey(PARAM_KEY_ACCOUNT_NO)) {
						throw new KSPException(ErrorConstants.H072_errorCode, YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE);
					}

					accountClassSP = new SP();
					accountClassSP.put(PARAM_KEY_CH_MBR_CODE, isinMic.getChSecCode());
					accountClassSP.put(PARAM_KEY_ACC_CLASS, "10");
					accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

					accountClassSPout = ServiceExecuter.execute(accountClassSP);
					accountClassSP.putAll(accountClassSPout);

					if (accountClassSP.existsKey(PARAM_KEY_ACCOUNT_NO)) {
						throw new KSPException(ErrorConstants.H072_errorCode, YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE);
					}

					accountClassSP = new SP();
					accountClassSP.put(PARAM_KEY_CH_MBR_CODE, isinMic.getChSecCode());
					accountClassSP.put(PARAM_KEY_ACC_CLASS, "11");
					accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

					accountClassSPout = ServiceExecuter.execute(accountClassSP);
					accountClassSP.putAll(accountClassSPout);

					if (accountClassSP.existsKey(PARAM_KEY_ACCOUNT_NO)) {
						throw new KSPException(ErrorConstants.H072_errorCode, YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE);
					}
				}
			}

			try {
				SP dibsSp = new SP();
				dibsSp.setServiceName(MksServiceEnum.DIBS_MENKUL_KIYMET_DELETE_DIBS_RECORDS_BY_ISIN_OID);
				dibsSp.put(PARAM_KEY_ISIN_OID, isin.getObjid());
				ServiceExecuter.execute(dibsSp);
			}
			catch (Exception e1) {
				ExceptionHandler.throwException(e1);
			}

			entry.setOpStat(SecuritiesConstants.STAT_SILME_ONAY);
			entry.setApprovelDate(new MKKDateTime().getDateTime());
			SP isinMicSP = approveDeleteIsinMic(spin, entry, isin);
			isin.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(isin);
			session.flush();

			SP tempSP = new SP();
			tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicSP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			tempSP.put(PARAM_KEY_MSG_ID_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
			tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_RECORD_STATUS);
			tempSP.put(PARAM_KEY_OLD_VALUE, KSPConstants.STATUS_ACTIVE);
			tempSP.put(PARAM_KEY_NEW_VALUE, "SİLİNDİ");
			ServiceExecuter.execute(tempSP);

			String secClassCode = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_SEC_TYPE_CODE, isin.getDetClassCode())).getAsString(PARAM_KEY_SEC_CLASS_CODE);
			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
			        || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				SP notifSp = new SP();
				spin.put(PARAM_KEY_ISIN_OID, isin.getObjid());
				spin.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_SILME);
				spin.put(PARAM_KEY_SEC_CLASS_CODE, secClassCode);
				spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI, new MKKDateTime(isin.getVadesi()).toDateStringAs("-"));
				notifSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_ISIN);
				notifSp.putAll(spin);
				ServiceExecuter.execute(notifSp);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 

		return new SP();
	}

	public static SP approveDeleteIsinMic(SP spin, SecurityEntry relatedEntry, Isin isin) throws KSPException {

		SP outSP = new SP();
		Session session = null;

		try {

			session = HibernateUtil.getSession();

			SP securitySP = new SP();
			SP securitySPout = null;
			securitySP.put(PARAM_KEY_ISIN, spin.getAsString(PARAM_KEY_ISIN));
			securitySP.put(PARAM_KEY_MIC, relatedEntry.getMic().getMic());
			securitySP.put(PARAM_KEY_USER_TYPE, spin.getAsString(UsufructConstants.MESSAGE_SENDER_USER_TYPE));
			securitySP.put(PARAM_KEY_MSG_TYPE, spin.getAsString(UsufructConstants.MESSAGE_TYPE_CODE));
			securitySP.put(PARAM_KEY_MSG_FUNCTION, spin.getAsString(UsufructConstants.MESSAGE_PURPOSE));

			securitySPout = SecuritiesUtil.validateIsinMic(securitySP);
			securitySP.putAll(securitySPout);

			/**
			 * İlgili ISIN MIC için bakiye kaydı bulunmamalıdır.
			 */

			SP balanceControl = new SP();
			balanceControl.put(PARAM_KEY_ISIN_MIC_OID, securitySP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			balanceControl.setServiceName(MksServiceEnum.INSTRUCTION_GET_BALANCE);

			balanceControl = ServiceExecuter.execute(balanceControl);

			if ((balanceControl.existsKey(PARAM_KEY_EXIST))
			        && (balanceControl.getAsString(PARAM_KEY_EXIST).equals("Y"))) {
				throw new KSPException(ErrorConstants.TM08_errorCode, ISIN_MIC_ADINA_BAKIYE_MEVCUT_OLMAMALIDIR);
			}

			/**
			 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
			 */
			SP instructionControl = new SP();
			instructionControl.put(PARAM_KEY_MKK_INST_ISIN_MIC_OID, securitySP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			instructionControl.put(PARAM_KEY_MKK_INST_TYPE, "I");

			instructionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

			instructionControl = ServiceExecuter.execute(instructionControl);

			if (!instructionControl.isEmpty()) {
				throw new KSPException(ErrorConstants.TM08_errorCode, ISIN_MIC_ADINA_BAKIYE_MEVCUT_OLMAMALIDIR);
			}

			if (relatedEntry.getDetClassCode().charAt(0) == 'F' || relatedEntry.getDetClassCode().charAt(0) == 'O') {

				SP accountClassSP = new SP();
				SP accountClassSPout = null;
				accountClassSP.put(PARAM_KEY_CH_MBR_CODE, relatedEntry.getChSecCode());
				accountClassSP.put(PARAM_KEY_ACC_CLASS, "3");
				accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

				accountClassSPout = ServiceExecuter.execute(accountClassSP);
				accountClassSP.putAll(accountClassSPout);

				if (accountClassSP.existsKey(PARAM_KEY_ACCOUNT_NO)) {
					throw new KSPException(ErrorConstants.H072_errorCode, YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE);
				}

				accountClassSP = new SP();
				accountClassSP.put(PARAM_KEY_CH_MBR_CODE, relatedEntry.getChSecCode());
				accountClassSP.put(PARAM_KEY_ACC_CLASS, "8");
				accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

				accountClassSPout = ServiceExecuter.execute(accountClassSP);
				accountClassSP.putAll(accountClassSPout);

				if (accountClassSP.existsKey(PARAM_KEY_ACCOUNT_NO)) {
					throw new KSPException(ErrorConstants.H072_errorCode,  YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE);
				}

				accountClassSP = new SP();
				accountClassSP.put(PARAM_KEY_CH_MBR_CODE, relatedEntry.getChSecCode());
				accountClassSP.put(PARAM_KEY_ACC_CLASS, "10");
				accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

				accountClassSPout = ServiceExecuter.execute(accountClassSP);
				accountClassSP.putAll(accountClassSPout);

				if (accountClassSP.existsKey(PARAM_KEY_ACCOUNT_NO)) {
					throw new KSPException(ErrorConstants.H072_errorCode, YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE);
				}

				accountClassSP = new SP();
				accountClassSP.put(PARAM_KEY_CH_MBR_CODE, relatedEntry.getChSecCode());
				accountClassSP.put(PARAM_KEY_ACC_CLASS, "11");
				accountClassSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MBRACC_BY_CLASS_AND_CODE);

				accountClassSPout = ServiceExecuter.execute(accountClassSP);
				accountClassSP.putAll(accountClassSPout);

				if (accountClassSP.existsKey(PARAM_KEY_ACCOUNT_NO)) {
					throw new KSPException(ErrorConstants.H072_errorCode,  YATIRIM_FONU_YATIRIM_ORTAKLIGI_ISE);
				}

			}

			/**
			 * İlgili ISIN + MIC kodu için, sistemde herhangi bir bekleyen talimat, hareket kaydı olmamalıdır. Hata kodu=”TM08”
			 */
			SP transactionControl = new SP();
			transactionControl.put(PARAM_KEY_MKK_INST_ISIN_MIC_OID, securitySP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			transactionControl.put(PARAM_KEY_MKK_INST_TYPE, "T");

			transactionControl.setServiceName(MksServiceEnum.MKK_INST_FIND_INSTRUCTION_BY_SECURITY);

			transactionControl = ServiceExecuter.execute(transactionControl);

			if (!transactionControl.isEmpty()) {
				throw new KSPException(ErrorConstants.TM08_errorCode, ISIN_MIC_ADINA_BAKIYE_MEVCUT_OLMAMALIDIR);
			}

			IsinsMic isinMic = SecuritiesUtil._getDefinedIsinMicByOid(securitySP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			if (isinMic == null) {
				throw new KSPException(ErrorConstants.H010_errorCode, "isin, mic sistemde tanımlı olmalıdır.");
			}

			// Update edilecek kayıt, birbirini ezme durumunu engellemek için
			// kilitlenir.

			String sqlStr = "select gi from GipIsin gi, IsinsMic im where gi.isinMicOid = im.objid " +
			        (StringUtils.isNotBlank(isin.getIsin()) ? " and im.isin.isin =:isin " : "");

			Query<?> query = session.createQuery(sqlStr);
			if (StringUtils.isNotBlank(isin.getIsin()))
				query.setParameter("isin", isin.getIsin());
			List list = query.list();
			if (!list.isEmpty()) {
				GipIsin gi = (GipIsin) list.get(0);
				gi.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(gi);
			}

			String secTypeCode = isin.getDetClassCode();
			String secClassCode = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_SEC_TYPE_CODE, secTypeCode)).getAsString(PARAM_KEY_SEC_CLASS_CODE);

			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
				sqlStr = "select dibsDesc from DIBSDesc dibsDesc where dibsDesc.isinOid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					DIBSDesc dibsDesc = (DIBSDesc) list.get(i);
					dibsDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(dibsDesc);
					session.flush();
				}
			}
			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				sqlStr = "select dibsCp from DIBSCoupon dibsCp where dibsCp.isinOid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					DIBSCoupon dibsCp = (DIBSCoupon) list.get(i);
					dibsCp.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(dibsCp);
					session.flush();
				}
			}
			else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL)) {
				sqlStr = "select ostDesc from OSTDesc ostDesc where ostDesc.isinOid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					OSTDesc ostDesc = (OSTDesc) list.get(i);
					ostDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(ostDesc);
					session.flush();
				}

				sqlStr = "select ostCpDesc from OSTCouponDesc ostCpDesc where ostCpDesc.isinOid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					OSTCouponDesc ostCpDesc = (OSTCouponDesc) list.get(i);
					ostCpDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(ostCpDesc);
					session.flush();
				}
			}
			else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)) {
				sqlStr = "select vdmkDesc from VDMKDesc vdmkDesc where vdmkDesc.isinOid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					VDMKDesc vdmkDesc = (VDMKDesc) list.get(i);
					vdmkDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(vdmkDesc);
					session.flush();
				}

				sqlStr = "select vdmkCpDesc from VDMKCouponDesc vdmkCpDesc where vdmkCpDesc.isinOid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					VDMKCouponDesc vdmkCpDesc = (VDMKCouponDesc) list.get(i);
					vdmkCpDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(vdmkCpDesc);
					session.flush();
				}
			}
			else if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)) {
				sqlStr = "select varantDesc from VarantDesc varantDesc where varantDesc.isin.objid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					VarantDesc varantDesc = (VarantDesc) list.get(i);
					varantDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(varantDesc);
					session.flush();
				}
			}
			if ((secTypeCode.equals(SecuritiesConstants.DET_CLASS_CODE_F25) ||
			        secTypeCode.equals(SecuritiesConstants.DET_CLASS_CODE_F26) ||
			        secTypeCode.equals(SecuritiesConstants.DET_CLASS_CODE_F28))) {

				sqlStr = "select fonDesc from FonDesc fonDesc where fonDesc.isin.objid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					FonDesc fonDesc = (FonDesc) list.get(i);
					fonDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(fonDesc);
					session.flush();
				}

				sqlStr = "select fonDescEnt from FonDescEntry fonDescEnt where fonDescEnt.isin.objid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					FonDescEntry fonDescEnt = (FonDescEntry) list.get(i);
					fonDescEnt.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(fonDescEnt);
					session.flush();
				}

				sqlStr = "select fonCpDesc from FonCouponDesc fonCpDesc where fonCpDesc.isin.objid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					FonCouponDesc fonCpDesc = (FonCouponDesc) list.get(i);
					fonCpDesc.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(fonCpDesc);
					session.flush();
				}

				sqlStr = "select fonCpDescEnt from FonCouponDescEntry fonCpDescEnt where fonCpDescEnt.isin.objid = :isinOid ";

				query = session.createQuery(sqlStr);
				query.setParameter(QUERY_PARAM_ISIN_OID, isin.getObjid());
				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					FonCouponDescEntry fonCpDescEnt = (FonCouponDescEntry) list.get(i);
					fonCpDescEnt.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(fonCpDescEnt);
					session.flush();
				}
			}

			isinMic.setRecordStatus(KSPConstants.STATUS_DELETED);
			EntityUtil.saveOrUpdateEntity(isinMic);
			session.flush();

			Query enquery = session.createQuery("select engisinmic from EngineIsinsMic engisinmic where engisinmic.isinsMicsObjid =:isinMicOid ");
			enquery.setParameter("isinMicOid", securitySP.getAsString(PARAM_KEY_ISIN_MIC_OID));
			Iterator enginemics = enquery.iterate();
			if (enginemics.hasNext()) {
				EngineIsinsMic engine = (EngineIsinsMic) enginemics.next();
				engine.setRecordStatus(KSPConstants.STATUS_DELETED);
				EntityUtil.saveOrUpdateEntity(engine);
				session.flush();
			}

			relatedEntry.setAppMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));

			SP tempSP = new SP();
			tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());
			tempSP.put(PARAM_KEY_MSG_ID_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
			tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_RECORD_STATUS);
			tempSP.put(PARAM_KEY_OLD_VALUE, KSPConstants.STATUS_ACTIVE);
			tempSP.put(PARAM_KEY_NEW_VALUE, "SİLİNDİ");
			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
			ServiceExecuter.execute(tempSP);

			EntityUtil.saveOrUpdateEntity(relatedEntry);
			session.flush();

			outSP.put(PARAM_KEY_ISIN_MIC_OID, isinMic.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return outSP;
	}

	public static SP approveSaveIsinMic(SP spin, SecurityEntry relatedEntry) throws KSPException {

		Session session = null;
		SP outSP = new SP();

		try {

			Isin isin = SecuritiesUtil._getIsin(spin.getAsString(PARAM_KEY_ISIN), "");
			Xmarket xmarket = relatedEntry.getXmarket();

			session = HibernateUtil.getSession();

			IsinsMic isinmic = new IsinsMic();

			compareLogIsinMic(relatedEntry, isinmic, spin.getAsString(PARAM_KEY_MESSAGE_OID));

			isinmic.setExchCode(relatedEntry.getExchCode());
			isinmic.setCurrCode(relatedEntry.getCurrCode());
			isinmic.setGroupCode(relatedEntry.getGroupCode());
			isinmic.setJointDeclarationCode(relatedEntry.getJointDeclarationCode());
			isinmic.setSecBanStat(relatedEntry.getSecBanStat());
			isinmic.setChSecCode(relatedEntry.getChSecCode());
			isinmic.setSecStat(relatedEntry.getSecStat());
			isinmic.setMinOpNumber(relatedEntry.getMinOpNumber());
			isinmic.setCommissionState(relatedEntry.getCommissionState());
			isinmic.setValidity(relatedEntry.getValidity());
			isinmic.setInvalidity(relatedEntry.getInvalidity());
			isinmic.setIsin(isin);
			isinmic.setMic(relatedEntry.getMic());
			isinmic.setXmarket(xmarket);
			isinmic.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			isinmic.setIsin(isin);
			session.save(isinmic);

			EngineIsinsMic engineIsinsMics = new EngineIsinsMic();
			engineIsinsMics.setIsinsMicsObjid(isinmic.getObjid());
			engineIsinsMics.setRecordStatus(KSPConstants.ACTIVE);
			engineIsinsMics.setPriority(0);
			engineIsinsMics.setPackageSize(KSPConstants.DEFAULT_ENGINE_ISIN_MIC_PACKAGE_SIZE);
			session.save(engineIsinsMics);

			relatedEntry.setAppMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
			session.update(isin);

			if (StringUtils.isNotBlank(relatedEntry.getMarketType())) {
				GipIsin gi = new GipIsin();
				gi.setIsinMicOid(isinmic.getObjid());
				if (relatedEntry.getMarketType().equals(KSPConstants.KITLE_FONLAMA)) {
					gi.setCommisionMultiplier(new BigDecimal(CacheUtil.getGeneralParamByKeyCode("COMM_KFO_MULTIPLIER", "0.1").getKeyValue()));
				}
				else {
					gi.setCommisionMultiplier(new BigDecimal(CacheUtil.getGeneralParamByKeyCode("COMMISSION_MULTIPLIER", "0.1").getKeyValue()));

				}
				gi.setEntryDate(MKKDateTimeUtil.parseMKKDateFormattedString(new MKKDateTime(true).toDateString()));
				gi.setCancelDate(MKKDateTimeUtil.parseMKKDateFormattedString("20991231"));
				gi.setMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
				session.save(gi);
			}

			SP secClass = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_ISIN, isin.getIsin()));
			Currency currency = new CurrencyModel().findByCurrencyCode(KSPConstants.CURR_CODE_TRY);
			if (StringUtils.equals(secClass.getAsStringNotFound(PARAM_KEY_SEC_CLASS_CODE), KSPConstants.SECURITY_CLASS_CODE_FON) &&
			        currency != null && currency.getObjid().equals(isinmic.getCurrCode())) {
				SecurityPrice securityPrice = new SecurityPrice();
				securityPrice.setClosingPriceS1(null);
				securityPrice.setClosingPriceS2(new BigDecimal(1));
				securityPrice.setCurrCode(currency.getObjid());
				securityPrice.setDailyAvgPrice(new BigDecimal(1));
				securityPrice.setExchPriceDate(new MKKDateTime(true).toDateString());
				securityPrice.setIsinMicOid(isinmic.getObjid());
				securityPrice.setOriginalDate(null);
				securityPrice.setSourceType(KSPConstants.SEC_PRICE_SOURCE_SCREEN);
				securityPrice.setWeightedAvgPrice(new BigDecimal(1));
				session.save(securityPrice);
			}

			session.flush();
			outSP.put(PARAM_KEY_ISIN_MIC_OID, isinmic.getObjid());
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return outSP;
	}

	@SuppressWarnings({ "unchecked" })
	public static SP approveNewIsin(SP spin) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			SecurityEntry entry = null;
			session = HibernateUtil.getSession();
			 
			Query<SecurityEntry> querySecEntry = session.createQuery(SQL_SEC_ENTRY);
			querySecEntry.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
			
			List<SecurityEntry> list = querySecEntry.list();
			if (list.size() == 1) {
				entry = list.get(0);
				// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
				EntityUtil.lockObjectWithNoWait(entry);
			}
			if (entry == null)
				throw new KSPException(ErrorConstants.TM030_errorCode, ONAYLANMAK_ISTENEN_KAYIT_TANIMLI_OLMALIDIR);

			if (!(StringUtils.equals(entry.getOpStat(), "GR"))) {
				throw new KSPException(ErrorConstants.TM024_errorCode, "");
			}

			String cfiString = entry.getCfi();

			SP memberValidSP = new SP();
			SP memberValidSPout = null;

			if (!entry.getDetClassCode().equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				/**
				 * ACCOUNT_VALIDATE_MEMBER input : (MBR_OID veya MEMBER_ID) ve (USER_TYPE,MSG_TYPE,MSG_FUNCTION,SEND_OR_RECEIVE,MIC_CODE) output : MBR_OID Üye kontrol işlemleri
				 */
				SP id = SecuritiesUtil.getMember(entry.getMbrIdOid(), "");
				memberValidSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
				memberValidSP.put(PARAM_KEY_MEMBER_ID, id.get(PARAM_KEY_MBR_ID));
				memberValidSP.put(PARAM_KEY_USER_TYPE, spin.getAsString(SecuritiesConstants.MESSAGE_SENDER_USER_TYPE));
				memberValidSP.put(PARAM_KEY_MSG_TYPE, spin.getAsString(SecuritiesConstants.MESSAGE_TYPE_CODE));
				memberValidSP.put(PARAM_KEY_MSG_FUNCTION, StringUtils.isNotEmpty(SecuritiesUtil.getMsgFunction(entry.getEntryMsgIdOid())) ? SecuritiesUtil.getMsgFunction(entry.getEntryMsgIdOid())
				        : spin.getAsString(SecuritiesConstants.MESSAGE_PURPOSE));
				memberValidSP.put(PARAM_KEY_SEND_OR_RECEIVE, KSPConstants.SENDER);

				memberValidSPout = ServiceExecuter.execute(memberValidSP);
				memberValidSP.putAll(memberValidSPout);
			}
			else
				memberValidSP.put("MBR_OID", entry.getMbrIdOid());

			/**
			 * AloMKKNo MENKUL KIYMET listesinde tanımlı olmamalıdır. Hata kodu = "H006”
			 */
			if (SecuritiesUtil.isDefined(entry.getAlomkk(), ""))
				throw new KSPException(ErrorConstants.H006_errorCode, ALO_MKK_NO_TANIMLI_OLMAMALIDIR);

			if ((SecuritiesUtil._isMicAndBorsaDefined(entry.getMic().getMic(),
			        entry.getGroupCode(),
			        entry.getChSecCode())) && !StringUtils.equals(entry.getChSecCode(), ""))
				throw new KSPException(ErrorConstants.H007_errorCode, "MIC Kodu +Takas kodu + Takas Grup Kodu, sistemde tanımlı olmamalıdır.");

			if (SecuritiesUtil._isMicAndTakasAndGrupDefined(entry.getMic().getMic(), entry.getExchCode(), entry.getGroupCode())
			        && !StringUtils.equals(entry.getGroupCode(), ""))
				throw new KSPException(ErrorConstants.H012_errorCode,
				        "MIC Kodu + Borsa Kodu+ Takas Grup Kodu, (Borsa kodu ve Takas grup kodu boş değil ise) sistemde tanımlı olmamalıdır.");
			
			
			

			Isin isin = new Isin();

			// isin bilgilerinin kaydedildiği kısım
			isin.setIsin(entry.getIsin());
			if ((null != entry.getVadesi()) && (entry.getVadesi().length() == 8)) {
				isin.setVadesi(entry.getVadesi());
			}

			if ((null != entry.getTtsgDate()) && (entry.getTtsgDate().length() == 8)) {
				isin.setTtsgDate(entry.getTtsgDate());
			}
			isin.setCfi(cfiString);
			isin.setLei(entry.getLei());
			isin.setMbrIdOid(entry.getMbrIdOid());
			isin.setIsinDesc(entry.getIsinDesc());
			isin.setAlomkk(entry.getAlomkk());
			isin.setIvrCode(entry.getIvrCode());
			isin.setKiymetYoneticisi(entry.getKiymetYoneticisi());
			isin.setSermayeTuru(entry.getSermayeTuru());
			isin.setTtsgNo(entry.getTtsgNo());
			isin.setBagliGrupDesc(entry.getBagliGrupDesc());
			isin.setDetClassCode(entry.getDetClassCode());
			isin.setRegCapitalCeiling(entry.getRegCapitalCeiling());
			isin.setRegValue(entry.getRegValue());
			isin.setMaturityStartDate(entry.getMaturityStartDate());
			isin.setIhracDovizKuru(entry.getIhracDovizKuru());
			isin.setRegFeeType(entry.getRegFeeType());
			if (entry.getSeriesGroup() != null && !entry.getSeriesGroup().equals(""))
				isin.setSeriesGroup(entry.getSeriesGroup());

			isin.setMbrIdOid(entry.getMbrIdOid());
			isin.setSatisSekli(null != entry.getSatisSekli() ? entry.getSatisSekli() : "");
			isin.setSalePlace(entry.getSalePlace());
			isin.setYyfCodeOid(entry.getYyfCode());
			isin.setKaydiIhrac(entry.getKaydiIhrac());
			isin.setExportDate(entry.getExportDate());
			isin.setOdemeTuru(entry.getOdemeTuru());
			isin.setKuponSayisi(entry.getKuponSayisi());
			isin.setTaksitSayisi(entry.getTaksitSayisi());
			isin.setMarketType(entry.getMarketType());
			isin.setMaturityStartDate(entry.getMaturityStartDate());
			isin.setKitleFonlama(entry.getKitleFonlama());
			isin.setSpanRef(entry.getSpanRef());
			isin.setProjectId(entry.getProjectId());
			isin.setProjectStartDate(entry.getProjectStartDate());
			
			String secClassCode = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_SEC_TYPE_CODE, isin.getDetClassCode())).getAsString(PARAM_KEY_SEC_CLASS_CODE);
			
			if (StringUtils.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT, secClassCode)) {
				
				LmtIssueSubLimit lmtIssueSubLimit = SecuritiesUtil.getLmtIssueSubLimitBySpanReference(isin.getSpanRef());

				if(lmtIssueSubLimit == null )
					throw new KSPException(ErrorConstants.TM899_errorCode, "Girilen Tertip İhraç Limiti tanımlı olmalıdır.");
				
				HibernateUtil.evict(lmtIssueSubLimit);
			}
			
			session.save(isin);
			session.flush();
			
			// For KAP process
			spOut.put(PARAM_KEY_ISIN_OID, isin.getObjid());

			SecuritiesUtil.updateIsinCapital(new SP()
			        .put(PARAM_KEY_ISIN, isin.getIsin())
			        .put(PARAM_KEY_CAPITAL, entry.getCapital())
			        .put(PARAM_KEY_MSG_FUNCTION_OID, spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID))
			        .put(PARAM_KEY_MSG_ID_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID))
			        .put(PARAM_KEY_MSG_PURPOSE, "ISIN Kod Giriş"));

			SP isinMicSP = approveSaveIsinMic(spin, entry);
			
			spin.put(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID, isinMicSP.getAsString(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID));

			isin.setSatisSekli(null != entry.getSatisSekli() ? entry.getSatisSekli() : "");
			isin.setSalePlace(entry.getSalePlace());
			isin.setKaydiIhrac(entry.getKaydiIhrac());

			entry.setOpStat(SecuritiesConstants.STAT_ONAY);
			entry.setApprovelDate(new MKKDateTime().getDateTime());

			session.update(entry);
			session.flush();

			SP logSP = new SP();
			logSP.putAll(spin);
			logSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicSP.getAsString(PARAM_KEY_ISIN_MIC_OID));

			logSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_ISIN_LOG);
			ServiceExecuter.execute(logSP);

			if (secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VDK)
			        || secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_DIBS)) {
				SP notifSp = new SP();
				spin.put(PARAM_KEY_ISIN_OID, isin.getObjid());
				spin.put(PARAM_KEY_OP_STAT, KSPConstants.OP_STAT_GIRIS);
				spin.put(PARAM_KEY_SEC_CLASS_CODE, secClassCode);
				spin.put(PARAM_KEY_FAIZ_ODEME_TARIHI, isSecTypeSSBOrSBB(spin) ? "" : new MKKDateTime(isin.getVadesi()).toDateStringAs("-"));
				notifSp.setServiceName(MksServiceEnum.SECURITIES_CREATE_ITFA_SWIFT_NOTIF_FOR_ISIN);
				notifSp.putAll(spin);
				ServiceExecuter.execute(notifSp);

			}
			

			if (null != isin.getMarketType()) {
				spin.put(PARAM_KEY_PURPOSE, SecuritiesConstants.PURPOSE_STATEMENT_OF_MARKET_NOTIF);
				spin.put(PARAM_KEY_TYPE, KSPConstants.KIYMET_TANIMLAMA);
				spin.remove(PARAM_KEY_MSG_FUNCTION_OID);
				SecuritiesUtil.call_NOTIFICATION(
				        spin,
				        "1",
				        ErrorConstants._0000_errorCode,
				        KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_SECURITIES_ISIN_MIC_CANCEL)
	public SP processCancel(SP spin) throws KSPException {
		Session session = null;
		Iterator it = null;
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/

			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String mbrId = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String messageType = spin.getAsString(PARAM_KEY_TYPE);
			String msgPurpose = spin.getAsString(PARAM_KEY_PURPOSE);

			/**
			 * MY04 Yetki kontrolü yapılır
			 */
			SP privNewTrans = new SP();

			privNewTrans.put(PARAM_KEY_USER_CODE, userCode);
			privNewTrans.put(PARAM_KEY_MBR_ID, mbrId);
			privNewTrans.put(PARAM_KEY_MSG_TYPE, messageType);
			privNewTrans.put(PARAM_KEY_MSG_PURPOSE, msgPurpose);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}

			String processType = spin.getAsString(PARAM_KEY_ISLEM);
			SecurityEntry entry = null;
			String errorCode = "";
			boolean recordControl = false;
			session = HibernateUtil.getSession();

			Query<SecurityEntry> querySecEntry = session.createQuery("select se from SecurityEntry se where se.objid = :objid ");
			querySecEntry.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
			List<SecurityEntry> list = querySecEntry.list();
			if (!list.isEmpty()) {
				entry = list.get(0);
				/** Giriş durumunda kayıt var mı kontrolu */
				// Hata kontrolleri set ediliyor.
				if (SecuritiesConstants.STAT_SILME_EKRAN.equals(processType)) {
					errorCode = ErrorConstants.TM026_errorCode;
				}
				else if (SecuritiesConstants.STAT_SILME_GIRIS.equals(processType)) {
					errorCode = ErrorConstants.TM026_errorCode;
				}
				else if (SecuritiesConstants.STAT_GUNCELLEME.equals(processType)) {
					errorCode = ErrorConstants.TM025_errorCode;
				}
				else if (SecuritiesConstants.STAT_GIRIS.equals(processType)) {
					errorCode = ErrorConstants.TM024_errorCode;
				}

				if (StringUtils.equals(SecuritiesConstants.STAT_SILME_GIRIS, entry.getOpStat()) ||
				        StringUtils.equals(SecuritiesConstants.STAT_GUNCELLEME, entry.getOpStat()) ||
				        StringUtils.equals(SecuritiesConstants.STAT_GIRIS, entry.getOpStat()))
					recordControl = true;

				if (!recordControl)
					throw new KSPException(errorCode, "Giriş durumunda kayıt bulunmalıdır.");

				// Update edilecek kayıt, birbirini ezme durumunu engellemek için kilitlenir.
				EntityUtil.lockObjectWithNoWait(entry);
			}
			else
				throw new KSPException(ErrorConstants.TM030_errorCode, ONAYLANMAK_ISTENEN_KAYIT_TANIMLI_OLMALIDIR);

			if (!SecuritiesConstants.STAT_ONAY.equals(entry.getOpStat())) {
				entry.setOpStat(SecuritiesConstants.STAT_IPTAL);
				entry.setApprovelDate(new MKKDateTime().getDateTime());
				entry.setAppMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
				session.update(entry);
			}
			else {
				throw new KSPException(ErrorConstants.TM031_errorCode, "İptal etmek istediğiniz kayıt ONAY durumundadır.Ekranı temizleyip tekrar sorgulayınız.");
			}
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SERVICE_SECURITIES_ISIN_MIC_APPROVE)
	public SP processApprove(SP spin) throws KSPException {
		SP spOut = new SP();
		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Giriş
			 **/
			SP notifSP = new SP();
			Session session = null;
			String userCode = spin.getAsString(PARAM_KEY_SENDER);
			String mbrId = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
			String msgType = spin.getAsString(PARAM_KEY_TYPE);
			String msgPurpose = spin.getAsString(PARAM_KEY_PURPOSE);

			/**
			 * MY04 Yetki kontrolü yapılır
			 */
			SP privNewTrans = new SP();

			privNewTrans.put(PARAM_KEY_USER_CODE, userCode);
			privNewTrans.put(PARAM_KEY_MBR_ID, mbrId);
			privNewTrans.put(PARAM_KEY_MSG_TYPE, msgType);
			privNewTrans.put(PARAM_KEY_MSG_PURPOSE, msgPurpose);

			privNewTrans = SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privNewTrans);

			if (!privNewTrans.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}
			
			
			if (spin.getAsString(PARAM_KEY_ISLEM).equals("GR")) {
				spOut = approveNewIsin(spin);
			}
			else if (spin.getAsString(PARAM_KEY_ISLEM).equals("GN")) {
				spOut = approveUpdateIsin(spin);
			}
			else if (spin.getAsString(PARAM_KEY_ISLEM).equals("SG")) {
				spOut = approveDeleteIsin(spin);
			}
			Isin isin = SecuritiesUtil._getIsin(spin.getAsString(PARAM_KEY_ISIN), "");
			if (!spin.getAsString(PARAM_KEY_ISLEM).equals("SG")) {
				notifSP.put(PARAM_KEY_ISIN, spin.getAsString(PARAM_KEY_ISIN));
				notifSP.put(PARAM_KEY_ISLEM, spin.getAsString(PARAM_KEY_ISLEM));
				notifSP.put("ISIN_DESCRIPTION", isin.getIsinDesc());
				notifSP.put("IHRACCI_UYE_KODU", SecuritiesUtil.getMember(isin.getMbrIdOid(), "").getAsString(PARAM_KEY_MBR_ID));
				notifSP.put(PARAM_KEY_PURPOSE, SecuritiesConstants.PURPOSE_EMAIL_APPROVE);
				notifSP.put(PARAM_KEY_TYPE, KSPConstants.KIYMET_TANIMLAMA);

				SP secClassSP = null;
				secClassSP = SecuritiesUtil.getSecClass(new SP().put(PARAM_KEY_ISIN, spin.getAsString(PARAM_KEY_ISIN)));

				MsgFunction msgFunction = null;
				session = HibernateUtil.getSession();
				Query<?> query = session.createQuery("select msf from SecurityEntry se, " +
				        "Message msg, MsgFunction msf  " +
				        "where " +
				        "se.entryMsgIdOid = msg.objid " +
				        "and msg.msgFunctionOid = msf.objid " +
				        "and se.objid = :objid ");
				query.setParameter(QUERY_PARAM_OBJID, spin.getAsString(PARAM_KEY_OBJID));
				List list = query.list();
				if (list.size() == 1)
					msgFunction = (MsgFunction) list.get(0);

				spin.remove(PARAM_KEY_MSG_FUNCTION_OID);
				if (!secClassSP.getAsString(PARAM_KEY_SEC_CLASS_CODE).equals(KSPConstants.SECURITY_CLASS_CODE_VARANT)
				        && (StringUtils.equals(SecuritiesConstants.PURPOSE_TM12_UPDATE_ISIN, msgFunction.getMsgFunction())
				                || StringUtils.equals(SecuritiesConstants.PURPOSE_TM12_NEW_ISIN, msgFunction.getMsgFunction())))
					SecuritiesUtil.call_NOTIFICATION(notifSP, String.valueOf(1), ErrorConstants._0000_errorCode, SecuritiesConstants.SUCCESS_RESULT);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	public static boolean isSecTypeSSBOrSBB(SP spin) throws KSPException {
		
		Boolean process = false;
		String secType = "";
		
		try {
			if (spin.getAsString(PARAM_KEY_TYPE).equals(KSPConstants.KAP)) 
				secType = spin.getAsStringNotFound(PARAM_KEY_DET_CLASS_CODE);
			else 
				secType = spin.getAsStringNotFound(PARAM_KEY_KIYMET_TURU);
			
			process = StringUtils.equals(secType, SecuritiesConstants.SECURITY_TYPE_SBB) || StringUtils.equals(secType, SecuritiesConstants.SECURITY_TYPE_SSB);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		
		}
		return process;
	}
}