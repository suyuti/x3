package tr.com.mkk.ksp.redemption;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;
import tr.com.mkk.ksp.redemption.orm.OdemeBilgileri;
import tr.com.mkk.ksp.redemption.orm.OdemeYapilmayacaklar;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Redemption)
public class IK48 {

	/**
	 * IK48_GIRIS_LISTELE
	 * 
	 * @param spIn {ISLEM,UYE,HESAP,ALT_HESAP,REF_NO}
	 * @return spout TABLE{ISLEM_TURU,UYE,HESAP,ALT_HESAP,ISIN,BAKIYE,REF_NO, IPTAL_MIKTARI}
	 * @throws KSPException
	 */

	public static final String _OnayIptali = "OI";
	public static final String _IptalOnayIptali = "IOI";

	@MksService(serviceName = MksServiceEnum.IK48_GIRIS_LISTELE)
	public static SP girisListele(SP spIn) throws KSPException {

		SP spout = new SP();
		Session session = null;
		int rowCount = 0;
		List rows = null;
		try {

			String islem = spIn.getAsString("ISLEM");
			String mbrId = spIn.getAsString("UYE");
			String accId = spIn.getAsString("HESAP");
			String subAcc = spIn.getAsString("ALT_HESAP");
			String islemTuru = spIn.getAsString("ISLEM_TURU");
			String refNo = spIn.getAsString("REF_NO");
			String obRefNo = spIn.existsKey("OB_REF_NO") ? spIn.getAsString("OB_REF_NO") : "";
			boolean detailed = spIn.existsKey("DETAILED") && "TRUE".equals(spIn.getAsString("DETAILED"));
			session = HibernateUtil.getSession();

			String queryStr = "select " +
					" ob.odemeYapilacakKiymet.islemTuru, " +
					" aim.memberByMbrIdOid.mbrId, " +
					" aim.mbrAccNo, " +
					" sa.subAccCode, " +
					" im.isin.isin, " +
					" ob.nominal, " +
					" ob.odemeYapilacakKiymet.refNo, " +
					" ob.refNo " +
					(detailed ? ", aim.memberByMbrIdOid.objid, aim.account.objid, sa.objid, im.objid " : "") +
					"from  " +
					" OdemeBilgileri ob, AccsInMbr aim, SubAccount sa, IsinsMic im,SecType st, SecClasses sc " +
					"where 1=1 " +

					" and im.objid=ob.isinMicOid " + // isinmice bagla
					" and aim.account.objid = ob.csdAccIdOid " + // accsInMbr'ye
																	// bagla
					" and sa.objid = ob.subAccountOid " + // subaccounta bagla
					" and ob.odemeYapilacakKiymet.opStat ='GR' " +
					" and ob.opStat=:opStat " +
					" and im.isin.detClassCode = st.secTypeCode " +
					" and st.secClassCodeOid =sc.objid " +
					" and sc.secClassCode !='DB'" +
					(!"".equals(mbrId) ? " and aim.memberByMbrIdOid.mbrId=:mbrId " : "") +
					(!"".equals(accId) ? " and aim.mbrAccNo=:accId " : "") +
					(!"".equals(subAcc) ? " and sa.subAccCode=:subAcc " : "") +
			        (!"".equals(islemTuru) ? " and ob.odemeYapilacakKiymet.islemTuru in :islemTuru " : "") +
					(!"".equals(refNo) ? " and ob.odemeYapilacakKiymet.refNo=:refNo " : "") +
					(!"".equals(obRefNo) ? " and ob.refNo=:obRefNo " : "");

			Query q = session.createQuery(queryStr);

			q.setParameter("opStat", _OnayIptali.equals(islem) ? "GR" : _IptalOnayIptali.equals(islem) ? "OY" : "");
			if (!"".equals(mbrId))
				q.setParameter("mbrId", mbrId);
			if (!"".equals(accId))
				q.setParameter("accId", accId);
			if (!"".equals(subAcc))
				q.setParameter("subAcc", subAcc);
			if (!"".equals(islemTuru))
				q.setParameter("islemTuru", islemTuru);
			if (!"".equals(refNo))
				q.setParameter("refNo", refNo);
			if (!"".equals(obRefNo))
				q.setParameter("obRefNo", obRefNo);
			q.setMaxResults(Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("IK48_GIRIS_LISTELEME_SINIRI", "100").getKeyValue()));
			rows = q.list();
			for (rowCount = 0; rowCount < rows.size(); rowCount++) {

				Object[] cols = (Object[]) rows.get(rowCount);

				spout.put("TABLE", rowCount, "ISLEM_TURU", islemTuruDecode(cols[0].toString()));
				spout.put("TABLE", rowCount, "UYE", cols[1].toString());
				spout.put("TABLE", rowCount, "HESAP", cols[2].toString());
				spout.put("TABLE", rowCount, "ALT_HESAP", cols[3].toString());
				spout.put("TABLE", rowCount, "ISIN", cols[4].toString());
				spout.put("TABLE", rowCount, "BAKIYE", cols[5].toString());
				spout.put("TABLE", rowCount, "REF_NO", cols[6].toString());
				spout.put("TABLE", rowCount, "OB_REF_NO", cols[7].toString());
				if (detailed) {
					spout.put("TABLE", rowCount, "MBR_OID", cols[8].toString());
					spout.put("TABLE", rowCount, "ACC_OID", cols[9].toString());
					spout.put("TABLE", rowCount, "SA_OID", cols[10].toString());
					spout.put("TABLE", rowCount, "IM_OID", cols[11].toString());
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		spout.put("ROW_COUNT", rowCount);
		return spout;
	}

	private static String islemTuruDecode(String islemTuru) {
		return "I".equals(islemTuru) ? "Itfa"
		        : "K".equals(islemTuru) ? "Kupon"
		                : "T".equals(islemTuru) ? "Taksitli Itfa"
		                        : "";
	}

	private static String islemTuruEncode(String islemTuru) {
		return "Itfa".equals(islemTuru) ? "I"
		        : "Kupon".equals(islemTuru) ? "K"
		                : "Taksitli Itfa".equals(islemTuru) ? "T"
		                        : "";
	}

	/**
	 * IK48_GIRIS_KAYDET
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IK48_GIRIS_KAYDET)
	public SP girisKaydet(SP spIn) throws KSPException {

		Session session = null;
		try {

			session = HibernateUtil.getSession();

			String islem = spIn.getAsString("ISLEM");

			String mbrOid = "", accOid = "", subAccOid = "", isinMicOid = "", mbrUserOid = "";

			String odemeBilgileriRefNo = spIn.getAsString("OB_REF_NO");
			String msgOid = spIn.getAsString("MESSAGE_OID");
			String refNo = spIn.getAsString("REF_NO");
			BigDecimal iptalMiktari = spIn.get("IPTAL_MIKTARI").toBigDecimal();
			String islemTuru = islemTuruEncode(spIn.getAsString("ISLEM_TURU"));
			spIn.put("ISLEM_TURU", islemTuru);

			String opStat = _OnayIptali.equals(islem) ? "GR" : _IptalOnayIptali.equals(islem) ? "IG" : "";

			{// oidlere ve refNoya ulasiliyor
				spIn.put("DETAILED", "TRUE");
				SP spTmp = IK48.girisListele(spIn);
				int rcTmp = spTmp.get("ROW_COUNT").toInteger().intValue();
				if (rcTmp > 0) {
					mbrOid = spTmp.getAsString("TABLE", 0, "MBR_OID");
					accOid = spTmp.getAsString("TABLE", 0, "ACC_OID");
					subAccOid = spTmp.getAsString("TABLE", 0, "SA_OID");
					isinMicOid = spTmp.getAsString("TABLE", 0, "IM_OID");
					;
				}

				// mbruseroid'ye ulas
				spTmp = new SP();
				spTmp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				spTmp.put("USER_CODE", spIn.get("SENDER"));
				spTmp = ServiceExecuter.execute(spTmp);
				mbrUserOid = spTmp.getAsString("USER_OID");
			}

			// IK57 İptal edilecek bakiye sıfırdan büyük olmalıdır.
			if (!(iptalMiktari.compareTo(new BigDecimal(0)) > 0)) {
				throw new KSPException(ErrorConstants.IK57_errorCode, "");
			}

			// odemebilgisi refno ve kayit durumuna gore ob'yi al
			OdemeBilgileri ob = null;
			try {
				ob = RedemptionUtil.getOdemeBilgisi(_OnayIptali.equals(islem) ? "GR" : "OY", odemeBilgileriRefNo);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, e);
			}

			if (ob == null) {
				if (_OnayIptali.equals(islem)) // IK58 DIBS_ODEME_BILGILERI
												// tablosunda kaydın durumu GR
												// olmalıdır. (Ödeme İptali
												// işlemi için)
					throw new KSPException(ErrorConstants.IK58_errorCode, "");
				if (_IptalOnayIptali.equals(islem)) // IK59 DIBS_ODEME_BILGILERI
													// tablosunda kaydın durumu
													// OY olmalıdır. (İptal
													// Onayının İptali işlemi
													// için)
					throw new KSPException(ErrorConstants.IK59_errorCode, "");
			}

			if (ob != null && (ob.getNominal().compareTo(iptalMiktari) < 0)) {
				// IK60 İptal edilecek bakiye, bakiyeden büyük olmamalıdır.
				// (Ödeme İptal ve İptal Onayının İptali işlemlerinin her ikisi
				// için de)
				throw new KSPException(ErrorConstants.IK60_errorCode, "");
			}

			// IK55 Ödeme_yapılmayacaklar_listesi'nde aynı bilgileri taşıyan
			// giriş durumunda kayıt olmamalıdır.
			if (RedemptionUtil.getOdemeYapilmayacak(opStat, odemeBilgileriRefNo) != null) {
				throw new KSPException(ErrorConstants.IK55_errorCode, "");
			}

			OdemeYapilmayacaklar oy = new OdemeYapilmayacaklar();
			oy.setMbrIdOid(mbrOid);
			oy.setCsdAccIdOid(accOid);
			oy.setSubAccountOid(subAccOid);
			oy.setIsinMicOid(isinMicOid);
			oy.setRefNo(refNo);
			oy.setIslemTuru(islemTuru);
			oy.setMsgOid(msgOid);
			oy.setAmount(iptalMiktari);
			oy.setOdemeBilgileriRefNo(odemeBilgileriRefNo);
			oy.setOpStat(opStat);
			oy.setMbrUserOid(mbrUserOid);
			oy.setApFlag("A");
			oy.setSecAddDefCodeOid(ob.getSecAddDefCodeOid());

			session.save(oy);

			// hatasız kayıtlar için Bildirim yapılıyor.
			RedemptionUtil.call_NOTIFICATION(spIn, String.valueOf(1), ErrorConstants._0000_errorCode, "HATASIZ", true);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	/**
	 * IK48_ONAY_BEKLEYEN_LISTELE
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IK48_ONAY_BEKLEYEN_LISTELE)
	public SP onayBekleyenListele(SP spIn) throws KSPException {

		SP spout = new SP();
		Session session = null;
		int rowCount = 0;
		List rows = null;
		try {

			String islem = spIn.getAsString("ISLEM");
			String mbrId = spIn.getAsString("UYE");
			String accId = spIn.getAsString("HESAP");
			String subAcc = spIn.getAsString("ALT_HESAP");
			String refNo = spIn.getAsString("REF_NO");
			String obRefNo = spIn.existsKey("OB_REF_NO") ? spIn.getAsString("OB_REF_NO") : "";
			boolean detailed = spIn.existsKey("DETAILED") && "TRUE".equals(spIn.getAsString("DETAILED"));
			String opStat = _OnayIptali.equals(islem) ? "GR" : _IptalOnayIptali.equals(islem) ? "IG" : "";

			session = HibernateUtil.getSession();

			String queryStr = "select " +
					" oy.islemTuru, " +
					" aim.memberByMbrIdOid.mbrId, " +
					" aim.mbrAccNo, " +
					" sa.subAccCode, " +
					" im.isin.isin, " +
					" oy.amount, " +
					" oy.refNo, " +
					" oy.odemeBilgileriRefNo " +
					(detailed ? ", oy.objid " : "") +
					"from OdemeYapilmayacaklar oy, AccsInMbr aim, SubAccount sa, IsinsMic im " +
					"where 1=1 " +
					" and oy.mbrIdOid=aim.memberByMbrIdOid.objid " +
					" and oy.csdAccIdOid=aim.account.objid " +
					" and oy.subAccountOid=sa.objid " +
					" and oy.isinMicOid=im.objid" +
					" and oy.opStat=:opStat " +
					" and oy.apFlag='A' " +
					(!"".equals(mbrId) ? " and aim.memberByMbrIdOid.mbrId=:mbrId " : "") +
					(!"".equals(accId) ? " and aim.mbrAccNo=:accId " : "") +
					(!"".equals(subAcc) ? " and sa.subAccCode=:subAcc " : "") +
					(!"".equals(refNo) ? " and oy.refNo=:refNo " : "") +
					(!"".equals(obRefNo) ? " and oy.odemeBilgileriRefNo=:obRefNo " : "");

			Query q = session.createQuery(queryStr);
			q.setParameter("opStat", opStat);

			if (!"".equals(mbrId))
				q.setParameter("mbrId", mbrId);
			if (!"".equals(accId))
				q.setParameter("accId", accId);
			if (!"".equals(subAcc))
				q.setParameter("subAcc", subAcc);
			if (!"".equals(refNo))
				q.setParameter("refNo", refNo);
			if (!"".equals(obRefNo))
				q.setParameter("obRefNo", obRefNo);
			q.setMaxResults(Integer.parseInt(CacheUtil.getGeneralParamByKeyCode("IK48_ONAY_LISTELEME_SINIRI", "100").getKeyValue()));
			rows = q.list();
			for (rowCount = 0; rowCount < rows.size(); rowCount++) {

				Object[] cols = (Object[]) rows.get(rowCount);

				{
					SP spTmp = new SP();
					spTmp.setServiceName(MksServiceEnum.IK48_GIRIS_LISTELE);
					spTmp.put("ISLEM", islem);
					spTmp.put("ISLEM_TURU", cols[0].toString());
					spTmp.put("UYE", cols[1].toString());
					spTmp.put("HESAP", cols[2].toString());
					spTmp.put("ALT_HESAP", cols[3].toString());
					spTmp.put("REF_NO", cols[6].toString());
					spTmp.put("OB_REF_NO", cols[7].toString());
					spTmp = ServiceExecuter.execute(spTmp);
					spout.put("TABLE", rowCount, "BAKIYE", spTmp.existsKey("TABLE", 0, "BAKIYE") ? spTmp.getAsString("TABLE", 0, "BAKIYE") : "");
				}
				spout.put("TABLE", rowCount, "ISLEM_TURU", islemTuruDecode(cols[0].toString()));
				spout.put("TABLE", rowCount, "UYE", cols[1].toString());
				spout.put("TABLE", rowCount, "HESAP", cols[2].toString());
				spout.put("TABLE", rowCount, "ALT_HESAP", cols[3].toString());
				spout.put("TABLE", rowCount, "ISIN", cols[4].toString());
				spout.put("TABLE", rowCount, "BAKIYE_IPTAL", cols[5].toString());
				spout.put("TABLE", rowCount, "REF_NO", cols[6].toString());
				spout.put("TABLE", rowCount, "OB_REF_NO", cols[7].toString());
				if (detailed) {
					spout.put("TABLE", rowCount, "OBJID", cols[8].toString());
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		spout.put("ROW_COUNT", rowCount);
		return spout;
	}

	/**
	 * IK48_ONAYLA
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IK48_ONAYLA)
	public SP onayla(SP spIn) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String msgOid = spIn.getAsString("MESSAGE_OID");
			String mbrUserOid = IK48.getMbrUserOid(spIn.get("SENDER").toString());

			String islem = spIn.getAsString("ISLEM");
			BigDecimal bakiye = null;
			if (StringUtils.isNotBlank(spIn.getAsString("BAKIYE")))
				bakiye = spIn.get("BAKIYE").toBigDecimal();
			else
				throw new KSPException(ErrorConstants.B065_errorCode, "");

			BigDecimal bakiyeIptal = spIn.get("BAKIYE_IPTAL").toBigDecimal();
			int bakiyeIptalFarki = bakiye.compareTo(bakiyeIptal);

			// IK57 İptal edilecek bakiye sıfırdan büyük olmalıdır.
			if (!(bakiyeIptal.compareTo(new BigDecimal(0)) > 0)) {
				throw new KSPException(ErrorConstants.IK57_errorCode, "");
			}

			// Odeme_yapılmayacaklar tablosundaki ilgili kaydi getir
			OdemeYapilmayacaklar oyGiris = getOdemeYapilmayacakOnayBekleyen(spIn);

			if (oyGiris == null) {
				if (_OnayIptali.equals(islem)) {// IK61
												// Ödeme_yapılmayacaklar_listesi'nde
												// kaydın durumu GR olmalıdır. (
												// ödeme iptali seçeneği
												// seçildiğinde)
					throw new KSPException(ErrorConstants.IK61_errorCode, "");
				}
				if (_IptalOnayIptali.equals(islem)) {// IK62
														// Ödeme_yapılmayacaklar_listesi'nde
														// IG durumunda kayıt
														// olmalıdır. (İptal
														// onayının iptali
														// seçeneği
														// seçildiğinde)
					throw new KSPException(ErrorConstants.IK62_errorCode, "");
				}
			}

			if (bakiyeIptalFarki < 0) {
				// IK60 İptal edilecek bakiye, bakiyeden büyük olmamalıdır.
				// (Ödeme İptal ve İptal Onayının İptali işlemlerinin her ikisi
				// için de)
				throw new KSPException(ErrorConstants.IK60_errorCode, "");
			}

			// odemeBilgilerinden GR(obGR) ve OY(obOY) olanlari cek
			OdemeBilgileri obGR = RedemptionUtil.getOdemeBilgisi("GR", oyGiris.getOdemeBilgileriRefNo());
			OdemeBilgileri obOY = RedemptionUtil.getOdemeBilgisi("OY", oyGiris.getOdemeBilgileriRefNo());

			if (obGR == null && _OnayIptali.equals(islem)) {// IK58
															// DIBS_ODEME_BILGILERI
															// tablosunda kaydın
															// durumu GR
															// olmalıdır. (Ödeme
															// İptali işlemi
															// için)
				throw new KSPException(ErrorConstants.IK58_errorCode, "");
			}

			if (obOY == null && _IptalOnayIptali.equals(islem)) {// IK59
																	// DIBS_ODEME_BILGILERI
																	// tablosunda
																	// kaydın
																	// durumu OY
																	// olmalıdır.
																	// (record_status=A
																	// olmalı)
																	// (İptal
																	// Onayının
																	// İptali
																	// işlemi
																	// için)
				throw new KSPException(ErrorConstants.IK59_errorCode, "");
			}

			// tmpOYmiktar //tmpGRmiktar
			BigDecimal tmpGRmiktar = (obGR != null) ? (obGR.getNominal() != null ? obGR.getNominal() : new BigDecimal(0)) : new BigDecimal(0);
			BigDecimal tmpOYmiktar = (obOY != null) ? (obOY.getNominal() != null ? obOY.getNominal() : new BigDecimal(0)) : new BigDecimal(0);

			if (_OnayIptali.equals(islem)) {
				tmpOYmiktar = tmpOYmiktar.add(bakiyeIptal);
				tmpGRmiktar = tmpGRmiktar.subtract(bakiyeIptal);
			}
			else if (_IptalOnayIptali.equals(islem)) {
				tmpOYmiktar = tmpOYmiktar.subtract(bakiyeIptal);
				tmpGRmiktar = tmpGRmiktar.add(bakiyeIptal);
			}

			if (obGR != null && tmpGRmiktar.intValue() == 0) {// eger
																// tmpGRmiktar==0

				obGR.setOpStat("OY");
				obGR.setNominal(tmpOYmiktar);
				session.update(obGR);

				if (obOY != null) {
					obOY.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(obOY);
				}
			}
			else if (obOY != null && tmpOYmiktar.intValue() == 0) {// eger
																	// tmpOYmiktar==0

				obOY.setOpStat("GR");
				obOY.setNominal(tmpGRmiktar);
				session.update(obOY);

				if (obGR != null) {
					obGR.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(obGR);
				}
			}
			else {// obGR ve obOY yi guncelle
				if (obOY == null) {
					obOY = (OdemeBilgileri) obGR.clone();
					session.save(obOY);
				}
				else if (obGR == null) {
					obGR = (OdemeBilgileri) obOY.clone();
					session.save(obGR);
				}

				obOY.setNominal(tmpOYmiktar);
				obOY.setOpStat("OY");
				session.update(obOY);

				obGR.setNominal(tmpGRmiktar);
				obGR.setOpStat("GR");
				session.update(obGR);
			}

			// giris kaydini pasife cek
			oyGiris.setApFlag("P");
			session.update(oyGiris);

			// yeni odeme yapilmayacak kaydi at
			OdemeYapilmayacaklar oyOnay = (OdemeYapilmayacaklar) oyGiris.clone();
			oyOnay.setOpStat(_OnayIptali.equals(islem) ? "ON" : _IptalOnayIptali.equals(islem) ? "IO" : "");
			oyOnay.setMsgOid(msgOid);
			oyOnay.setMbrUserOid(mbrUserOid);
			oyOnay.setApFlag("A");
			session.save(oyOnay);

			SP notifSP = new SP();
			if (_OnayIptali.equals(islem))
				notifSP.put("PURPOSE", RedemptionConstants.PURPOSE_NOTIFY_CANCELLATION_OF_PAYMENT);
			else if (_IptalOnayIptali.equals(islem))
				notifSP.put("PURPOSE", RedemptionConstants.PURPOSE_NOTIFY_CANCEL_OF_APPROVED_PAYMENT_CANCELLATION);
			notifSP.put("TYPE", KSPConstants.ITFA);

			String issuerMbrIdOid = RedemptionUtil.call_GET_DEFINED_ISINMIC(new SP().put("ISIN_MIC_OID", oyOnay.getIsinMicOid()))
					.getAsString("ISSUER_MBR_OID");
			Member issuerMember = session.get(Member.class, issuerMbrIdOid);
			Member member = session.get(Member.class, oyOnay.getMbrIdOid());
			String isin = RedemptionUtil.getIsinByIsinMicOid(oyOnay.getIsinMicOid()).getIsin();
			SP accSp = RedemptionUtil.call_ACCOUNT_GET_ACCOUNT(oyOnay.getCsdAccIdOid());

			notifSP.put("IHRACCI_UYE_KODU", issuerMember.getMbrId());
			notifSP.put("IHRACCI_UYE_UNVANI", issuerMember.getTitle());
			notifSP.put("ISIN", isin);
			notifSP.put("AK_UYE_KODU", member.getMbrId());
			notifSP.put("AK_HESAP_NO", accSp.getAsString("ACC_NO"));
			RedemptionUtil.call_NOTIFICATION(notifSP, "1", ErrorConstants._0000_errorCode, "", true);

			// hatasız kayıtlar için Bildirim yapılıyor.
			RedemptionUtil.call_NOTIFICATION(spIn, String.valueOf(1), ErrorConstants._0000_errorCode, "HATASIZ", true);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	private static OdemeYapilmayacaklar getOdemeYapilmayacakOnayBekleyen(
			SP spIn) throws KSPException {
		OdemeYapilmayacaklar odemeYapilmayacaklar = null;
		try {
			Session session = HibernateUtil.getSession();
			SP tmpSP = new SP();
			tmpSP.setServiceName(MksServiceEnum.IK48_ONAY_BEKLEYEN_LISTELE);
			tmpSP.put("ISLEM", spIn.get("ISLEM"));
			tmpSP.put("UYE", spIn.get("UYE"));
			tmpSP.put("HESAP", spIn.get("HESAP"));
			tmpSP.put("ALT_HESAP", spIn.get("ALT_HESAP"));
			tmpSP.put("REF_NO", spIn.get("REF_NO"));
			tmpSP.put("OB_REF_NO", spIn.get("OB_REF_NO"));
			tmpSP.put("DETAILED", "TRUE");
			tmpSP = ServiceExecuter.execute(tmpSP);
			if (!tmpSP.existsKey("TABLE", 0, "OBJID"))
				return null;
			odemeYapilmayacaklar = session.get(OdemeYapilmayacaklar.class, tmpSP.getAsString("TABLE", 0, "OBJID"));
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return odemeYapilmayacaklar;

	}

	/**
	 * IK48_IPTAL_ET
	 * 
	 * @param spIn
	 * @return SP
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.IK48_IPTAL_ET)
	public SP iptalEt(SP spIn) throws KSPException {

		Session session = null;
		try {

			String msgOid = spIn.getAsString("MESSAGE_OID");
			String mbrUserOid = IK48.getMbrUserOid(spIn.get("SENDER").toString());
			String islem = spIn.getAsString("ISLEM");

			session = HibernateUtil.getSession();

			// Odeme_yapılmayacaklar tablosundaki ilgili kaydi getir
			OdemeYapilmayacaklar oyGiris = getOdemeYapilmayacakOnayBekleyen(spIn);

			if (oyGiris == null) {
				if (_OnayIptali.equals(islem)) {// IK61
												// Ödeme_yapılmayacaklar_listesi'nde
												// kaydın durumu GR olmalıdır. (
												// ödeme iptali seçeneği
												// seçildiğinde)
					throw new KSPException(ErrorConstants.IK61_errorCode, "");
				}
				if (_IptalOnayIptali.equals(islem)) {// IK62
														// Ödeme_yapılmayacaklar_listesi'nde
														// IG durumunda kayıt
														// olmalıdır. (İptal
														// onayının iptali
														// seçeneği
														// seçildiğinde)
					throw new KSPException(ErrorConstants.IK62_errorCode, "");
				}
				throw new KSPException(ErrorConstants.SYS0_errorCode, "Ödeme_yapılmayacaklar_listesi'nde kayıt bulunamadı");
			}

			// giris kaydini pasife cek
			oyGiris.setApFlag("P");
			session.update(oyGiris);

			// yeni odeme yapilmayacak kaydi at
			OdemeYapilmayacaklar oyOnay = (OdemeYapilmayacaklar) oyGiris.clone();
			oyOnay.setOpStat(_OnayIptali.equals(islem) ? "IP" : _IptalOnayIptali.equals(islem) ? "II" : "");
			oyOnay.setMsgOid(msgOid);
			oyOnay.setMbrUserOid(mbrUserOid);
			oyOnay.setApFlag("A");
			session.save(oyOnay);

			// hatasız kayıtlar için Bildirim yapılıyor.
			RedemptionUtil.call_NOTIFICATION(spIn, String.valueOf(1), ErrorConstants._0000_errorCode, "HATASIZ", true);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * sender'a ait mbrUserOid'yi getirir
	 */
	private static String getMbrUserOid(String sender) throws KSPException {
		SP tmpSP = new SP();
		tmpSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
		tmpSP.put("USER_CODE", sender);
		tmpSP = ServiceExecuter.execute(tmpSP);
		return tmpSP.getAsString("USER_OID");
	}

}