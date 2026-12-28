/*
 * Created on 29.May.2006
 *
 * To change the template for this generated file go to Window - Preferences -
 * Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.dibs.orm.DIBSCoupon;
import tr.com.mkk.ksp.dibs.orm.DIBSDesc;

@Component(name = MksComponent.Dibs)
public class TM64 {

	@MksService(serviceName = MksServiceEnum.DIBS_MENKULKIYMET_ITFA_KURU_FAIZ_ORANI_GUNCELLEME)
	public SP updateItfaKuruFaizOrani(SP spin) throws KSPException {
		SP spout = new SP();
		Session session = null;
		Iterator it = null;

		String itfaAciklama = "", kuponAciklama = "";
		try {
			itfaAciklama = CacheUtil.getGeneralParamByKeyCode("ITFA_ACIKLAMA").getKeyValue();
			kuponAciklama = CacheUtil.getGeneralParamByKeyCode("KUPON_ACIKLAMA").getKeyValue();
		}
		catch (Exception e) {
			throw new KSPException("ITFA_ACIKLAMA ve KUPON_ACIKLAMA parametreleri Genel Parametreler listesinde tanımlı olmalıdır.");
		}

		try {
			session = HibernateUtil.getSession();

			if (!spin.existsKey("MESSAGE_OID")) {
				if (!spin.existsKey("TYPE"))
					spin.put("TYPE", KSPConstants.KIYMET_TANIMLAMA);
				if (!spin.existsKey("PURPOSE"))
					spin.put("PURPOSE", DIBSConstants.TM64_PURPOSE);
				spin.put("SENDER", KSPConstants.EMKT_USER);
				spin.put("SENDER_MEMBER", KSPConstants.MKK_CODE);
				spin.putAll(DIBSUtil.call_ACCESS_CONTROL_PROCESS_MESSAGE(spin));
			}
			else {
				if (!spin.existsKey("TYPE"))
					spin.put("TYPE", KSPConstants.KIYMET_TANIMLAMA);
				if (!spin.existsKey("PURPOSE"))
					spin.put("PURPOSE", DIBSConstants.TM64_PURPOSE);
			}

			SP privilage = DIBSUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(spin);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının işlem yetkisi olmalıdır.");
			}

			// Isin, Mic kontrolleri yapılır...
			String kiymetKodu = spin.getAsString("ISIN").trim();
			if (kiymetKodu.length() != 12)
				throw new KSPException(ErrorConstants.H067_errorCode,
						"ISIN Uzunluğu 12 karakter olmalı, ilk 2 karakteri alfabetik olmalı ve son karakteri nümerik olmalıdır.");
			if (Character.isDigit(kiymetKodu.charAt(0)) || Character.isDigit(kiymetKodu.charAt(1)))
				throw new KSPException(ErrorConstants.H067_errorCode,
						"ISIN Uzunluğu 12 karakter olmalı, ilk 2 karakteri alfabetik olmalı ve son karakteri nümerik olmalıdır.");
			if (!Character.isDigit(kiymetKodu.substring(kiymetKodu.length() - 1).toCharArray()[0]))
				throw new KSPException(ErrorConstants.H067_errorCode,
						"ISIN Uzunluğu 12 karakter olmalı, ilk 2 karakteri alfabetik olmalı ve son karakteri nümerik olmalıdır.");

			if (!Tools.isStringLowerCaseOrHasSpaces(kiymetKodu))
				throw new KSPException(ErrorConstants.T099_errorCode, "ISIN kodu bosluksuz olmali, küçük harf içermemelidir");

			SP kiymetSp = DIBSUtil.getIsinByIsinCode(kiymetKodu);
			if (!(kiymetSp.existsKey("ISIN_OID") && !kiymetSp.getAsString("ISIN_OID").equals("")))
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN kodu tanımlı olmalıdır.", new String[] { kiymetKodu });

			SP micSp = DIBSUtil.getMicByMicCode(DIBSConstants.DIBS_MIC_CODE);
			if (!(micSp.existsKey("MIC_OID") && !micSp.getAsString("MIC_OID").equals("")))
				throw new KSPException(ErrorConstants.H048_errorCode, "MIC kodu tanımlı olmalıdır.", new String[] { DIBSConstants.DIBS_MIC_CODE });
			micSp = null;

			SP isinMicSp = DIBSUtil.getIsinMicByIsinAndMic(kiymetKodu, DIBSConstants.DIBS_MIC_CODE);
			if (!(isinMicSp.existsKey("ISIN_MIC_OID") && !isinMicSp.getAsString("ISIN_MIC_OID").equals("")))
				throw new KSPException(ErrorConstants.H010_errorCode, "ISIN + MIC kodu, MENKUL KIYMET listesinde bulunmalidir.");

			String aciklama = spin.getAsString("ACIKLAMA").trim();

			if (aciklama.equals(itfaAciklama)) {
				Query<?> query = session.createQuery("select dd from DIBSDesc dd " +
						"where dd.isinOid = :isinOid ");
				query.setParameter("isinOid", kiymetSp.getAsString("ISIN_OID"));
				it = query.iterate();
				if (!it.hasNext())
					throw new KSPException(ErrorConstants.TM494_errorCode,
							"Mesajda yer alan Açiklama alani genel parametreler arasinda yer alan ITFA_ACIKLAMA parametre degeri ile ayni ise ilgili kiymet için DIBS_DESC tablosunda kayit olmalidir.");
				else {
					DIBSDesc dd = (DIBSDesc) it.next();
					BigDecimal faizOrani = null;
					BigDecimal itfaKuru = null;
					try {
						faizOrani = new BigDecimal(spin.getAsString(DIBSConstants.LBL_FAIZ_ORANI).trim());
					}
					catch (Exception e) {
						throw new KSPException("Faiz oranı değeri numerik olmalıdır.");
					}
					try {
						itfaKuru = new BigDecimal(spin.getAsString("DOVIZ_KURU").trim());
					}
					catch (Exception e) {
						throw new KSPException("Döviz Kuru değeri numerik olmalıdır.");
					}
					dd.setFaizOrani(faizOrani);
					dd.setItfaKuru(itfaKuru);
					session.update(dd);
					session.flush();
				}
			}
			else if (aciklama.equals(kuponAciklama)) {
				String vadeTarihi = MKKDateTimeUtil
				        .formatAsMKKDate(MKKDateTimeUtil.parseDateDotFormattedString(spin.getAsString(DIBSConstants.LBL_VADE_TARIHI)));
				Query<?> query = session.createQuery("select dc from DIBSCoupon dc " +
						"where dc.isinOid = :isinOid " +
						"and dc.faizOdemeTarihi = to_date(:vadeTarihi, 'yyyymmdd')");
				query.setParameter("isinOid", kiymetSp.getAsString("ISIN_OID"));
				query.setParameter("vadeTarihi", vadeTarihi);
				it = query.iterate();
				if (!it.hasNext())
					throw new KSPException(ErrorConstants.TM495_errorCode,
							"Mesajda yer alan Açiklama alani genel parametreler arasinda yer alan KUPON_ACIKLAMA parametre degeri ile ayni ise ilgili kiymet için DIBS_COUPON tablosunda kayit olmalidir.");
				else {
					DIBSCoupon dc = (DIBSCoupon) it.next();
					BigDecimal faizOrani = null;
					BigDecimal itfaKuru = null;
					try {
						faizOrani = new BigDecimal(spin.getAsString(DIBSConstants.LBL_FAIZ_ORANI).trim());
					}
					catch (Exception e) {
						throw new KSPException("Faiz oranı değeri numerik olmalıdır.");
					}
					try {
						itfaKuru = new BigDecimal(spin.getAsString("DOVIZ_KURU").trim());
					}
					catch (Exception e) {
						throw new KSPException("Döviz Kuru değeri numerik olmalıdır.");
					}
					dc.setFaizOrani(faizOrani);
					dc.setItfaKuru(itfaKuru);
					session.update(dc);
					session.flush();
				}
			}
			else
				throw new KSPException(ErrorConstants.TM493_errorCode,
						"Mesajda yer alan Açiklama alani genel parametreler arasinda yer alan ITFA_ACIKLAMA veya KUPON_ACIKLAMA parametre degerlerinden biri ile ayni olmalidir.");

			DIBSUtil.deleteDibsGuncByIsinOid(kiymetSp.getAsString("ISIN_OID"));

			DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return spout;
	}

}