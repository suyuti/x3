/*
 * Created on Dec 30, 2003
 *
 */
package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;
import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DenominationEntries;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

/**
 * Kupur Giris ve Onay Ekranı
 * 
 * @author ergul
 */
@Component(name = MksComponent.Securities)
public class TM20 implements ErrorConstants {

	/**
	 * <b>Servis adi: </b> MKK_NEW_KUPUR <br>
	 * <b>Amac: </b> Menkul kıymete ait kupur bilgilerin ekleme isleminin gerceklestirildigi servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param inSP girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SECURITIES_NEW_KUPUR)
	public SP newKupur(SP spin) throws KSPException {

		Session session = null;
		Iterator it = null;
		BigDecimal denominationRefNo;
		SP spout = new SP();
		Query<?> query = null;

		String isin = spin.getAsString("ISIN");
		String ekTanim = spin.getAsString("EKTANIMKODU");
		BigDecimal temettukuponno = spin.get("TEMETTUKUPONNO").toBigDecimal();
		String ruchankuponno = spin.getAsString("RUCHANKUPONNO");
		String kaydilesmeDurumu = spin.getAsString("KAYDILESMEDURUMU");
		String paraBirimi = spin.getAsString("PARABIRIMI");
		String entryDate = spin.getAsString("RECEIVED_DATE");

		try {
			/**
			 * Ilgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında asagıdaki parametreler ile KULLANICI MESAJ YETKI listesinden kontrol edilir. Hata
			 * kodu = "MY04" Mesaj Kodu : Menkul Kıymet Kupur Kodu, Uye Kodu : MKK, Islev:Giriş
			 **/

			String user_code = spin.getAsString("SENDER");
			String msgFunction = spin.getAsString("PURPOSE");
			String msgType = spin.getAsString("TYPE");
			String senderMember = spin.getAsString("SENDER_MEMBER");
			String userType = spin.getAsString("SENDER_TYPE");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgFunction);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!senderMember.equals(KSPConstants.MKK_CODE))
				throw new KSPException(ErrorConstants.M048_errorCode, "Gonderen kullanıcı MKK olmalıdır. Hata kodu = 'M048'");

			if (SecuritiesUtil._getIsin(isin, "") == null)
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN tanımlı degil");

			// EK TANIM KONTROLU YAPILIR..
			// OR42 Ek Tanım Geçerlilik Kontrolu
			// #input:ADD_DEF_CODE,USER_TYPE,MSG_TYPE,MSG_FUNCTION
			// output:IS_OPEN,BAN_STAT,BAGLAM,PAYMENT_BAN_STAT,TESCIL,BAN_REF_NO,ACIKLAMA
			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			secAddDef.put("ADD_DEF_CODE", ekTanim);
			secAddDef.put("USER_TYPE", userType);
			secAddDef.put("MSG_TYPE", msgType);
			secAddDef.put("MSG_FUNCTION", msgFunction);
			secAddDef.put("SENDER_RECEIVER", KSPConstants.SENDER);
			secAddDef.put("MBR_ID", senderMember);
			ServiceExecuter.execute(secAddDef);

			SecAdditionalDef SecAddDef = SecuritiesUtil.getDefinedAddDef("", ekTanim);

			Currency curr = null;

			curr = new CurrencyModel().findByCurrencyCode(paraBirimi);

			if (curr == null) {
				throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı degil", new String[] { paraBirimi });
			}
			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP.put("USER_CODE", user_code);
			userSP = ServiceExecuter.execute(userSP);

			BigDecimal startSerialNo = spin.get("ILKSERINO").toBigDecimal();
			BigDecimal endSerialNo = spin.get("SONSERINO").toBigDecimal();
			BigDecimal adet = spin.get("ADET").toBigDecimal();

			// Baslangıc Bitis Seri Numarası sıfır ise kaydilesme durumu evet
			// olmalıdır. Hata Kodu = "TM508"
			if ((startSerialNo.toString().equals("0")) && (endSerialNo.toString().equals("0")) && (kaydilesmeDurumu.equals("N"))) {
				throw new KSPException(ErrorConstants.TM508_errorCode, "Baslangıc Bitis Seri Numarası sıfır ise kaydilesme durumu evet olmalıdır.");
			}

			if ((startSerialNo.toString().equals("0")) && (endSerialNo.toString().equals("0")) && (kaydilesmeDurumu.equals(""))) {
				throw new KSPException(ErrorConstants.TM508_errorCode, "Baslangıc Bitis Seri Numarası sıfır ise kaydilesme durumu evet olmalıdır.");
			}

			if ((startSerialNo.toString().equals("0")) && (endSerialNo.toString().equals("0")) && (kaydilesmeDurumu.equals("U"))) {
				throw new KSPException(ErrorConstants.TM508_errorCode, "Baslangıc Bitis Seri Numarası sıfır ise kaydilesme durumu evet olmalıdır.");
			}

			DenominationEntries newDenominationEntries = new DenominationEntries();
			session = HibernateUtil.getSession();

			// ilk seri numarası son seri numarasından buyuk olamaz
			// adet bilgisi son seri no ile ilk seri no arasındaki fark + 1
			// kadar olmalıdır

			if (startSerialNo.compareTo(endSerialNo) > 0) {
				throw new KSPException(ErrorConstants.F062_errorCode, "ilk seri numarası son seri numarasından buyuk olamaz");
			}
			else if (adet.compareTo((endSerialNo.add(new BigDecimal(1))).subtract(startSerialNo)) != 0) {
				throw new KSPException(ErrorConstants.F063_errorCode,
						"adet bilgisi son seri no ile ilk seri no arasındaki fark + 1 kadar olmalıdır.");
			}

			// Kupur Doviz Kodu + ISIN kodu + Tertibi + Tertib Grubu + Kupur +
			// (Bas Seri Numarası ile Bitis Seri No arası) + Kıymet Nevi bazında
			// KUPUR KAYIT GIRIS listesinde kayıt olmamalıdır.
			// Hata kodu = "H095"
			String sqlStr1 = "select denEntries " +
					"from DenominationEntries denEntries, Currency as curr, Isin as isin " +
					"where denEntries.currCodeOid=curr.objid " +
					"and curr.currencyCode=:paraBirimi " +
					"and denEntries.statusCode = 'GR' " +
					"and denEntries.isinOid=isin.objid " +
					"and isin.isin=:isin " +
					"and denEntries.series=:tertibi ";
			if (spin.existsAndNotBlank("TERTIPGRUBU"))
				sqlStr1 += "and denEntries.seriesGroup = :tertipGrubu ";
			sqlStr1 += "and denEntries.kupur=:kupur ";
			sqlStr1 += "and ((denEntries.startSerialno <=:startSerialno  and denEntries.endSerialno >=:startSerialno) " +
					"or (denEntries.startSerialno <=:endSerialno    and denEntries.endSerialno >=:endSerialno) " +
					"or (denEntries.startSerialno >=:startSerialno  and denEntries.endSerialno <=:endSerialno) " +
					"or (denEntries.startSerialno <=:startSerialno  and denEntries.endSerialno >=:endSerialno))";
			sqlStr1 += "and denEntries.nomineeBearer=:nomineeBearer ";
			query = session.createQuery(sqlStr1);

			query.setParameter("paraBirimi", spin.getAsString("PARABIRIMI"));
			query.setParameter("isin", spin.getAsString("ISIN"));
			query.setParameter("tertibi", spin.getAsString("TERTIBI"));
			if (spin.existsAndNotBlank("TERTIPGRUBU"))
				query.setParameter("tertipGrubu", spin.getAsString("TERTIPGRUBU"));
			query.setParameter("kupur", spin.get("KUPUR").toBigDecimal());
			query.setParameter("startSerialno", spin.get("ILKSERINO").toBigDecimal());
			query.setParameter("endSerialno", spin.get("SONSERINO").toBigDecimal());
			query.setParameter("nomineeBearer", spin.getAsString("HAMILMINAMILMI"));

			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.H095_errorCode, "KUPUR KAYIT GIRIS  listesinde kayıt olmamalıdır");

			// isin rüçhan olamaz
			SP secClass = SecuritiesUtil.getSecClass(new SP().put("ISIN", isin));
			if (secClass.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_HAKLAR))
				throw new KSPException(ErrorConstants.TM512_errorCode, "Isin rüçhan olamaz. ");

			if (spin.existsKey("OPPOSE_ID_OID")) {
				newDenominationEntries.setOpposeIdOid(spin.getAsString("OPPOSE_ID_OID"));
			}

			// temettü kuponno bilgisi tanimli olmalidir
			if (!secClass.getAsString("SEC_CLASS_CODE").equals(KSPConstants.SECURITY_CLASS_CODE_FON)) {
				query = session.createQuery("select den " +
						"from Denomination den,Isin isin " +
						"where den.dividentCouponno=:temettukuponno " +
						" and isin.isin=:isin " +
						" and isin.objid=den.isin " +
						" and den.recordStatus='A' ");

				query.setParameter("temettukuponno", temettukuponno);
				query.setParameter("isin", isin);

				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.TM513_errorCode, "Temettü kuponno bilgisi tanımlı olmalıdır. ");
				}

				// "rüçhan kuponno bilgisi tanimli olmalidir" yeni pay alma
				query = session.createQuery("select den " +
						"from Denomination den,Isin isin " +
						"where den.preemptiveCouponno=:ruchankuponno " +
						" and isin.isin=:isin " +
						" and isin.objid=den.isin " +
						" and den.recordStatus='A' ");

				query.setParameter("ruchankuponno", new BigDecimal(ruchankuponno));
				query.setParameter("isin", isin);

				it = query.iterate();
				if (!it.hasNext()) {
					throw new KSPException(ErrorConstants.TM518_errorCode, "Rüçhan kuponno bilgisi tanımlı olmalıdır. ");
				}
			}

			denominationRefNo = SecuritiesUtil.getNewID(SecuritiesConstants.VAL_SEQ_DENOMENTRY_REF_NO);
			newDenominationEntries.setRefNo(denominationRefNo.toString());
			spout.put("REF_NO", denominationRefNo.toString());
			newDenominationEntries.setIsinOid(SecuritiesUtil._getIsin(isin, "").getObjid());
			newDenominationEntries.setAddDefCodeOid(SecAddDef.getObjid());
			newDenominationEntries.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
			newDenominationEntries.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
			newDenominationEntries.setSeries(spin.getAsString("TERTIBI"));
			newDenominationEntries.setSeriesGroup(spin.getAsString("TERTIPGRUBU"));
			newDenominationEntries.setKupur(spin.get("KUPUR").toBigDecimal());
			newDenominationEntries.setAmount(spin.get("ADET").toBigDecimal());
			newDenominationEntries.setNomineeBearer(spin.getAsString("HAMILMINAMILMI"));
			newDenominationEntries.setDividentCouponno(new BigDecimal(spin.getAsString("TEMETTUKUPONNO")));
			newDenominationEntries.setPreemptiveCouponno(new BigDecimal(spin.getAsString("RUCHANKUPONNO")));
			newDenominationEntries.setCancelStat(spin.getAsString("IPTALDURUMU"));
			newDenominationEntries.setDestructionStat(spin.getAsString("IMHADURUMU"));
			newDenominationEntries.setDematerializationStat(spin.getAsString("KAYDILESMEDURUMU"));
			newDenominationEntries.setCmbRecStat(spin.getAsString("SPKKAYITDURUMU"));
			newDenominationEntries.setPaymentBanStat(spin.getAsString("OPPOSEDURUMU"));
			newDenominationEntries.setNominal(spin.get("NOMINAL").toBigDecimal());
			newDenominationEntries.setCurrCodeOid(curr.getObjid());
			newDenominationEntries.setStatusCode("GR");
			newDenominationEntries.setEntryDate(entryDate);
			newDenominationEntries.setEntryMbrUserCodeOid(userSP.getAsString("USER_OID"));
			newDenominationEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(newDenominationEntries);
			session.flush();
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