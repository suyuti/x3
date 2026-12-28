package tr.com.mkk.ksp.kapintegration.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEDELLI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BEDELSIZ;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAIL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DETAY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DIVIDENT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DURUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_END_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HATA_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HATA_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HK_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_BIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESAJ_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SAAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SELECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERMAYE_AZALTIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUREC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUREC_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TARIH;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YAYIM_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_YAYIN_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ANNOUNCEMENT_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_END_RECEIVER_DATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EVENT_ID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_EVENT_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MEMBER_DESC;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MESSAGE_STATE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_SENDER_REFERENCE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_START_RECEIVER_DATE;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.GeneralParam;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.kapintegration.internal.KAPConstants;
import tr.com.mkk.ksp.kapintegration.orm.KAPCaMessage;

public class KAPAU extends AuroraScreenUI {
	
	private static final String HATALI       = "Hatalı";
	private static final String KISMI_HATALI = "Kısmi Hatalı";
	private static final String BASARALI     = "Başarılı";
	private static final String YOKSAY       = "Yoksay";
	private static final String GIRIS        = "Giriş";
	private static final String THEN         = " THEN ";

	/**
	 * MKK_REPROCESS_KAP_MESSAGES
	 * 
	 * @param inBag
	 * @return outBag
	 * @throws CSException
	 */
	@SuppressWarnings("resource")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_REPROCESS_KAP_MESSAGES)
 public static CSBag reProcess(CSBag inBag) throws CSException {
		Connection conn = null;
		ResultSet result = null;
		PreparedStatement prep = null;
		CSBag outBag = null;
		SP spMessage = null;

		try {
			outBag = new CSBag();
			conn = JdbcUtil.getConnection(KSPConstants.MKKDS);

			if (inBag.existsBagKey(PARAM_KEY_LIST)) {
				
				String startReceiverDate = inBag.get(PARAM_KEY_START_DATE).toString();
				String endReceiverDate = inBag.get(PARAM_KEY_END_DATE).toString();
				
				validateStartAndEndReceiverDate(startReceiverDate, endReceiverDate);
				
				prep = conn.prepareStatement(getQuery(inBag));
				int i = 1;
				if (inBag.existsBagKey(PARAM_KEY_YAYIM_ID, true, true))
					prep.setString(i++, inBag.get(PARAM_KEY_YAYIM_ID).toString());
				if (inBag.existsBagKey(PARAM_KEY_SUREC_ID, true, true))
					prep.setString(i++, inBag.get(PARAM_KEY_SUREC_ID).toString());
				if (inBag.existsBagKey(PARAM_KEY_REF_NO, true, true))
					prep.setBigDecimal(i++, inBag.get(PARAM_KEY_REF_NO).toBigDecimal());
				if (inBag.existsBagKey(PARAM_KEY_START_DATE, true, true))
					prep.setDate(i++, new java.sql.Date(MKKDateTimeUtil.parseMKKDateFormattedString(startReceiverDate).getTime()));
				if (inBag.existsBagKey(PARAM_KEY_END_DATE, true, true))
					prep.setDate(i++, new java.sql.Date(MKKDateTimeUtil.parseMKKDateFormattedString(endReceiverDate).getTime()));
				if (inBag.existsBagKey(PARAM_KEY_SUREC, true, true))
					prep.setString(i++, "%" + inBag.get(PARAM_KEY_SUREC).toString() + "%");

				prep.setString(i++, "%BIST_%");

				result = prep.executeQuery();

				i = 0;
				while (result.next()) {
					if (result.getBigDecimal(1) != null)
						outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_MESSAGE_ID, result.getBigDecimal(1).longValue());
					if (result.getBigDecimal(2) != null)
						outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_YAYIM_ID, result.getBigDecimal(2).longValue());
					if (result.getBigDecimal(3) != null)
						outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_SUREC_ID, result.getBigDecimal(3).longValue());
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_UYE, result.getString(4));

					if (inBag.existsBagKey(PARAM_KEY_IS_BIST) && inBag.get(PARAM_KEY_IS_BIST).toString().equals("1")) {
						if (StringUtils.contains(result.getString(5), KSPConstants.KAP_EVENT_TYPE_BIST_PROFIT_SHARE))
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_DIVIDENT, true);
						if (StringUtils.contains(result.getString(5), KAPConstants.SUB_EVENT_TYPE_BIST_CAPITAL_INCREASE_WITH_PRICE))
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_BEDELLI, true);
						if (StringUtils.contains(result.getString(5), KAPConstants.SUB_EVENT_TYPE_BIST_CAPITAL_INCREASE_WITHOUT_PRICE))
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_BEDELSIZ, true);
						if (StringUtils.contains(result.getString(5), KAPConstants.SUB_EVENT_TYPE_BIST_CAPITAL_DESCREASE))
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_SERMAYE_AZALTIM, true);
					}
					else {

						if (StringUtils.contains(result.getString(5), KSPConstants.SUB_EVENT_TYPE_CASH_PROFIT_SHARE))
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_DIVIDENT, true);
						if (StringUtils.contains(result.getString(5), KSPConstants.SUB_EVENT_TYPE_CAPITAL_INCREASE_WITH_PAID))
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_BEDELLI, true);
						if (StringUtils.contains(result.getString(5), KSPConstants.SUB_EVENT_TYPE_CAPITAL_INCREASE_WITHOUT_PAID))
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_BEDELSIZ, true);
						if (StringUtils.contains(result.getString(5), KSPConstants.SUB_EVENT_TYPE_LOT_CONVERSION))
							outBag.put(PARAM_KEY_TABLE, i, "PAY_DONUSUM", true);
						if (StringUtils.contains(result.getString(5), KSPConstants.SUB_EVENT_TYPE_CAPITAL_DESCREASE))
							outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_SERMAYE_AZALTIM, true);
					}

					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_TARIH, result.getString(6));
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_SAAT, result.getString(7));
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_HK_TYPE, result.getString(8));
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_STATE, result.getString(9));
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_REF_NO, result.getString(10));
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID, result.getString(11));
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE, result.getString(12));
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_DETAIL, "");
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_LOG, "");

					i++;
				}
			}
			else {

				spMessage = createMessage(inBag, KSPConstants.KAP, KAPConstants.PURPOSE_KAP_REPROCESS_MESSAGE);

				boolean isChecked = false;
				for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {

					if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toString().equals("1"))
						isChecked = true;

				}

				if (!isChecked)
					ExceptionHandler.throwCSException("Lütfen en az bir kayıt seçiniz!");

				for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {
					if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toString().equals("1")) {
						GeneralParam removeErrorCheck = CacheUtil.getGeneralParamByKeyCode("KAP_REPROCESS_REMOVE_ERROR_CHECK");
						if (removeErrorCheck != null && removeErrorCheck.getKeyValue().equals("Y")) {
							// remove message and notification
							if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_STATE).toString().equals(BASARALI)) {
								prep = conn.prepareStatement("update MESSAGES m set RECORD_STATUS = 'D' where m.SENDER_REF = ? and RECORD_STATUS = 'A'");
								prep.setString(1, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE).toString());
								prep.executeUpdate();
								prep.close();

								prep = conn.prepareStatement("update NOTIFICATIONS m set RECORD_STATUS = 'D' where m.SENDER_NOTIF_REFNO = ? and RECORD_STATUS = 'A'");
								prep.setString(1, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_REFERENCE).toString());
								prep.executeUpdate();
								prep.close();
							}
						}
						else {
							if (!(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_STATE).toString().equals(HATALI) || inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_STATE).toString().equals(KISMI_HATALI)))
								throw new KSPException(ErrorConstants.KAP06_errorCode, "Yeniden işlenecek olan kaydın durumu Hatalı ya da Kısmi hatalı olmalıdır.");
						}

						SP serviceSP = new SP();
						serviceSP.setServiceName(MksServiceEnum.KAP4_REPROCESS_KAP_CA_MESSAGES);
						serviceSP.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.execute(serviceSP);
					}
				}

				createSuccessScreenMessage(outBag, spMessage.getAsString(PARAM_KEY_MESSAGE_ID), null);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			JdbcUtil.closeAll(conn, prep, result);
		}
		return outBag;
	}
	
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_REPROCESS_KAP_OSBA_MESSAGES)
	public static CSBag listOsbaTable(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			
			Session session = HibernateUtil.getSession();
			Query<KAPCaMessage> query;
			
			if (inBag.existsBagKey(PARAM_KEY_LIST)) {

				String announcementID  	 = inBag.get(PARAM_KEY_YAYIN_ID).toString();
				String senderReference 	 = inBag.get(PARAM_KEY_MESAJ_NO).toString();
				String startReceiverDate = inBag.get(PARAM_KEY_START_DATE).toString();
				String endReceiverDate   = inBag.get(PARAM_KEY_END_DATE).toString();
				String messageState      = inBag.get(PARAM_KEY_DURUM).toString();
				String memberDesc        = inBag.get(PARAM_KEY_UYE_DESC).toString();
				String eventType         = inBag.get(PARAM_KEY_SUREC).toString();
				String eventId           = inBag.get(PARAM_KEY_SUREC_ID).toString();
				
				validateStartAndEndReceiverDate(startReceiverDate, endReceiverDate);
				
				StringBuilder sqlQueryBuilder = new StringBuilder();

				sqlQueryBuilder.append("select kcm from KAPCaMessage kcm  ");
				sqlQueryBuilder.append(" where 1=1 ");

				if (StringUtils.isNotBlank(announcementID)) {
					sqlQueryBuilder.append("  and kcm.announcementId = :announcementID");
				}
				if (StringUtils.isNotBlank(eventId)) {
					sqlQueryBuilder.append("  and kcm.eventId = :eventId");
				}
				if (StringUtils.isNotBlank(messageState)) {
					sqlQueryBuilder.append("  and kcm.messageState = :messageState");
				}
				if (StringUtils.isNotBlank(memberDesc)) {
					sqlQueryBuilder.append("  and kcm.issuerTitle like :memberDesc");
				}
				if (StringUtils.isNotBlank(senderReference)) {
					sqlQueryBuilder.append("  and kcm.senderReference= :senderReference ");
				}
				if (StringUtils.isNotBlank(startReceiverDate)) {
					sqlQueryBuilder.append("  and trunc (kcm.receivedDate) >= to_date(:startReceiverDate,'yyyymmdd')");
				}
				if (StringUtils.isNotBlank(endReceiverDate)) {
					sqlQueryBuilder.append("  and trunc (kcm.receivedDate) <= to_date(:endReceiverDate,'yyyymmdd')");
				}
				
				if (StringUtils.isNotBlank(eventType)) {
					sqlQueryBuilder.append("  and kcm.eventType = :eventType");
				}else {
					sqlQueryBuilder.append("  and kcm.eventType in('SPA', 'SPAF')");
				}
				sqlQueryBuilder.append(" order by kcm.receivedDate "); 
				
				query = session.createQuery(sqlQueryBuilder.toString());

				if (StringUtils.isNotBlank(announcementID)) {
					query.setParameter(QUERY_PARAM_ANNOUNCEMENT_ID, new BigDecimal(announcementID));
				}
				if (StringUtils.isNotBlank(eventId)) {
					query.setParameter(QUERY_PARAM_EVENT_ID, new BigDecimal(eventId));
				}
				if (StringUtils.isNotBlank(senderReference)) {
					query.setParameter(QUERY_PARAM_SENDER_REFERENCE, senderReference);
				}
				if (StringUtils.isNotBlank(startReceiverDate)) {
					query.setParameter(QUERY_PARAM_START_RECEIVER_DATE, startReceiverDate);
				}
				if (StringUtils.isNotBlank(endReceiverDate)) {
					query.setParameter(QUERY_PARAM_END_RECEIVER_DATE, endReceiverDate);
				}
				if (StringUtils.isNotBlank(eventType)) {
					query.setParameter(QUERY_PARAM_EVENT_TYPE, eventType);
				}
				if (StringUtils.isNotBlank(messageState)) {
					query.setParameter(QUERY_PARAM_MESSAGE_STATE, messageState);
				}
				if (StringUtils.isNotBlank(memberDesc)) {
					query.setParameter(QUERY_PARAM_MEMBER_DESC,  memberDesc + "%" );
				}
				
				
				int index = 0;

				List<KAPCaMessage> list = query.list();
				for (KAPCaMessage kapCaMessage : list) {
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_OBJID         , Tools.defaultEmptyIfNull(kapCaMessage.getObjid()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_MESSAGE_ID    , Tools.defaultEmptyIfNull(kapCaMessage.getSenderReference()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_YAYIM_ID      , Tools.defaultEmptyIfNull(String.valueOf(kapCaMessage.getAnnouncementId())));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_SUREC_ID      , Tools.defaultEmptyIfNull(String.valueOf(kapCaMessage.getEventId())));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_UYE           , Tools.defaultEmptyIfNull(kapCaMessage.getIssuerTitle()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_SUREC         , Tools.defaultEmptyIfNull(kapCaMessage.getEventType()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_TARIH         , kapCaMessage.getReceivedDate()    == null ? "" : MKKDateTimeUtil.formatAsMKKDate(kapCaMessage.getReceivedDate()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_SAAT          , kapCaMessage.getReceivedDate()    == null ? "" : MKKDateTimeUtil.formatAsTime(kapCaMessage.getReceivedDate()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_DURUM         , getState(kapCaMessage.getMessageState()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_HATA_KODU     , Tools.defaultEmptyIfNull(kapCaMessage.getErrorCode()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_HATA_ACIKLAMA , Tools.defaultEmptyIfNull(kapCaMessage.getErrorDesc()));
					outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_DETAY         , HibernateUtil.clobToString(kapCaMessage.getCaMessage()));
					index++;
				}
			}
			else {

				boolean isChecked = false;
				for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {

					if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toString().equals("1"))
						isChecked = true;
				}

				if (!isChecked)
					ExceptionHandler.throwCSException("Lütfen en az bir kayıt seçiniz!");
				boolean checkUpdate = false;
				for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {
					if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_SELECT).toString().equals("1")) {
						if (!(StringUtils.equals(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_DURUM).toString(), HATALI) || StringUtils.equals(inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_DURUM).toString(), KISMI_HATALI))) {
							throw new KSPException(ErrorConstants.KAP06_errorCode, "Yeniden işlenecek olan kaydın durumu Hatalı ya da Kısmi hatalı olmalıdır.");
						}
						else {
							SP serviceSP = new SP();
							serviceSP.setServiceName(MksServiceEnum.KAP4_REPROCESS_KAP_CA_MESSAGES);
							serviceSP.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
							ServiceExecuter.execute(serviceSP);
							checkUpdate = true;
						}
					}
				}
				if (checkUpdate) {
					createScreenMessage(outBag, "Hatalı (HT) ya da Kısmi Hatalı (HK) olan kayıtların Durum kodu GR olarak güncellenmiştir. ");
				}
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@SuppressWarnings("unused")
	private static String getState(String messageState) {
		String state = "";
		if (StringUtils.equals(messageState, KSPConstants.KAP_HT))
			state = HATALI;
		else if (StringUtils.equals(messageState, KSPConstants.KAP_HK))
			state = KISMI_HATALI;
		else if (StringUtils.equals(messageState, KSPConstants.KAP_OK))
			state = BASARALI;
		else if (StringUtils.equals(messageState,  KSPConstants.KAP_YS))
			state = YOKSAY;
		else if (StringUtils.equals(messageState, KSPConstants.KAP_GR))
			state = GIRIS;

		return state;
	}


 
	public static String getQuery(CSBag inBag) throws CSException  {

		
		StringBuilder queryBuilder = new StringBuilder("");

		queryBuilder.append("SELECT M.MESSAGE_ID AS MESAJ_NO, ");
		queryBuilder.append("K.ANNOUNCEMENT_ID AS YAYIM_ID, ");
		queryBuilder.append("K.EVENT_ID AS SUREC_ID, ");
		queryBuilder.append("K.ISSUER_TITLE AS UYE, ");
		queryBuilder.append("K.SUB_EVENT_TYPE AS SUREC, ");
		queryBuilder.append("TO_CHAR (K.RECEIVED_DATE, 'YYYYMMDD') AS TARIH, ");
		queryBuilder.append("TO_CHAR (K.RECEIVED_DATE, 'HH24MISS') AS SAAT, ");
		queryBuilder.append("CASE ");
		queryBuilder.append("WHEN     K.CANCEL_FLAG IS NULL ");
		queryBuilder.append("AND K.UPDATE_FLAG IS NULL ");
		queryBuilder.append("AND K.CORRECTION_FLAG IS NULL ");
		queryBuilder.append(THEN);
		queryBuilder.append("'Yeni Kayıt' ");
		queryBuilder.append("WHEN K.UPDATE_FLAG IS NOT NULL OR K.CORRECTION_FLAG IS NOT NULL ");
		queryBuilder.append(THEN);
		queryBuilder.append("'Güncelleme' ");
		queryBuilder.append("WHEN K.CANCEL_FLAG IS NOT NULL ");
		queryBuilder.append(THEN);
		queryBuilder.append("'İptal' ");
		queryBuilder.append("ELSE ");
		queryBuilder.append("'' ");
		queryBuilder.append("END ");
		queryBuilder.append("AS ISLEM_TURU, ");
		queryBuilder.append("DECODE (K.MSG_STATE, ");
		queryBuilder.append("'HT', 'Hatalı', ");
		queryBuilder.append("'HK', 'Kısmi Hatalı', ");
		queryBuilder.append("'OK', 'Başarılı', ");
		queryBuilder.append("'YS', 'Yoksay', ");
		queryBuilder.append("'GR', 'Giriş') ");
		queryBuilder.append("AS DURUM, ");
		queryBuilder.append("I.RU_REFNO AS RU_REFNO, ");
		queryBuilder.append("K.OBJID AS OBJID, ");
		queryBuilder.append("K.SENDER_REFERENCE AS REFERENCE ");
		queryBuilder.append("FROM       KAP_CA_MESSAGES K, MESSAGES M ,SEC_RU_INFOS I ");

		queryBuilder.append("WHERE     1 = 1 ");
		queryBuilder.append(" AND K.RECORD_STATUS = 'A' ");

		queryBuilder.append(" AND I.KAP_EVENT_ID(+) = K.EVENT_ID ");
		queryBuilder.append(" AND I.RECORD_STATUS(+) = 'A'");
		queryBuilder.append(" AND M.SENDER_REF(+) = K.SENDER_REFERENCE ");
		queryBuilder.append(" AND M.RECEIVED_DATE(+) = TRUNC (K.RECEIVED_DATE) ");
		queryBuilder.append(" AND M.RECORD_STATUS(+) = 'A' ");

		if (inBag.existsBagKey(PARAM_KEY_YAYIM_ID, true, true))
			queryBuilder.append(" AND K.ANNOUNCEMENT_ID = ? ");
		if (inBag.existsBagKey(PARAM_KEY_SUREC_ID, true, true))
			queryBuilder.append(" AND K.EVENT_ID = ? ");
		if (inBag.existsBagKey(PARAM_KEY_REF_NO, true, true))
			queryBuilder.append(" AND I.RU_REFNO = ? ");
		if (inBag.existsBagKey(PARAM_KEY_START_DATE, true, true))
			queryBuilder.append(" AND trunc(K.RECEIVED_DATE) > ? ");
		if (inBag.existsBagKey(PARAM_KEY_END_DATE, true, true))
			queryBuilder.append(" AND trunc(K.RECEIVED_DATE) < ? ");
		if (inBag.existsBagKey(PARAM_KEY_SUREC, true, true))
			queryBuilder.append(" AND K.SUB_EVENT_TYPE LIKE ? ");
		if (inBag.existsBagKey(PARAM_KEY_IS_BIST) && inBag.get(PARAM_KEY_IS_BIST).toString().equals("1"))
			queryBuilder.append(" AND K.SUB_EVENT_TYPE LIKE ? ");
		else
			queryBuilder.append(" AND K.SUB_EVENT_TYPE NOT LIKE ? ");

		queryBuilder.append("ORDER BY TARIH, SAAT ");

		return queryBuilder.toString();

	}
	
	private static void validateStartAndEndReceiverDate(String startDate, String endDate) throws CSException {
		try {
			int totalDays = MKKDateTimeUtil.getTotalDaysBetweenTwoDate(new MKKDateTime(startDate), new MKKDateTime(endDate));
			int dayCount = Integer.parseInt(CacheUtil.getGeneralParamValue(KAPConstants.GENERAL_PARAM_KAP_MESSAGES_DAYS_BETWEEN_TWO_DATE, "7"));
			
			if(totalDays > dayCount) {
				ExceptionHandler.throwCSException("Başlangıç ve Bitiş tarihleri arasında maksimum 7 gün(1 hafta) olmalıdır.");
			}
		
			if(MKKDateTimeUtil.isBeforeDate(new MKKDateTime(endDate), new MKKDateTime(startDate))) {
				ExceptionHandler.throwCSException("Bitiş tarihi başlangıç tarihinden büyük olmalıdır.");				
			}
		}
		catch (Exception e) {
			handleException(e);
		}
	}

}
