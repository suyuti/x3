package tr.com.mkk.ksp.dibs;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.IsinTransactionFactorModel;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.dibs.internal.DIBSConstants;
import tr.com.mkk.ksp.dibs.internal.DIBSUtil;
import tr.com.mkk.ksp.securities.orm.IsinTransactionFactor;
import tr.com.mkk.ksp.securities.orm.SecType;

@Component(name = MksComponent.Dibs)
public class TM57 {

	/**
	 * EMKT_DIBS_MENKULKIYMET_YENI_KIYMET_FIYAT
	 * 
	 */
	@MksService(serviceName = MksServiceEnum.EMKT_DIBS_MENKULKIYMET_YENI_KIYMET_FIYAT)
	public SP createDIBSPrice(SP spin) throws KSPException {
		SP spout = new SP();
		try {
			String isinMicOid;
			for (int i = 0; i < spin.getSize("FIYAT_BILGI_LIST"); i++) {
				String kiymetKodu = spin.getAsString("FIYAT_BILGI_LIST", i, "KIYMET_KODU").trim();
				String resmiGazeteFiyati = spin.getAsString("FIYAT_BILGI_LIST", i, "RESMI_GAZETE_FIYATI");
				String fiyatTarihi = spin.getAsString("FIYAT_BILGI_LIST", i, "FIYAT_TARIHI");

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

				// OR40 ISINMIC geçerlilik kontrolü
				DIBSUtil.validateISIN(kiymetKodu, DIBSConstants.DIBS_MIC_CODE, "", KSPConstants.KIYMET_TANIMLAMA,
				        DIBSConstants.TM57_PURPOSE);

				SP isinMicSp = DIBSUtil.getIsinMicByIsinAndMic(kiymetKodu, DIBSConstants.DIBS_MIC_CODE);
				isinMicOid = isinMicSp.getAsString("ISIN_MIC_OID");
				if (resmiGazeteFiyati.length() > 19 || resmiGazeteFiyati.indexOf(",") > 12)
					throw new KSPException(ErrorConstants.TM492_errorCode,
					        "Kıymet fiyatı toplam 19 karakterden oluşmalı ve (12,6) formatında olmalıdır.");

				BigDecimal kiymetFiyati;
				try {
					kiymetFiyati = new BigDecimal(resmiGazeteFiyati);
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.TM491_errorCode, "Kıymet fiyatı numerik olmalıdır.");
				}

				Query<?> query = HibernateUtil.getSession()
						.createQuery("select st from SecType st, IsinsMic im where im.objid = :isinMicOid and im.isin.detClassCode = st.secTypeCode ");
				query.setParameter("isinMicOid", isinMicOid);
				Iterator it_st = query.iterate();
				SecType secTypeInf = null;

				if (it_st.hasNext())
					secTypeInf = (SecType) it_st.next();
				else
					throw new KSPException(ErrorConstants.TM522_errorCode, "Kıymet tipi tanımlı olmalıdır.", new String[] { kiymetKodu });

				SP tcmbPriceSP = new SP();
				tcmbPriceSP.setServiceName(MksServiceEnum.SECURITIES_CREATE_OR_UPDATE_DIBS_TCMB_PRICE);
				tcmbPriceSP.put("ISIN_MIC_OID", isinMicOid);
				tcmbPriceSP.put("PRICE_DATE", new MKKDateTime(MKKDateTimeUtil.formatDIBSDateEMKT(fiyatTarihi)).toString());
				tcmbPriceSP.put("TCMB_PRICE", kiymetFiyati.multiply(getPriceFactor(isinMicOid, secTypeInf)));
				ServiceExecuter.execute(tcmbPriceSP);
			}

			DIBSUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.", true);
		}
		catch (Exception e) {
			DIBSUtil.call_NOTIFICATION(spin, "1", new KSPException(e).getCode(), new KSPException(e).getSimpleMessage(), true);
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private BigDecimal getPriceFactor(String isinMicOid, SecType secTypeInf) {
		IsinTransactionFactor isinTransactionFactor = new IsinTransactionFactorModel().findIsinTransactionFactorByIsinMicOid(isinMicOid);
		if (isinTransactionFactor != null && isinTransactionFactor.getTransactionFactor() != null
		        && isinTransactionFactor.getTransactionFactor().compareTo(new BigDecimal(KSPConstants.TRANSACTION_FACTOR_GOLD)) == 0)
			return isinTransactionFactor.getPriceFactor();
		else
			return secTypeInf.getPriceFactor();
	}
}