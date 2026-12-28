/*
 * Created on Dec 30, 2003
 *
 */
package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.DenominationEntries;
import tr.com.mkk.ksp.securities.orm.DenominationLogs;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

/**
 * Kupur Giriş ve Onay Ekranı
 * 
 * @author ergul
 */
@Component(name = MksComponent.Securities)
public class TM22 implements ErrorConstants {

	/**
	 * <b>Servis adi: </b> SECURITIES_APPROVE_KUPUR <br>
	 * <b>Amac: </b> Menkul kıymete ait kupur bilgilerin onay işleminin gerçekleştirildiği servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param inSP girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SECURITIES_APPROVE_KUPUR)
	public SP approveKupur(SP spin) throws KSPException {
		Session session = null;
		Iterator it = null;
		List list = null;
		SP spout = new SP();

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKI listesinden kontrol edilir. Hata
			 * kodu = "MY04" Mesaj Kodu : Menkul Kıymet Kupur Kodu, Uye Kodu : MKK, İşlev:Onay
			 **/

			String user_code = spin.getAsString("SENDER");
			String msgFunction = spin.getAsString("PURPOSE");
			String msgType = spin.getAsString("TYPE");
			String senderMember = spin.getAsString("SENDER_MEMBER");
			String sender = spin.getAsString("SENDER");
			String userType = spin.getAsString("SENDER_TYPE");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgFunction);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!senderMember.equals(KSPConstants.MKK_CODE))
				throw new KSPException(ErrorConstants.M048_errorCode, "Gonderen kullanıcı MKK olmalıdır. Hata kodu = 'M048'");

			// Küpür referans numarası tanımlı olmalıdır. Hata Kodu: TM506

			Denomination den = new Denomination();
			DenominationLogs denLogs = new DenominationLogs();
			DenominationEntries denEntries = new DenominationEntries();
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select denEntries " +
					"from DenominationEntries as denEntries " +
					"where denEntries.refNo=:refNo");

			query.setParameter("refNo", spin.getAsString("REF_NO"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM506_errorCode, "Küpür referans numarası tanımlı olmalıdır.");
			}

			String STATUS_CODE = null;
			query = session.createQuery("select denEntries from DenominationEntries as denEntries where denEntries.refNo=:refNo");
			query.setParameter("refNo", spin.getAsString("REF_NO"));
			list = query.list();
			if (list.size() == 1) {

				denEntries = (DenominationEntries) list.get(0);
				STATUS_CODE = denEntries.getStatusCode();
			}

			if (!StringUtils.equals(STATUS_CODE, SecuritiesConstants.KUPUR_GIRIS)) {
				throw new KSPException(ErrorConstants.TM507_errorCode, "Küpür referans numarasına ait kaydın durum kodu GR-Giriş olmalıdır.");
			}

			if (SecuritiesUtil._getIsin(spin.get("ISIN").toString(), "") == null)
				throw new KSPException(ErrorConstants.H049_errorCode, "ISIN tanımlı değil");

			// EK TANIM KONTROLU YAPILIR..
			// OR42 Ek Tanım Geçerlilik Kontrolu
			// #input:ADD_DEF_CODE,USER_TYPE,MSG_TYPE,MSG_FUNCTION
			// output:IS_OPEN,BAN_STAT,BAGLAM,PAYMENT_BAN_STAT,TESCIL,BAN_REF_NO,ACIKLAMA
			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			secAddDef.put("ADD_DEF_CODE", (spin.getAsString("EKTANIM")));
			secAddDef.put("USER_TYPE", userType);
			secAddDef.put("MSG_TYPE", msgType);
			secAddDef.put("MSG_FUNCTION", msgFunction);
			secAddDef.put("SENDER_RECEIVER", KSPConstants.SENDER);
			secAddDef.put("MBR_ID", senderMember);
			ServiceExecuter.execute(secAddDef);

			SecAdditionalDef SecAddDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIM"));
			Currency curr = null;

			curr = new CurrencyModel().findByCurrencyCode(spin.getAsString("CURR_CODE"));

			if (curr == null) {
				throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı değil", new String[] { spin.getAsString("CURR_CODE") });
			}
			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP.put("USER_CODE", user_code);
			ServiceExecuter.execute(userSP);

			BigDecimal startSerialNo = spin.get("ILKSERINO").toBigDecimal();
			BigDecimal endSerialNo = spin.get("SONSERINO").toBigDecimal();
			BigDecimal adet = spin.get("ADET").toBigDecimal();

			// Başlangıç Bitiş Seri Numarası sıfır ise kaydileşme durumu evet
			// olmalıdır. Hata Kodu = "TM508"
			if ((startSerialNo.toString().equals("0")) && (endSerialNo.toString().equals("0"))
					&& ((spin.getAsString("KAYDILESMEDURUMU")).equals("N"))) {
				throw new KSPException(ErrorConstants.TM508_errorCode, "Baslangıc Bitis Seri Numarası sıfır ise kaydilesme durumu evet olmalıdır.");
			}

			if ((startSerialNo.toString().equals("0")) && (endSerialNo.toString().equals("0"))
					&& ((spin.getAsString("KAYDILESMEDURUMU")).equals(""))) {
				throw new KSPException(ErrorConstants.TM508_errorCode, "Baslangıc Bitis Seri Numarası sıfır ise kaydilesme durumu evet olmalıdır.");
			}

			if ((startSerialNo.toString().equals("0")) && (endSerialNo.toString().equals("0"))
					&& ((spin.getAsString("KAYDILESMEDURUMU")).equals("U"))) {
				throw new KSPException(ErrorConstants.TM508_errorCode, "Baslangıc Bitis Seri Numarası sıfır ise kaydilesme durumu evet olmalıdır.");
			}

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
			// (Bas Seri Numarası ile Bitis Seri No arası) bazında Menkul Kıymet
			// listesinde kayıt olmamalıdır.
			// Hata kodu = "TM484"
			String sqlStr = "select den " +
					"from Denomination den, Currency as curr, Isin as isin " +
					"where den.currCode=curr.objid " +
					"and curr.currencyCode=:paraBirimi " +
					"and den.isin=isin.objid " +
					"and isin.isin=:isin " +
					"and den.series=:tertibi ";
			if (spin.existsAndNotBlank("TERTIPGRUBU"))
				sqlStr += "and den.seriesGroup = :tertipGrubu ";
			sqlStr += "and den.kupur=:kupur ";
			sqlStr += "and ((den.startSerialno <=:ilkSeriNo  and den.endSerialno >=:ilkSeriNo) " +
					"or (den.startSerialno <=:sonSeriNo    and den.endSerialno >=:sonSeriNo) " +
					"or (den.startSerialno >=:ilkSeriNo  and den.endSerialno <=:sonSeriNo) " +
					"or (den.startSerialno <=:ilkSeriNo  and den.endSerialno >=:sonSeriNo)) ";
			sqlStr += "and den.nomineeBearer=:nomineeBearer ";
			query = session.createQuery(sqlStr);

			query.setParameter("paraBirimi", spin.getAsString("CURR_CODE"));
			query.setParameter("isin", spin.getAsString("ISIN"));
			query.setParameter("tertibi", spin.getAsString("TERTIBI"));
			if (spin.existsAndNotBlank("TERTIPGRUBU"))
				query.setParameter("tertipGrubu", spin.getAsString("TERTIPGRUBU"));
			query.setParameter("kupur", spin.get("KUPUR").toBigDecimal());
			query.setParameter("ilkSeriNo", spin.get("ILKSERINO").toBigDecimal());
			query.setParameter("sonSeriNo", spin.get("SONSERINO").toBigDecimal());
			query.setParameter("nomineeBearer", spin.getAsString("NAMAHAMILINE"));

			it = query.iterate();
			if (it.hasNext())
				throw new KSPException(ErrorConstants.TM484_errorCode, "Menkul Kıymet listesinde (Denominations tablosu) kayıt olmamalıdır");

			// Kupur Doviz Kodu + ISIN kodu + Tertibi + Tertib Grubu + Kupur +
			// (Bas Seri Numarası ile Bitis Seri No arası) bazında KUPUR KAYIT
			// GIRIS listesinde kayıt olmalıdır.
			// Hata kodu = "H096"
			String sqlStr1 = "select denEntries " +
					"from DenominationEntries denEntries, Currency as curr, Isin as isin " +
					"where denEntries.currCodeOid=curr.objid " +
					"and curr.currencyCode=:paraBirimi " +
					"and denEntries.isinOid=isin.objid " +
					"and denEntries.statusCode = 'GR' " +
					"and isin.isin=:isin " +
					"and denEntries.series=:tertibi ";
			if (spin.existsAndNotBlank("TERTIPGRUBU"))
				sqlStr1 += "and denEntries.seriesGroup = :tertipGrubu ";
			sqlStr1 += "and denEntries.kupur=:kupur " +
					"and denEntries.startSerialno=:ilkSeriNo " +
					"and denEntries.endSerialno=:sonSeriNo ";
			sqlStr1 += "and denEntries.nomineeBearer=:nomineeBearer ";
			query = session.createQuery(sqlStr1);

			query.setParameter("paraBirimi", spin.getAsString("CURR_CODE"));
			query.setParameter("isin", spin.getAsString("ISIN"));
			query.setParameter("tertibi", spin.getAsString("TERTIBI"));
			if (spin.existsAndNotBlank("TERTIPGRUBU"))
				query.setParameter("tertipGrubu", spin.getAsString("TERTIPGRUBU"));
			query.setParameter("kupur", spin.get("KUPUR").toBigDecimal());
			query.setParameter("ilkSeriNo", spin.get("ILKSERINO").toBigDecimal());
			query.setParameter("sonSeriNo", spin.get("SONSERINO").toBigDecimal());
			query.setParameter("nomineeBearer", spin.getAsString("NAMAHAMILINE"));

			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.H096_errorCode, "Küpür Kayıt Giriş listesinde (Denomination_Entries tablosu) kayıt olmalıdır");

			if (spin.existsKey("OPPOSE_ID_OID")) {
				den.setOpposeIdOid(spin.getAsString("OPPOSE_ID_OID"));
				denLogs.setOpposeIdOid(spin.getAsString("OPPOSE_ID_OID"));
			}

			// denominationRefNo = new
			// BigDecimal(SecuritiesUtil.getDenominationRefNum());
			// spout.put("REF_NO",denominationRefNo.toString());
			den.setIsin(SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "").getObjid());
			if (spin.existsAndNotBlank("EKTANIM")) // kontrol et
				den.setSecAdditionalDef(SecAddDef.getObjid());
			den.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
			den.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
			if (spin.existsAndNotBlank("TERTIBI"))
				den.setSeries(spin.getAsString("TERTIBI"));
			if (spin.existsAndNotBlank("TERTIPGRUBU"))
				den.setSeriesGroup(spin.getAsString("TERTIPGRUBU"));
			den.setKupur(spin.get("KUPUR").toBigDecimal());
			if (spin.existsAndNotBlank("ADET"))
				den.setAmount(spin.get("ADET").toBigDecimal());
			if (spin.existsAndNotBlank("NAMAHAMILINE"))
				den.setNomineeBearer(spin.getAsString("NAMAHAMILINE"));
			if (spin.existsAndNotBlank("TEMETTUKUPONNO"))
				den.setDividentCouponno(new BigDecimal(spin.getAsString("TEMETTUKUPONNO")));
			if (spin.existsAndNotBlank("RUCHANKUPONNO"))
				den.setPreemptiveCouponno(new BigDecimal(spin.getAsString("RUCHANKUPONNO")));
			if (spin.existsAndNotBlank("IPTALDURUMU"))
				den.setCancelStat(spin.getAsString("IPTALDURUMU"));
			if (spin.existsAndNotBlank("IMHADURUMU"))
				den.setDestructionStat(spin.getAsString("IMHADURUMU"));
			if (spin.existsAndNotBlank("KAYDILESMEDURUMU"))
				den.setDematerializationStat(spin.getAsString("KAYDILESMEDURUMU"));
			if (spin.existsAndNotBlank("SPKKAYITDURUMU"))
				den.setCmbRecStat(spin.getAsString("SPKKAYITDURUMU"));
			if (spin.existsAndNotBlank("KIYMET_DURUMU"))
				den.setPaymentBanStat(spin.getAsString("KIYMET_DURUMU"));
			if (spin.existsAndNotBlank("CURR_CODE"))
				den.setCurrCode(curr.getObjid());
			den.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(den);
			session.flush();

			denLogs.setIsinOid(SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "").getObjid());
			if (spin.existsAndNotBlank("EKTANIM")) // kontrol et
				denLogs.setAddDefCodeOid(SecAddDef.getObjid());
			denLogs.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
			denLogs.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
			if (spin.existsAndNotBlank("TERTIBI"))
				denLogs.setSeries(spin.getAsString("TERTIBI"));
			if (spin.existsAndNotBlank("TERTIPGRUBU"))
				denLogs.setSeriesGroup(spin.getAsString("TERTIPGRUBU"));
			denLogs.setKupur(spin.get("KUPUR").toBigDecimal());
			if (spin.existsAndNotBlank("ADET"))
				denLogs.setAmount(spin.get("ADET").toBigDecimal());
			if (spin.existsAndNotBlank("NAMAHAMILINE"))
				denLogs.setNomineeBearer(spin.getAsString("NAMAHAMILINE"));
			if (spin.existsAndNotBlank("TEMETTUKUPONNO"))
				denLogs.setDividentCouponno(new BigDecimal(spin.getAsString("TEMETTUKUPONNO")));
			if (spin.existsAndNotBlank("RUCHANKUPONNO"))
				denLogs.setPreemptiveCouponno(new BigDecimal(spin.getAsString("RUCHANKUPONNO")));
			if (spin.existsAndNotBlank("IPTALDURUMU"))
				denLogs.setCancelStat(spin.getAsString("IPTALDURUMU"));
			if (spin.existsAndNotBlank("IMHADURUMU"))
				denLogs.setDestructionStat(spin.getAsString("IMHADURUMU"));
			if (spin.existsAndNotBlank("KAYDILESMEDURUMU"))
				denLogs.setDematerializationStat(spin.getAsString("KAYDILESMEDURUMU"));
			if (spin.existsAndNotBlank("SPKKAYITDURUMU"))
				denLogs.setCmbRecStat(spin.getAsString("SPKKAYITDURUMU"));
			if (spin.existsAndNotBlank("KIYMET_DURUMU"))
				denLogs.setPaymentBanStat(spin.getAsString("KIYMET_DURUMU"));
			if (spin.existsAndNotBlank("CURR_CODE"))
				denLogs.setCurrCodeOid(curr.getObjid());

			denLogs.setLogDate(new MKKDateTime().getDateTime());
			denLogs.setMbrUserCode(sender);
			denLogs.setMsgFunctionOid(spin.getAsString("MSG_FUNCTION_OID"));
			denLogs.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			denLogs.setMsgPurpose("ON");
			denLogs.setOpStat("ON");
			denLogs.setStatusCode("A");
			denLogs.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(denLogs);
			session.flush();

			denEntries.setStatusCode("ON");
			denEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.update(denEntries);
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

	/**
	 * <b>Servis adi: </b> SECURITIES_CANCEL_KUPUR <br>
	 * <b>Amac: </b> Menkul kıymete ait kupur bilgilerin iptal işleminin gerçekleştirildiği servistir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param inSP girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.SECURITIES_CANCEL_KUPUR)
	public SP cancelKupur(SP spin) throws KSPException {

		Session session = null;
		Iterator it = null;
		List list = null;
		SP spout = new SP();

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKI listesinden kontrol edilir. Hata
			 * kodu = "MY04" Mesaj Kodu : Menkul Kıymet Kupur Kodu, Uye Kodu : MKK, İşlev:İptal
			 **/

			String user_code = spin.getAsString("SENDER");
			String msgFunction = spin.getAsString("PURPOSE");
			String msgType = spin.getAsString("TYPE");
			String senderMember = spin.getAsString("SENDER_MEMBER");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", msgType);
			privilage.put("MSG_PURPOSE", msgFunction);
			privilage.put("MBR_ID", senderMember);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			if (!senderMember.equals(KSPConstants.MKK_CODE))
				throw new KSPException(ErrorConstants.M048_errorCode, "Gonderen kullanıcı MKK olmalıdır. Hata kodu = 'M048'");

			// Küpür referans numarası tanımlı olmalıdır. Hata Kodu: TM506
			DenominationEntries denEntries = new DenominationEntries();
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select denEntries " +
					"from DenominationEntries as denEntries " +
					"where denEntries.refNo=:refNo");

			query.setParameter("refNo", spin.getAsString("REF_NO"));
			it = query.iterate();
			if (!it.hasNext()) {
				throw new KSPException(ErrorConstants.TM506_errorCode, "Küpür referans numarası tanımlı olmalıdır.");
			}

			String STATUS_CODE = null;
			// Küpür referans numarasına ait kaydın durum kodu "GR-Giriş"
			// olmalıdır.
			query = session.createQuery("select denEntries from DenominationEntries as denEntries where denEntries.refNo=:refNo");
			query.setParameter("refNo", spin.getAsString("REF_NO"));
			list = query.list();
			if (list.size() == 1) {
				denEntries = (DenominationEntries) list.get(0);
				STATUS_CODE = denEntries.getStatusCode();
			}

			if (!StringUtils.equals(STATUS_CODE, SecuritiesConstants.KUPUR_GIRIS)) {
				throw new KSPException(ErrorConstants.TM507_errorCode, "Küpür referans numarasına ait kaydın durum kodu GR-Giriş olmalıdır.");
			}

			if (new CurrencyModel().findByCurrencyCode(spin.getAsString("CURR_CODE")) == null) {
				throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));
			}

			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP.put("USER_CODE", user_code);
			ServiceExecuter.execute(userSP);

			denEntries.setStatusCode("IP");
			denEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.update(denEntries);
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