package tr.com.mkk.ksp.rightusing;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author yyilmaz
 * @date 05.12.2008
 * @see HK62,HK63
 * 
 */

// HK64 HALKA AÇIK PAY TEMETTÜSÜ ERKEN TAHSİLİ DÖNÜŞÜM CSV İŞLEMLERİ
@Component(name = MksComponent.RightUsing)
public class HK64 {

	// MKK_HK_64_PROCESS_CSV
	@MksService(serviceName = MksServiceEnum.MKK_HK_64_PROCESS_CSV)
	public void processMessage_CSV(SP orderSP) throws KSPException {
		SP order = new SP();
		SP temp = null;
		Session session = null;
		CsvReader csv = null;

		try {
			session = HibernateUtil.getSession();
			/** Gelen CSV parse ediliyor */
			String csvString = orderSP.getAsString(RightUsingConstants.MESSAGE_CSV);
			csv = CsvReader.parse(csvString);
			if (orderSP.existsKey(RightUsingConstants.MESSAGE_CSV))
				orderSP.remove(RightUsingConstants.MESSAGE_CSV);

			/** CSV'den dönen kayıt sayısınca adım adım işlem yapılıyor */
			while (csv.readRecord()) {

				/** Her Bir CSV satırı order isimli SP'ye atılıyor. */

				/**
				 * CSV Kayıtlarından ilgili her bir kayıt üzerinde işlem yapılıyor
				 */

				/**
				 * CSV loglarını tutabilmek için ilgili emrin detayı içeri gönderilir
				 */
				order.put(RightUsingConstants.MSG_CHANNEL, RightUsingConstants.MSG_CHANNEL_CSV);
				/** Emir bilgisi bir String'de tutuluyor. */
				order.put("CSV_ROW", csv.getRawRecord());

				/**
				 * CSV işlemlerinde ortak olarak kullanılan mesajlaşma bilgileri
				 */
				order.put(RightUsingConstants.MESSAGE_MESSAGE_ID, orderSP.getAsString(RightUsingConstants.MESSAGE_MESSAGE_ID));
				order.put(RightUsingConstants.MESSAGE_MESSAGE_OID, orderSP.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID));
				order.put(RightUsingConstants.MESSAGE_SENDER_MEMBER_CODE, orderSP.getAsString(RightUsingConstants.MESSAGE_SENDER_MEMBER_CODE));
				order.put("TYPE", orderSP.getAsString("TYPE"));
				order.put(RightUsingConstants.MESSAGE_SENDER_USER_TYPE, orderSP.getAsString(RightUsingConstants.MESSAGE_SENDER_USER_TYPE));
				order.put(RightUsingConstants.MESSAGE_SENDER_USER, orderSP.getAsString(RightUsingConstants.MESSAGE_SENDER_USER));
				order.put(RightUsingConstants.MESSAGE_PURPOSE, orderSP.getAsString(RightUsingConstants.MESSAGE_PURPOSE));
				order.put(RightUsingConstants.MESSAGE_SENDER_REFERENCE, orderSP.getAsString(RightUsingConstants.MESSAGE_SENDER_REFERENCE));
				order.put(RightUsingConstants.MESSAGE_SEQUENCE_NO, csv.getCurrentRecord() + 1);
				order.put(KSPConstants.HAK_KULLANIM, KSPConstants.HAK_KULLANIM);
				order.put("ORDER_INDEX", csv.get(0));

				temp = new SP();

				/** CSV'de var olan bilgilerin alınması lazım. */

				temp.put("ORDER_INDEX", csv.get(0));
				temp.put("ISLEMTIPI", csv.get(1));
				temp.put("UYE", csv.get(2));
				temp.put("HESAP", csv.get(3));
				temp.put("ALT_HESAP", csv.get(4));
				temp.put("MIC", csv.get(5));
				temp.put("ISIN", csv.get(6));
				temp.put("EK_TANIM", csv.get(7));
				temp.put("CANCEL_AMOUNT", csv.get(8));

				String csvRow = order.getAsString("CSV_ROW");

				/** TM627 : Emir sıra numarası dosya bazında tek olmalıdır. */
				/*
				 * if(!StringUtils.isEmpty(csv.get(0))) { Bu kontrol ortak CSV yapısında oldugu için spectdekine uyulmadı. }
				 */

				/** U067: Üye kodu tanımlı olmalıdır. */
				if (!StringUtils.isEmpty(csv.get(2))) {

					String mbrIdOid = null;
					SP mbrIdOidSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER(csv.get(2), "", "");
					if (mbrIdOidSP.existsKey("MBR_OID"))
						mbrIdOid = mbrIdOidSP.getAsString("MBR_OID");

					if (null == mbrIdOid) {
						KSPException ex = new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.");
						RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
						continue;
					}
				}

				/**
				 * HK113: İşlem yapan üye kodu ile dosyada yer alan üye kodu aynı olmalıdır.
				 */
				if (!StringUtils.isEmpty(csv.get(2))) {
					if (!order.getAsString(RightUsingConstants.MESSAGE_SENDER_MEMBER_CODE).equals(csv.get(2))) {
						KSPException ex = new KSPException(ErrorConstants.HK113_errorCode, "İşlem yapan üye kodu ile dosyada yer alan üye kodu aynı olmalıdır.");
						RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
						continue;
					}
				}

				/** TM114: Hesap No mesajdaki üyede açılmış olmalıdır. */
				if (!StringUtils.isEmpty(csv.get(3))) {
					if (null == RightUsingUtil.getAccountOid((csv.get(2)), csv.get(3))) {
						KSPException ex = new KSPException(ErrorConstants.TM114_errorCode, "Hesap No mesajdaki üyede açılmış olmalıdır.");
						RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
						continue;
					}
				}

				/** HK98: Alt hesap kodu SERB, HAPS veya YBLK olmalıdır. */
				if (!StringUtils.isEmpty(csv.get(4))) {
					if (!(csv.get(4)).equals("SERB")
							&& !(csv.get(4)).equals("HAPS")
							&& !(csv.get(4)).equals("YBLK")) {
						KSPException ex = new KSPException(ErrorConstants.HK98_errorCode, "Alt hesap kodu SERB, HAPS veya YBLK olmalıdır.");
						RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
						continue;
					}
				}

				/** H001: MIC kodu, ISIN kodu tanımlı olmalıdır. */
				if (!StringUtils.isEmpty(csv.get(5))
						|| !StringUtils.isEmpty(csv.get(6))) {
					if (!RightUsingUtil.getDefinedIsinMic(csv.get(6), csv.get(5)).existsKey("ISIN_MIC_OID")) {
						KSPException ex = new KSPException(ErrorConstants.H001_errorCode, "MIC kodu, ISIN kodu tanımlı olmalıdır.");
						RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
						continue;
					}
					else {
						String isinMicOid = RightUsingUtil.getIsinMicOid(csv.get(6), csv.get(5));
						temp.put("ISIN_MIC_OID", isinMicOid);
					}
				}

				/** TM407: EkTanım kodu tanımlı olmalıdır. */
				if (!StringUtils.isEmpty(csv.get(7))) {
					if (null == RightUsingUtil.getAddDefOid(csv.get(7))) {
						KSPException ex = new KSPException(ErrorConstants.TM407_errorCode, "EkTanım kodu tanımlı olmalıdır.");
						RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
						continue;
					}
				}

				/**
				 * HK99: Mesajda yer alan ISIN koduna ait erken temettü talep edilebilecek temettü işlemi bulunamadı.
				 */
				if (!StringUtils.isEmpty(csv.get(6))) {
					StringBuilder queryStr = new StringBuilder();
					queryStr.append("select rui.refNo ");
					queryStr.append("  from RightUsingInfo rui,RuInfoDivident rid, IsinsMic im ");
					queryStr.append(" where rui.objid=rid.ruRefOid ");
					queryStr.append("   and im.objid=rui.isinMicOid ");
					queryStr.append("   and rui.opStat='ON' ");
					queryStr.append("   and rui.capIncDate > :today ");
					queryStr.append("   and im.isin.isin=:isin ");
					queryStr.append("   and im.mic.mic=:mic ");

					Query<?> query = session.createQuery(queryStr.toString());

					query.setParameter("isin", csv.get(6));
					query.setParameter("mic", csv.get(5));
					query.setParameter("today", new MKKDateTime(true).getTime());

					List resultList = query.list();

					if (resultList.size() == 0) {
						KSPException ex = new KSPException(ErrorConstants.HK99_errorCode, "Mesajda yer alan ISIN koduna ait erken temettü talep edilebilecek temettü işlemi bulunamadı.");
						RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
						continue;
					}
					else
						temp.put("REF_NO", query.list().get(0).toString());
				}

				/**
				 * HK103: Talep giriş emirlerinde iletilen ek tanım kodu A olmalı veya AX ile başlamalıdır.
				 */
				if (!StringUtils.isEmpty(csv.get(7))) {
					if (csv.get(1).equals("GR")) {
						if (!csv.get(7).equals("A")
								&& !csv.get(7).substring(0, 2).equals(
										"AX")) {
							KSPException ex = new KSPException(ErrorConstants.HK103_errorCode, "Talep giriş emirlerinde iletilen ek tanım kodu A olmalı veya AX ile başlamalıdır.");
							RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
							continue;
						}
					}
				}

				/**
				 * HK104: Talep iptal emirlerinde iletilen ek tanım kodu AK ile başlamalıdır.
				 */
				if (!StringUtils.isEmpty(csv.get(7))) {
					if (csv.get(1).equals("IP")) {
						if ((csv.get(7).length() < 2) || (!csv.get(7).substring(0, 2).equals("AK"))) {
							KSPException ex = new KSPException(ErrorConstants.HK104_errorCode, "Talep giriş emirlerinde iletilen ek tanım kodu AK ile başlamalıdır.");
							RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
							continue;
						}
					}
				}

				/**
				 * HK100: Talep adedi sıfırdan büyük, numerik ve (23,3) formatında olmalıdır.
				 */
				if (!StringUtils.isEmpty(csv.get(8))) {
					if (csv.get(8).equals("0")) {
						KSPException ex = new KSPException(ErrorConstants.HK100_errorCode, "Talep adedi sıfırdan büyük, numerik ve (23,3) formatında olmalıdır.");
						RightUsingUtil.logCsv(order.getAsString("MESSAGE_OID"), order.getAsString("ORDER_INDEX"), csvRow, ex);
						continue;
					}
					// Talep Adedi kontrolu genel olarak parametre kontrollerinde yapılmaktadır.
				}

				/**
				 * HK102: Talep adedi hesabın bakiyesinden büyük olmamalıdır.
				 */
				/*
				 * if(!StringUtils.isEmpty(csv.get(9))) { Bu kontrol Erdal tarafından HK62'de yapılmış,spectekine uyulmadı. }
				 */

				// Ortak Mesaj Bilgileri Aşağıdaki İlgili Servislere Gidecek.
				temp.put(RightUsingConstants.MESSAGE_MESSAGE_OID, orderSP.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID));
				temp.put(RightUsingConstants.MESSAGE_MESSAGE_ID, orderSP.getAsString(RightUsingConstants.MESSAGE_MESSAGE_ID));
				temp.put(RightUsingConstants.MESSAGE_PURPOSE, orderSP.getAsString(RightUsingConstants.MESSAGE_PURPOSE));
				temp.put(RightUsingConstants.MESSAGE_SENDER_MEMBER_CODE, orderSP.getAsString(RightUsingConstants.MESSAGE_SENDER_MEMBER_CODE));
				temp.put(RightUsingConstants.MESSAGE_SENDER_USER, orderSP.getAsString(RightUsingConstants.MESSAGE_SENDER_USER));
				temp.put("CSV_ROW", csv.getRawRecord());

				// Talep giriş ise
				if (csv.get(1).equals("GR")) {
					temp.setServiceName(MksServiceEnum.HK62_ADD_DIV_PAYMENT);
					ServiceExecuter.executeInQueue(temp, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
				}

				// Talep iptal ise
				if (csv.get(1).equals("IP")) {
					temp.setServiceName(MksServiceEnum.SERVICE_HK63_IPTAL_GIRIS);
					ServiceExecuter.executeInQueue(temp, JMSConstants.WEBLOGIC_JMS_RIGHTUSING_QUEUE);
				}

			} // end for
		} // end try
		catch (Exception e) {
			RightUsingUtil.logCsv(orderSP.getAsString(RightUsingConstants.MESSAGE_MESSAGE_OID), order.getAsString("ORDER_INDEX"), order.getAsString("CSV_ROW"),
					new KSPException(e));
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
	}// end method

}// end class