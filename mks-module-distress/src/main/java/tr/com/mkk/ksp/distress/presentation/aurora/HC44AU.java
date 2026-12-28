package tr.com.mkk.ksp.distress.presentation.aurora;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressInformation;
import tr.com.mkk.ksp.distress.orm.OfficialActuonPrintList;

public class HC44AU extends AuroraScreenUI implements ErrorConstants {

	/**
	 * MKK_HC44_LOAD_OFFICIAL_AUCTION_LIST
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC44_LOAD_OFFICIAL_AUCTION_LIST)
 public static CSBag loadOfficialAuctionList(CSBag inBag) throws CSException, KSPException {

		CSBag outBag = new CSBag();
		Session session = null;
		try {
			SP privilage = new SP();
			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			privilage.put("MBR_ID", KSPConstants.MKK_CODE);
			privilage.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			privilage.put("MSG_PURPOSE", DistressConstants.HC44_PURPOSE);
			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "");
			}

			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();
			if (!StringUtils.equals(senderMember, KSPConstants.MKK_CODE))
				ExceptionHandler.throwCSException("MKK dışındaki üyelerde işlem yapılamaz.");

			String adSoyadUnvan = inBag.existsBagKey("AD_SOYAD_UNVAN") ? inBag.get("AD_SOYAD_UNVAN").toString() : "";
			String bildirenKurum = inBag.existsBagKey("BILDIREN_KURUM") ? inBag.get("BILDIREN_KURUM").toString() : "";
			String dosyaNo = inBag.existsBagKey("DOSYA_NO") ? inBag.get("DOSYA_NO").toString() : "";
			String mkkSicilNo = inBag.existsBagKey("MKK_SICIL_NO") ? inBag.get("MKK_SICIL_NO").toString() : "";
			
			session = HibernateUtil.getSession();

			if (dosyaNo.equals("") && bildirenKurum.equals("") && mkkSicilNo.equals(""))
				ExceptionHandler.throwCSException(
						"Sorgulama için Bildiren Kurum, Dosya No veya Sicil No bilgilerinden en az birinin girilmesi zorunludur.");

			String sqlStr = "";
			sqlStr += "select di from DistressInformation di " +
					"where di.recordStatus = 'A' ";
			String registryNoOid = "";
			if (!bildirenKurum.equals("")) {
				sqlStr += "and di.executiveOffice = :executiveOffice ";
			}
			if (!dosyaNo.equals("")) {
				sqlStr += "and di.fileNo = :fileNo ";
			}

			if (!adSoyadUnvan.equals("") && !mkkSicilNo.equals("")) {
				Query<?> query_inv = session.createQuery("select inv.objid from Investor inv " +
						"where trim(inv.firstName) || ' ' || trim(inv.lastName) like :adSoyadUnvan " +
						"or trim(inv.title) like :adSoyadUnvan " +
						"and inv.registryNo = :mkkSicilNo ");
				query_inv.setParameter("adSoyadUnvan", adSoyadUnvan);
				query_inv.setParameter("mkkSicilNo", Integer.parseInt(mkkSicilNo));
				List list_inv = query_inv.list();
				if (list_inv.size() > 0) {
					registryNoOid = list_inv.get(0).toString();
				}
				else
					throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
			}
			else if (!mkkSicilNo.equals("")) {
				Query<?> query_investor = session.createQuery("select inv.objid from Investor inv where inv.registryNo = :mkkSicilNo ");
				query_investor.setParameter("mkkSicilNo", Integer.parseInt(mkkSicilNo));
				List list_inv = query_investor.list();
				if (list_inv.size() > 0) {
					registryNoOid = list_inv.get(0).toString();
				}
				else
					throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
			}
			else if (!adSoyadUnvan.equals("")) {
				Query<?> query_inv = session.createQuery("select inv.objid from Investor inv " +
						"where trim(inv.firstName) || ' ' || trim(inv.lastName) like :adSoyadUnvan " +
						"or trim(inv.title) like :adSoyadUnvan ");
				query_inv.setParameter("adSoyadUnvan", adSoyadUnvan);
				List list_inv = query_inv.list();
				if (list_inv.size() > 0) {
					registryNoOid = list_inv.get(0).toString();
				}
				else
					throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
			}

			if (!registryNoOid.equals(""))
				sqlStr += "and di.distressInvOid = :registryNoOid ";

			Query<?> query = session.createQuery(sqlStr);
			if (!bildirenKurum.equals(""))
				query.setParameter("executiveOffice", bildirenKurum);
			if (!dosyaNo.equals(""))
				query.setParameter("fileNo", dosyaNo);
			if (!registryNoOid.equals(""))
				query.setParameter("registryNoOid", registryNoOid);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				DistressInformation di = (DistressInformation) list.get(i);

				if (di.getNoticeDate() != null) {
					outBag.put("TABLE", i, "HACIZ_TARIHI", MKKDateTimeUtil.formatAsMKKDate(di.getNoticeDate()));
				}
				if (di.getExecutiveOffice() != null && !di.getExecutiveOffice().equals("")) {
					outBag.put("TABLE", i, "BILDIREN_KURUM", di.getExecutiveOffice());
				}
				if (di.getFileNo() != null && !di.getFileNo().equals("")) {
					outBag.put("TABLE", i, "DOSYA_NO", di.getFileNo());
				}
				if (di.getReason() != null && !di.getReason().equals("")) {
					outBag.put("TABLE", i, "HUKUKI_ISLEM_TURU", di.getReason());
				}
				if (di.getDistressInvOid() != null) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					temp.put("OID", di.getDistressInvOid());
					temp.put("INV_STAT", "ALL");
					temp = ServiceExecuter.execute(temp);
					outBag.put("TABLE", i, "SICIL_NO", temp.getAsString("REG_NO"));
					String yatirimci = "";
					if (temp.existsAndNotBlank("FIRST_NAME"))
						yatirimci = temp.getAsString("FIRST_NAME") + " " + temp.getAsString("LAST_NAME");
					else
						yatirimci = temp.getAsString("TITLE");
					outBag.put("TABLE", i, "YATIRIMCI", yatirimci);
				}
				if (di.getCreditAmount() != null && !di.getCreditAmount().toString().equals("")) {
					outBag.put("TABLE", i, "ALACAK_TUTARI", di.getCreditAmount().toString());
				}
				outBag.put("TABLE", i, "OBJID", di.getObjid());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	/**
	 * HC44_GENERATE_MESSAGE_FOR_OFFICIAL_AUCTION
	 * 
	 * EBML'den report call yapıldığı zaman mesaj kaydı ve yetki kontrolleri için gerekli olan CORE_RC, CORE_SIGN, CORE_USERNAME gibi bilgiler gönderilmiyor. Remote call ile bu servis çağrıldıktan
	 * sonra MKK_HC44_PROCESS_OFFICIAL_AUCTION servisi report call ile çağrılabilecek duruma geliyor.
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.HC44_GENERATE_MESSAGE_FOR_OFFICIAL_AUCTION)
 public static CSBag generateMessageForOfficialAuction(CSBag inbag) throws CSException {

		CSBag outbag = new CSBag();
		try {
			// -----------------------
			// Mesaj Kayıt işlemleri
			// -----------------------
			SP messageSP = createMessage(inbag, KSPConstants.HACIZ_ISLEMLERI, DistressConstants.HC44_PURPOSE);
			String msgIdOid = messageSP.getAsString("MESSAGE_OID");
			outbag.put("MSG_ID_OID", msgIdOid);

			// -----------------------
			// Mesaj Yetki işlemleri
			// -----------------------
			SP privilage = new SP();

			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", sender);
			privilage.put("MBR_ID", senderMember);
			privilage.put("MSG_TYPE", KSPConstants.HACIZ_ISLEMLERI);
			privilage.put("MSG_PURPOSE", DistressConstants.HC44_PURPOSE);

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		return outbag;
	}

	/**
	 * MKK_HC44_PROCESS_OFFICIAL_AUCTION
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC44_PROCESS_OFFICIAL_AUCTION, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC44_PROCESS_OFFICIAL_AUCTION)
 public static CSBag processOfficialAuction(CSBag inbag) throws CSException {
		Session session = null;
		CSBag outbag = new CSBag();
		DecimalFormat decimalFormat = new DecimalFormat();
		DecimalFormatSymbols symbol = new DecimalFormatSymbols();
		symbol.setGroupingSeparator(',');
		symbol.setDecimalSeparator('.');
		decimalFormat.setDecimalFormatSymbols(symbol);
		try {
			session = HibernateUtil.getSession();
			generateMessageForOfficialAuction(inbag);
			String msgIdOid = inbag.get("MSG_ID_OID").toString();
			String bildirenKurum = inbag.get("BILDIREN_KURUM").toString();
			String dosyaNo = inbag.get("DOSYA_NO").toString();
			String adSoyadUnvan = inbag.get("AD_SOYAD_UNVAN").toString();
			String tarih = inbag.get("TARIH").toString();
			String icraVergiHesapNo = inbag.get("ICRA_VERGI_HESAP_NO").toString();
			String distInfoOid = inbag.existsBagKey("DIST_INFO_OID") ? inbag.get("DIST_INFO_OID").toString() : "";

			if (distInfoOid.isEmpty() && (bildirenKurum.isEmpty() || dosyaNo.isEmpty() || adSoyadUnvan.isEmpty()))
				ExceptionHandler.throwCSException("HC043 - Sorgu Kriterlerine uygun haciz dosyası bulunamaması halinde, kriterlerin tümünün girilmesi zorunludur");

			String aliciFaxNo = CacheUtil.getGeneralParamByKeyCode("HC44_RESMI_MUZAYEDE_FORM_ALICI_FAXNO").getKeyValue();
			String alici = "", faxNo = "";
			if (!aliciFaxNo.equals("")) {
				String[] obj = aliciFaxNo.split(";");
				alici = obj[0].toString();
				faxNo = obj[1].toString();
			}

			if (distInfoOid.equals("")) {
				outbag.put("CORE_DATA", 0, "TARIH", new MKKDateTime(tarih).toDateString("/"));
				outbag.put("CORE_DATA", 0, "ICRA_VERGI_HESAP_NO", icraVergiHesapNo);
				outbag.put("CORE_DATA", 0, "ALICI", alici);
				outbag.put("CORE_DATA", 0, "FAX_NO", faxNo);
				outbag.put("CORE_DATA", 0, "BILDIREN_KURUM", bildirenKurum);
				outbag.put("CORE_DATA", 0, "DOSYA_NO", dosyaNo + " E");

				outbag.put("CORE_DATA", 0, "YATIRIMCI", adSoyadUnvan);

				outbag.put("CORE_DATA", 0, "UYE_KODU", "");
				outbag.put("CORE_DATA", 0, "ISIN", "");
				outbag.put("CORE_DATA", 0, "BORSA_KODU", "");
				outbag.put("CORE_DATA", 0, "ISIN_DESC", "");
				outbag.put("CORE_DATA", 0, "AMOUNT", "0");

				outbag.put("CORE_DATA", 0, "MADDE_MKK_2_EVET", "");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_2_HAYIR", "X");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_3_EVET", "");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_3_HAYIR", "");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_4_EVET", "");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_4_HAYIR", "");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_5_EVET", "");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_5_HAYIR", "");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_6", "");
				outbag.put("CORE_DATA", 0, "MADDE_MKK_7", "");
			}
			else {
				int count = 0;
				String yatirimci = "";
				Query<?> query = session.createQuery("select di from DistressInformation di " +
						"where di.objid = :objid ");
				query.setParameter("objid", distInfoOid);
				List list = query.list();
				if (list.size() > 0) {
					boolean isBalExist = false;
					DistressInformation di = (DistressInformation) list.get(0);
					if (di.getDistressInvOid() != null) {
						SP tmp = new SP();
						tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
						tmp.put("OID", di.getDistressInvOid());
						tmp.put("INV_STAT", "ALL");
						tmp = ServiceExecuter.execute(tmp);
						if (tmp.existsAndNotBlank("FIRST_NAME"))
							yatirimci = tmp.getAsString("FIRST_NAME") + " " + tmp.getAsString("LAST_NAME");
						else
							yatirimci = tmp.getAsString("TITLE");
					}
					SP balanceSp = DistressUtil.findDistBalanceByDistInfo(di.getObjid());

					boolean hasClNomBearOrNonActiveBal = hasClosedNomOrBearOrNonActiveDistBalance(balanceSp);

					boolean hasDistInjunctInfo = DistressUtil.getDistInjunctByRegNoOid(di.getDistressInvOid(), KSPConstants.ACTIVE,
							di.getExecutiveOffice(), di.getFileNo());
					for (int index = 0; index < balanceSp.getSize("MKK_HC_TABLO"); index++) {
						if (hasDistInjunctInfo) {
							outbag.put("CORE_DATA", index, "MADDE_MKK_3_EVET", "");
							outbag.put("CORE_DATA", index, "MADDE_MKK_3_HAYIR", "X");
						}
					}
					// ------------------------------------------------------------------------------
					// Sadece A ektanımlı, fon olmayan ve aktif kıymetlerin
					// listelenmesi isteniyor.
					// Aktif kıymetler için bkz. "isIsinMicActive()"
					// ------------------------------------------------------------------------------
					String[] mfAddDefCodeList = CacheUtil.getGeneralParamValue(KSPConstants.GP_MF_ADD_DEF_CODE_LIST, "A,A1,A2").trim().split(",");

					for (int index = 0; index < balanceSp.getSize("MKK_HC_TABLO"); index++) {
						if (((ArrayUtils.contains(mfAddDefCodeList, balanceSp.getAsString("MKK_HC_TABLO", index, "EK_TANIM")))
								&& !balanceSp.getAsString("MKK_HC_TABLO", index, "SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_FON))
								&& DistressUtil.isIsinMicActive(balanceSp.getAsString("MKK_HC_TABLO", index, "MIC"),
										balanceSp.getAsString("MKK_HC_TABLO", index, "ISIN"), "")) {
							isBalExist = true;
							outbag.put("CORE_DATA", count, "TARIH", new MKKDateTime(tarih).toDateString("/"));
							outbag.put("CORE_DATA", count, "ICRA_VERGI_HESAP_NO", icraVergiHesapNo);
							outbag.put("CORE_DATA", count, "ALICI", alici);
							outbag.put("CORE_DATA", count, "FAX_NO", faxNo);
							outbag.put("CORE_DATA", count, "BILDIREN_KURUM", di.getExecutiveOffice());
							outbag.put("CORE_DATA", count, "DOSYA_NO", di.getFileNo() + " E");

							outbag.put("CORE_DATA", count, "YATIRIMCI", yatirimci);
							outbag.put("CORE_DATA", count, "UYE_KODU", balanceSp.getAsString("MKK_HC_TABLO", index, "UYE_KODU"));

							outbag.put("CORE_DATA", count, "ISIN", balanceSp.getAsString("MKK_HC_TABLO", index, "ISIN"));
							outbag.put("CORE_DATA", count, "BORSA_KODU", balanceSp.getAsString("MKK_HC_TABLO", index, "EXCH_CODE"));

							outbag.put("CORE_DATA", count, "ISIN_DESC", balanceSp.getAsString("MKK_HC_TABLO", index, "ISIN_DESC"));
							outbag.put("CORE_DATA", count, "AMOUNT", new BigDecimal(balanceSp.getAsString("MKK_HC_TABLO", index, "ADET")).toString());

							outbag.put("CORE_DATA", count, "MADDE_MKK_2_EVET", "X");
							outbag.put("CORE_DATA", count, "MADDE_MKK_2_HAYIR", "");
							if (!hasDistInjunctInfo) {
								outbag.put("CORE_DATA", count, "MADDE_MKK_3_EVET", "X");
								outbag.put("CORE_DATA", count, "MADDE_MKK_3_HAYIR", "");
							}

							outbag.put("CORE_DATA", count, "MADDE_MKK_4_EVET", "X");
							outbag.put("CORE_DATA", count, "MADDE_MKK_4_HAYIR", "");
							if (balanceSp.existsKey("IS_ODEME_YASAKLI") && balanceSp.get("IS_ODEME_YASAKLI").toBoolean()) {
								outbag.put("CORE_DATA", count, "MADDE_MKK_5_EVET", "X");
								outbag.put("CORE_DATA", count, "MADDE_MKK_5_HAYIR", "");
							}
							else {
								outbag.put("CORE_DATA", count, "MADDE_MKK_5_EVET", "");
								outbag.put("CORE_DATA", count, "MADDE_MKK_5_HAYIR", "X");
							}
							outbag.put("CORE_DATA", count, "MADDE_MKK_6", balanceSp.existsKey("MBR_LIST") ? balanceSp.getAsString("MBR_LIST") : "");
							outbag.put("CORE_DATA", count, "MADDE_MKK_7", balanceSp.existsKey("HK_LIST") ? balanceSp.getAsString("HK_LIST") : "");
							count++;
						}
					}

					if (!isBalExist) {
						outbag.put("CORE_DATA", count, "TARIH", new MKKDateTime(tarih).toDateString("/"));
						outbag.put("CORE_DATA", count, "ICRA_VERGI_HESAP_NO", icraVergiHesapNo);
						outbag.put("CORE_DATA", count, "ALICI", alici);
						outbag.put("CORE_DATA", count, "FAX_NO", faxNo);
						outbag.put("CORE_DATA", count, "BILDIREN_KURUM", di.getExecutiveOffice());
						outbag.put("CORE_DATA", count, "DOSYA_NO", di.getFileNo() + " E");

						outbag.put("CORE_DATA", count, "YATIRIMCI", yatirimci);

						outbag.put("CORE_DATA", count, "UYE_KODU", "");
						outbag.put("CORE_DATA", count, "BORSA_KODU", "");
						outbag.put("CORE_DATA", count, "ISIN", "");
						outbag.put("CORE_DATA", count, "ISIN_DESC", "");
						outbag.put("CORE_DATA", count, "AMOUNT", "0");

						// ---------------------------------------------------------------------------------------------------
						// Eğer haciz bakiyesinde KH/KN ektanımlı ve aktif
						// olmayan kıymetler var ise 2. madde seçili olacak
						// ---------------------------------------------------------------------------------------------------
						if (hasClNomBearOrNonActiveBal) {
							outbag.put("CORE_DATA", count, "MADDE_MKK_2_EVET", "X");
							outbag.put("CORE_DATA", count, "MADDE_MKK_2_HAYIR", "");
						}
						else {
							outbag.put("CORE_DATA", count, "MADDE_MKK_2_EVET", "");
							outbag.put("CORE_DATA", count, "MADDE_MKK_2_HAYIR", "X");
						}
						if (!hasDistInjunctInfo) {
							outbag.put("CORE_DATA", count, "MADDE_MKK_3_EVET", "");
							outbag.put("CORE_DATA", count, "MADDE_MKK_3_HAYIR", "X");
						}
						outbag.put("CORE_DATA", count, "MADDE_MKK_4_EVET", "");
						outbag.put("CORE_DATA", count, "MADDE_MKK_4_HAYIR", "");
						outbag.put("CORE_DATA", count, "MADDE_MKK_5_EVET", "");
						outbag.put("CORE_DATA", count, "MADDE_MKK_5_HAYIR", "");
						outbag.put("CORE_DATA", count, "MADDE_MKK_6", "");
						outbag.put("CORE_DATA", count, "MADDE_MKK_7", "");
					}

					OfficialActuonPrintList offActPrintList = new OfficialActuonPrintList();
					offActPrintList.setDistInfo(di);
					offActPrintList.setPrintDate(new MKKDateTime(true).toDateString());
					offActPrintList.setMsgIdOid(msgIdOid);
					session.save(offActPrintList);
					session.flush();
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outbag;
	}

	/**
	 * Haciz bakiyesinde kapalı nama veya hamiline ektanımlı bakiye olup olmadığını kontrol eder. Böyle bir bakiye varsa <code>true <code> döndürür. Kapalı nama veya hamiline ektanımlı bakiye yoksa
	 * veya hiç haciz bakiyesi yoksa <code>false<code> döndürür. Kapalı nama veya hamiline olup da yasaklı veya intifalı (KHXY123, KNOX456 gibi) bakiye olduğunda da <code>true<code> dönmesi
	 * beklenmektedir.
	 * 
	 * @param spBal Haciz bakiye SP'si
	 * @return boolean Kapalı nama yada hamiline ektanımlı bakiye olup olmadığı
	 * @throws KSPException
	 */
	private final static boolean hasClosedNomOrBearOrNonActiveDistBalance(SP spBal) throws KSPException {
		if (spBal.getSize("MKK_HC_TABLO") > 0) {
			for (int i = 0; i < spBal.getSize("MKK_HC_TABLO"); i++) {
				String addDefCode = spBal.existsKey("MKK_HC_TABLO", i, "EK_TANIM") ? spBal.getAsString("MKK_HC_TABLO", i, "EK_TANIM") : "";
				String mic = spBal.existsKey("MKK_HC_TABLO", i, "MIC") ? spBal.getAsString("MKK_HC_TABLO", i, "MIC") : "";
				String isin = spBal.existsKey("MKK_HC_TABLO", i, "ISIN") ? spBal.getAsString("MKK_HC_TABLO", i, "ISIN") : "";

				if ((DistressConstants.ADD_DEF_DIGIT_KAPALI == DistressUtil.getAddDefDigit(addDefCode, 1) &&
						(DistressConstants.ADD_DEF_DIGIT_NAMA == DistressUtil.getAddDefDigit(addDefCode, 2)
								|| DistressConstants.ADD_DEF_DIGIT_HAMILINE == DistressUtil.getAddDefDigit(addDefCode, 2)))
						|| !DistressUtil.isIsinMicActive(mic, isin, ""))
					return true;
			}
			return false;
		}
		else
			return false;
	}

	@AuroraService(serviceName = AuroraServiceEnum.HC44_HAS_REG_NO_ANY_PRINT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_HC44_HAS_REG_NO_ANY_PRINT_LIST)
 public static CSBag anyRegNoPrintList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		String distInfoOid = inBag.existsBagKey("DIST_INFO_OID") ? inBag.get("DIST_INFO_OID").toString() : "";

		try {
			session = HibernateUtil.getSession();
			String result = "0";
			Query qry = session.createQuery("select list from OfficialActuonPrintList list " +
					"where list.distInfo.distressInvOid = (select d.distressInvOid from DistressInformation d where d.objid =:objid) ");
			qry.setParameter("objid", distInfoOid);
			Iterator it = qry.iterate();
			if (it.hasNext())
				result = "1";

			StringBuilder text = new StringBuilder();
			while (it.hasNext()) {
				OfficialActuonPrintList list = (OfficialActuonPrintList) it.next();
				text.append(MKKDateTimeUtil.formatAsDateSlash(MKKDateTimeUtil.parseMKKDateFormattedString(list.getPrintDate())) + "-");
			}
			outBag.put("RESULT", result);
			outBag.put("TEXT", "Bu sicil için" + text.toString()
					+ "tarihinde resmi müzayede formu dolduruldu, satış işlemlerini kontrol edin. İşleme devam etmek istiyor musunuz?");
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

}