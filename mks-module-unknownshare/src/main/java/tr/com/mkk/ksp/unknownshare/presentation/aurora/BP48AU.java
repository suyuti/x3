
package tr.com.mkk.ksp.unknownshare.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_APPROVE_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BOL_TCKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BOL_VKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_ORGANIZATION_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ERROR_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXTRA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_MKK_DESTRUCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ITABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OTABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKNVKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KspServiceParamConstants.SERVICE_KEY_CHOOSE;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.aurora.utility.mks.constants.PaginationConstants;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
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
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareConstants;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * Bilinmeyen Paylar kapsamında yer alan "Fizikselden Kaydiye Geçiş" ekranı için ekran fonksiyonlarının karşılandığı class.
 * 
 * @author vdogan
 * @ex-author buner
 */

public class BP48AU extends AuroraScreenUI {

	private static final String EXCEPTION_KEY_ANY_RECORD_MUST_BE_SELECETED = "Herhangi bir kayıt seçilmiş olmalıdır.";
	private static final String REF_NO_STR = "AND SDE.DEMAT_REF_NO IN (";
	private static final String NOTIF_KEY_ORDER_SUCCEFULLY_RECOREDED = "Emir sisteme başarı ile kaydedilmiştir.";
	private static final String EXCEPTION_KEY_YOU_DID_NOT_SELECT_ANY_RECORD = "Herhangi bir kayıt seçmediniz.";
	private static final String MSG_KEY_YOUR_MSG = " Mesajınız ";

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP48_DETAIL_KO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP48_DETAIL_KO)
	public static final CSBag getBP48DetailForKO(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select MAX(im.mic.mic), MAX(im.isin.isin), MAX(mb.mbrId),sc.refNo, MAX(sc.updateDate), MAX(sc.approvalDate),  ");
			queryBuilder.append("       SUM(sc.amount), MAX(sc.firstName), MAX(sc.lastName), MAX(sc.statDesc), MAX(sc.title), MAX(sc.mernis), ");
			queryBuilder.append("       MAX(sc.vkn), MAX(sc.divDeficientCouponNo), MAX(sc.divExtraCouponNo), MAX(sc.preDeficientCouponNo), MAX(sc.preExtraCouponNo) ");
			queryBuilder.append("  from YtmTransferEntrance as sc, Member as mb, IsinsMic as im, SecAdditionalDef as sad ");
			queryBuilder.append(" where sc.addDefOid = sad.objid ");
			queryBuilder.append("   and sc.issuerMbrIdOid = mb.objid ");
			queryBuilder.append("   and sc.isinMicOid = im.objid ");
			queryBuilder.append("   and sc.opStat =:opStat ");

			if (!inBag.get(PARAM_KEY_MBR_CODE).toString().equals(""))
				queryBuilder.append("and mb.mbrId like :mbrCode ");

			if (!inBag.get(PARAM_KEY_ISIN).toString().equals(""))
				queryBuilder.append("and im.isin.isin like :isin ");

			if (!inBag.get(PARAM_KEY_REF_NO).toString().equals(""))
				queryBuilder.append("and sc.refNo = :refNo ");

			if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals("") && inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION)
			        && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
				queryBuilder.append("and sc.updateDate = to_date(:approveDate, 'YYYYMMDD') ");
			else if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals("") && inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION)
			        && !inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
				queryBuilder.append("and sc.approvalDate = to_date(:approveDate, 'YYYYMMDD') ");

			queryBuilder.append("group by sc.refNo ");

			Session session = HibernateUtil.getSession();

			int maxRowCount = PaginationConstants.PAGINATION_MAX_ROW_COUNT_DEFAULT_VALUE;
			String maxRowCountStr = CacheUtil.getGeneralParamByKeyCode("UNKNOWNSHARE_BP48_MAX_ROW_COUNT", "").getKeyValue();
			if (StringUtils.isNotBlank(maxRowCountStr))
				maxRowCount = Integer.parseInt(maxRowCountStr);

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setMaxResults(maxRowCount);
			query.setParameter("opStat", opStat);

			if (!inBag.get(PARAM_KEY_MBR_CODE).toString().equals(""))
				query.setParameter("mbrCode", inBag.get(PARAM_KEY_MBR_CODE).toString());

			if (!inBag.get(PARAM_KEY_ISIN).toString().equals(""))
				query.setParameter("isin", inBag.get(PARAM_KEY_ISIN).toString());

			if (!inBag.get(PARAM_KEY_REF_NO).toString().equals(""))
				query.setParameter("refNo", inBag.get(PARAM_KEY_REF_NO).toBigDecimal());

			if (inBag.existsBagKey(PARAM_KEY_APPROVE_DATE) && !inBag.get(PARAM_KEY_APPROVE_DATE).toString().equals(""))
				query.setParameter("approveDate", inBag.get(PARAM_KEY_APPROVE_DATE).toString());

			List<Object[]> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] record = list.get(i);
				outBag.put(PARAM_KEY_OTABLE, i, "MIC", (String) record[0]);
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_ISIN, (String) record[1]);
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_MBR_ID, (String) record[2]);
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_REF_NO, ((BigDecimal) record[3]).toString());

				if (inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION) && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_APPROVE_DATE, record[4] == null ? "" : (String) record[4]);
				else
					outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_APPROVE_DATE, record[5] == null ? "" : (String) record[5]);

				outBag.put(PARAM_KEY_OTABLE, i, "TOTAL_AMOUNT", ((BigDecimal) record[6]).toString());
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_FIRST_NAME, ((String) record[7]));
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_LAST_NAME, ((String) record[8]));
				outBag.put(PARAM_KEY_OTABLE, i, "ACIKLAMA", ((String) record[9]));
				outBag.put(PARAM_KEY_OTABLE, i, "UNVAN", ((String) record[10]));
				outBag.put(PARAM_KEY_OTABLE, i, PARAM_KEY_TCKNVKN, (record[11] != null ? (BigDecimal) record[11] : (BigDecimal) record[12]).toString());
				outBag.put(PARAM_KEY_OTABLE, i, "T_EKSIK_KUPON", ((String) record[13]));
				outBag.put(PARAM_KEY_OTABLE, i, "T_FAZLA_KUPON", ((String) record[14]));
				outBag.put(PARAM_KEY_OTABLE, i, "Y_EKSIK_KUPON", ((String) record[15]));
				outBag.put(PARAM_KEY_OTABLE, i, "Y_FAZLA_KUPON", ((String) record[16]));
			}

			setPaginationParams(outBag, "UNKNOWNSHARE_BP48_PAGESIZE", "UNKNOWNSHARE_BP48_MAX_ROW_COUNT", "UNKNOWNSHARE_BP48_SELECT_ALL_ALLOWED");
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Fizikselden Kaydiye Geçiş bilgileri girilmiş olan verileri sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan girilmiş olan Fizikselden Kaydiye Geçiş bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Sisteme kaydedilecek olan kaydın kaydedilme durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP48_SAVE)
	public static CSBag save(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
		if (typeCount == 0)
			ExceptionHandler.throwCSException("Kayıt Girmiş olmalısınız.");

		CSBag outBag = new CSBag();
		SP spin = new SP();
		String error = ErrorConstants._0000_errorCode;
		String refNo = "";
		String onayMsg = "";

		SP spGV = new SP();
		int order = 0;

		try {
			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_NEW_BP48,
			        CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			BigDecimal refNbr = new BigDecimal(UnknownShareUtil.getRefNo("SEQ_UNKNOWN_REF_NO"));

			spin.put(PARAM_KEY_MBR_ID       , inBag.get(PARAM_KEY_MBR_ID).toString());
			spin.put(PARAM_KEY_ISIN         , inBag.get(PARAM_KEY_ISIN).toString());
			spin.put(PARAM_KEY_MIC          , inBag.get(PARAM_KEY_MIC).toString());
			spin.put(PARAM_KEY_BOL_TCKN     , inBag.get(PARAM_KEY_BOL_TCKN).toString());
			spin.put(PARAM_KEY_BOL_VKN      , inBag.get(PARAM_KEY_BOL_VKN).toString());
			spin.put(PARAM_KEY_TCKNVKN      , inBag.get(PARAM_KEY_TCKNVKN).toString());
			spin.put(PARAM_KEY_FIRST_NAME   , inBag.get(PARAM_KEY_FIRST_NAME).toString());
			spin.put(PARAM_KEY_LAST_NAME    , inBag.get(PARAM_KEY_LAST_NAME).toString());
			spin.put(PARAM_KEY_TITLE        , inBag.get(PARAM_KEY_TITLE).toString());

			if ("".equals(inBag.get(PARAM_KEY_TCKNVKN).toString()))
				throw new KSPException(ErrorConstants.TM956_errorCode, "TCKN ve VKN alanlarından biri dolu olmalıdır. ");
			if ("1".equals(inBag.get(PARAM_KEY_BOL_TCKN).toString()) && inBag.get(PARAM_KEY_TCKNVKN).toString().length() != 11)
				throw new KSPException(ErrorConstants.TM913_errorCode, "TCKN alanı nümerik ve 11 karakter uzunluğunda olmalıdır. ");
			else if ("1".equals(inBag.get(PARAM_KEY_BOL_VKN).toString()) && (inBag.get(PARAM_KEY_TCKNVKN).toString().length() != 10 && inBag.get(PARAM_KEY_TCKNVKN).toString().length() != 11))
				throw new KSPException(ErrorConstants.HK87_errorCode, "VKN alanı nümerik ve 10 karakter uzunluğunda olmalıdır. ");

			String bannedIsins = CacheUtil.getGeneralParamByKeyCode("BP48_ALLOWED_ISINS", "").getKeyValue();

			if (!bannedIsins.contains(inBag.get(PARAM_KEY_ISIN).toString()))
				throw new KSPException(ErrorConstants.BP030_errorCode, "İlgili kıymet için YTM devir gerçekleştirilemez.");

			String kupurDoviz = inBag.get("DOVIZ_KUPUR").toString();
			BigDecimal totalAmount = new BigDecimal(inBag.get("TOTAL_AMOUNT").toString());
			BigDecimal totalAmountReel = new BigDecimal(0);

			for (int i = 0; i < typeCount; i++) {
				BigDecimal bigdecimalBir = new BigDecimal(1);
				BigDecimal strSeriNo = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 0).toString());
				BigDecimal endSeriNo = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 1).toString());
				BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(bigdecimalBir);
				BigDecimal kupur = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 5).toString());

				BigDecimal temp = intStrEndSeriNo.multiply(kupur);

				if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL) && temp.scale() > 4) {
					MkkLogger.log(MkkLevel.WARN, "Adet sıfırdan sonra 4 hane olmalıdır.");
					throw new KSPException(ErrorConstants.TM427_errorCode, "Adet sıfırdan sonra 4 hane olmalıdır.");
				}
				totalAmountReel = totalAmountReel.add(temp);
			}
			if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL)) {
				String errorMsg = "Toplam adet sıfırdan sonra 3 hane olmalıdır.";
				totalAmountReel = numberControl(totalAmountReel, 3, RoundingMode.UNNECESSARY, ErrorConstants.TM425_errorCode, errorMsg);
			}

			if ((totalAmountReel).subtract(totalAmount).signum() != 0) {
				if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRL))
					throw new KSPException(ErrorConstants.B058_errorCode, "Toplam tutar yanlış");

				else if (kupurDoviz.equals(KSPConstants.CURR_CODE_TRY))
					throw new KSPException(ErrorConstants.B057_errorCode, "Toplam tutar yanlış");
			}

			int totalCertCount = 0;
			BigDecimal bigdecimalBir = new BigDecimal(1);
			/* Tevdiat Sertifika adedi kontrolünde kullanılacaktır. */
			for (int i = 0; i < typeCount; i++) {
				BigDecimal strSeriNo = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 0).toString());
				BigDecimal endSeriNo = new BigDecimal(inBag.get(PARAM_KEY_ITABLE, i, 1).toString());
				BigDecimal intStrEndSeriNo = (endSeriNo.subtract(strSeriNo)).add(bigdecimalBir);
				totalCertCount += intStrEndSeriNo.intValue();
			}

			int maxCertCount = Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("BP48_CSV_TEVDIAT_SERTIFIKA_COUNT", Integer.toString(KSPConstants.DEFAULT_BP12_CSV_TEVDIAT_SERTIFIKA_COUNT)).getKeyValue());

			if (totalCertCount > maxCertCount)
				throw new KSPException(ErrorConstants.X009_errorCode,
				        "Tevdiat sertifika adedi toplami limiti asmaktadir, tevdiat kayitlarini tekrar gönderiniz.");

			for (int i = 0; i < typeCount; i++) {
				order = i + 1;
				spin.put("STR_SERI_NO"      , inBag.get(PARAM_KEY_ITABLE, i, 0).toString());
				spin.put("END_SERI_NO"      , inBag.get(PARAM_KEY_ITABLE, i, 1).toString());
				spin.put("AMOUNT"           , inBag.get(PARAM_KEY_ITABLE, i, 2).toString());
				spin.put("TERTIP"           , inBag.get(PARAM_KEY_ITABLE, i, 3).toString());
				spin.put("TERTIP_GRUBU"     , inBag.get(PARAM_KEY_ITABLE, i, 4).toString());
				spin.put("KUPUR"            , inBag.get(PARAM_KEY_ITABLE, i, 5).toString());
				spin.put("DOVIZ_KUPUR"      , kupurDoviz);
				spin.put("HAMILINE_NAMA"    , inBag.get(PARAM_KEY_ITABLE, i, 6).toString());
				spin.put("TEMETTU_KUPON_NO" , inBag.get(PARAM_KEY_ITABLE, i, 7).toString());
				spin.put("RUCHAN_KUPON_NO"  , inBag.get(PARAM_KEY_ITABLE, i, 8).toString());
				spin.put("ACIKLAMA"         , inBag.get(PARAM_KEY_ITABLE, i, 10).toString());
				spin.put("T_EKSIK_KUPON"    , inBag.get(PARAM_KEY_ITABLE, i, 11).toString());
				spin.put("T_FAZLA_KUPON"    , inBag.get(PARAM_KEY_ITABLE, i, 12).toString());
				spin.put("Y_EKSIK_KUPON"    , inBag.get(PARAM_KEY_ITABLE, i, 13).toString());
				spin.put("Y_FAZLA_KUPON"    , inBag.get(PARAM_KEY_ITABLE, i, 14).toString());
				spin.put(PARAM_KEY_ORDER_INDEX, new BigDecimal("1"));
				spin.put(PARAM_KEY_REF_NO, refNbr.toString());

				spin.setServiceName(MksServiceEnum.BP48_NEW);
				spGV = serviceExecuterBP48New(spin, order);
			}

			makeNotification(spGV, ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir.", "1", true);
			String msgType = KSPConstants.BILINMEYEN_PAYLAR;
			String msgFunction = UnknownShareConstants.PURPOSE_APPROVE_BP48;
			String mbrID = spin.getAsString("SENDER_MEMBER");
			String userCode = spin.getAsString("SENDER");
		
			if (!askForPrivilage(inBag, msgType, msgFunction, mbrID, userCode, false).isEmpty()) {
				spin.remove("MSG_FUNCTION_OID");
				spin.put("PURPOSE", UnknownShareConstants.PURPOSE_APPROVE_BP48);
				spin.setServiceName(MksServiceEnum.BP48_APPROVE);
				spGV = ServiceExecuter.execute(spin);

				refNo = spGV.getAsString(PARAM_KEY_REF_NO);
			}
			StringBuilder msg = new StringBuilder();
			msg.append(MSG_KEY_YOUR_MSG + spin.getAsString(PARAM_KEY_MESSAGE_ID) + " mesaj ve " + spGV.getAsString(PARAM_KEY_REF_NO));
			msg.append(" referans numarası ve ile sistemimize kaydedilmiştir." + "\n");
			msg.append(onayMsg);

			String refNoStr = REF_NO_STR + refNo + ")";

			outBag.put(PARAM_KEY_ERROR_CODE, error);
			outBag.put(PARAM_KEY_REF_NO, refNo);
			outBag.put(PARAM_KEY_EXTRA, refNoStr);

			createSuccessScreenMessage(outBag, spin.getAsString(PARAM_KEY_MESSAGE_ID), msg.toString());

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static BigDecimal numberControl(BigDecimal number, int scale, RoundingMode roundingMode, String errorConstCode, String errorMsg) throws KSPException {

		try {
			number = number.divide(new BigDecimal(1000000), scale, roundingMode);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			throw new KSPException(errorConstCode, errorMsg);
		}
		return number;
	}

	private static SP serviceExecuterBP48New(SP spin, int order) throws CSException, KSPException {
		SP serviceSP = new SP();
		try {
			serviceSP = ServiceExecuter.execute(spin);
		}
		catch (KSPException e) {
			ExceptionHandler.throwCSException(order + ". SATIR HATALI\n" + e.getCode() + ": " + e.getMessage());
		}
		return serviceSP;
	}

	/**
	 * Fizikselden Kaydiye Geçiş bilgileri onay/iptal emirlerini sisteme kaydetmek üzere karşılayan metot.
	 * 
	 * @param inBag Ekrandan tablo içerisinden onay/iptal işlemi için seçilmiş olan kaydın bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @return outBag Onay/iptal durumuna çevrilmek istenen kaydın durum bilgilerini içeren {@link tr.com.mkk.aurora.auroracore.utility.CSBag CSBag} tipindeki paket.
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP48_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
		boolean selected = false;
		for (int i = 0; i < typeCount; i++) {
			if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
				selected = true;
				break;
			}
		}
		if (!selected)
			ExceptionHandler.throwCSException(EXCEPTION_KEY_ANY_RECORD_MUST_BE_SELECETED);

		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP orderResult = new SP();
		int orderIndex = 1;

		try {
			String button = inBag.get("button").toString();

			if (StringUtils.isEmpty(button))
				ExceptionHandler.throwCSException("ORDER Tipi tanımsız");

			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, button.equals("ONAY") ? UnknownShareConstants.PURPOSE_APPROVE_BP48 : UnknownShareConstants.PURPOSE_CANCEL_BP48,
			        CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			if (button.equals("ONAY")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
						serviceExecuterBP48Operations(spin, orderIndex, MksServiceEnum.BP48_APPROVE, orderResult, false, inBag, false);
						orderIndex++;
					}
				}
				if (orderIndex == 1) {
					ExceptionHandler.throwCSException(EXCEPTION_KEY_YOU_DID_NOT_SELECT_ANY_RECORD);
				}
			}
			else if (button.equals("IPTAL")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
						serviceExecuterBP48Operations(spin, orderIndex, MksServiceEnum.BP48_CANCEL, orderResult, false, inBag, false);
						orderIndex++;
					}
				}
				if (orderIndex == 1) {
					ExceptionHandler.throwCSException(EXCEPTION_KEY_YOU_DID_NOT_SELECT_ANY_RECORD);
				}
			}
			else {
				ExceptionHandler.throwCSException("Basılmış olan button algılanamadı");
			}

			outBag = UnknownShareUtil.putSuccessScreenMessageAndRefNo(outBag, orderResult, spin);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP48_PROCESS_KO_IPTAL)
	public static CSBag processKOIptal(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
		boolean selected = false;
		for (int i = 0; i < typeCount; i++) {
			if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
				selected = true;
				break;
			}
		}
		if (!selected)
			ExceptionHandler.throwCSException(EXCEPTION_KEY_ANY_RECORD_MUST_BE_SELECETED);

		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		SP spin = new SP();
		int orderIndex = 1;

		try {
			spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, UnknownShareConstants.PURPOSE_REFUSE_REGISTRATION_YTM,
			        CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));

			for (int i = 0; i < typeCount; i++) {
				if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
					spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
					orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
					serviceExecuterBP48Operations(spin, orderIndex, MksServiceEnum.BP48_CANCEL_ACCEPT, orderResult, false, inBag, false);
					orderIndex++;
				}
			}

			outBag = UnknownShareUtil.putSuccessScreenMessageAndRefNo(outBag, orderResult, spin);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP48_PROCESS_KO)
	public static CSBag processKO(CSBag inBag) throws CSException {
		int typeCount = inBag.getSize(PARAM_KEY_ITABLE);
		String opStat = inBag.get(PARAM_KEY_OP_STAT).toString();
		boolean selected = false;
		boolean isMKKDestruction = false;
		for (int i = 0; i < typeCount; i++) {
			if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
				selected = true;
				break;
			}
		}
		if (!selected)
			ExceptionHandler.throwCSException(EXCEPTION_KEY_ANY_RECORD_MUST_BE_SELECETED);

		CSBag outBag = new CSBag();
		SP spin = new SP();
		SP orderResult = new SP();
		int orderIndex = 1;

		try {

			if (inBag.existsBagKey(PARAM_KEY_IS_MKK_DESTRUCTION) && inBag.get(PARAM_KEY_IS_MKK_DESTRUCTION).toString().equals("1"))
				isMKKDestruction = true;

			String button = inBag.get("button").toString();
			String purposeDestOrAccept = isMKKDestruction ? UnknownShareConstants.PURPOSE_DESTRUCTION_BP48 : UnknownShareConstants.PURPOSE_ACCEPT_BP48;
			String purposeDestOrAcceptApproveYTMTrans = isMKKDestruction ? UnknownShareConstants.PURPOSE_DESTRUCTION_BP48 : UnknownShareConstants.PURPOSE_ACCEPT_APPROVE_YTM_TRANSFER;
			if (opStat.equals("ON")) {
				spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, button.equals("ONAY") ? purposeDestOrAccept
				        : UnknownShareConstants.PURPOSE_REFUSE_BP48, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));
			}
			else {
				spin.putAll(createMessage(inBag, KSPConstants.BILINMEYEN_PAYLAR, button.equals("ONAY")
				        ? purposeDestOrAcceptApproveYTMTrans
				        : UnknownShareConstants.PURPOSE_ACCEPT_APPROVE_CANCEL_YTM_TRANSFER, CSSession.getSession().getSessionParameter(PARAM_KEY_CORE_ORGANIZATION_ID).toString()));
			}

			if (button.equals("ONAY")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
						MksServiceEnum serviceNameEnum = isMKKDestruction ? MksServiceEnum.BP48_DESTRUCTION : MksServiceEnum.BP48_ACCEPT;
						serviceExecuterBP48Operations(spin, orderIndex, serviceNameEnum, orderResult, true, inBag, true);

						orderIndex++;
					}
				}
				if (orderIndex == 1) {
					ExceptionHandler.throwCSException(EXCEPTION_KEY_YOU_DID_NOT_SELECT_ANY_RECORD);
				}
			}
			else if (button.equals("IPTAL")) {
				for (int i = 0; i < typeCount; i++) {
					if (inBag.get(PARAM_KEY_ITABLE, i, SERVICE_KEY_CHOOSE).toString().equals("1")) {
						spin.put(PARAM_KEY_REF_NO, inBag.get(PARAM_KEY_ITABLE, i, PARAM_KEY_REF_NO).toString());
						orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
						serviceExecuterBP48Operations(spin, orderIndex, MksServiceEnum.BP48_REFUSE, orderResult, false, inBag, false);
						orderIndex++;
					}
				}
				if (orderIndex == 1) {
					ExceptionHandler.throwCSException(EXCEPTION_KEY_YOU_DID_NOT_SELECT_ANY_RECORD);
				}
			}
			else {
				ExceptionHandler.throwCSException("Basılmış olan button algılanamadı");
			}

			outBag = UnknownShareUtil.putSuccessScreenMessageAndRefNo(outBag, orderResult, spin);

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_BP48_GET_DENOM_BY_ISIN, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_BP48_GET_DENOM_BY_ISIN)
	public static CSBag getDenomByIsin(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			Query<Denomination> query = session.createQuery("select dem from Denomination as dem, Isin as isn where isn.objid=dem.isin and isn.isin=:isin and dem.destructionStat='N'  ");

			query.setParameter("isin", inBag.get(PARAM_KEY_ISIN).toString());

			List<Denomination> list = query.list();
			if (!list.isEmpty()) {
				Denomination dem = list.get(0);
				String kuponNo = dem.getDividentCouponno().toString() + " - " + dem.getPreemptiveCouponno().toString();
				outBag.put("KUPON_NO", kuponNo);
			}
			else
				outBag.put("KUPON_NO", "");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	public static SP serviceExecuterBP48Operations(SP spin, int orderIndex, MksServiceEnum serviceNameEnum, SP orderResult, boolean isRefNo, CSBag inBag, boolean isOpStat) throws KSPException, CSException {
		SP serviceSP = new SP();
		try {
			
			if(isOpStat)
				spin.put("OP_STAT", inBag.get("OP_STAT").toString());
			
			spin.put(PARAM_KEY_ORDER_INDEX, orderIndex);
			spin.setServiceName(serviceNameEnum);
			serviceSP = ServiceExecuter.executeInNewTx(spin);
			if (isRefNo)
				spin.put(PARAM_KEY_REF_NO, serviceSP.getAsString(PARAM_KEY_REF_NO));

			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, ErrorConstants._0000_errorCode);
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_DESC, NOTIF_KEY_ORDER_SUCCEFULLY_RECOREDED);
			if (!serviceNameEnum.equals(MksServiceEnum.BP48_CANCEL))
				orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_REF_NO, serviceSP.getAsString(PARAM_KEY_REF_NO));
		}
		catch (KSPException e) {
			makeNotification(spin, e.getCode(), e.getMessage(), String.valueOf(orderIndex), true);
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_CODE, e.getCode());
			orderResult.put(PARAM_KEY_LIST, orderIndex, PARAM_KEY_ERROR_DESC, e.getMessage());
		}
		return serviceSP;
	}
}
