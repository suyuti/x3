/*
 * Created on 06.May.2004
 *
 */
package tr.com.mkk.ksp.securities.internal;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.Oppose;
import tr.com.mkk.ksp.securities.orm.OpposeEntry;
import tr.com.mkk.ksp.securities.orm.OpposesLog;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;

/**
 * Oppose modülü ile ilgili dışardan diğer modüllerin kullanabileceği servislerin tanımlandığı sınıf
 * 
 * @author toner
 * @author Özlem Ataş
 *
 */
@Component(name = MksComponent.Securities)
public class OpposeUtil {

	@MksService(serviceName = MksServiceEnum.SECURITIES_OPPOSE_UPDATE_DENOMINATION)
	public SP updateDenomination(SP spin) throws KSPException {
		Session session = null;

		try {
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Güncelleme
			 **/
			String user_code = spin.getAsString("SENDER");
			String mbr_id = spin.getAsString("SENDER_MEMBER");
			String msg_type = spin.getAsString("TYPE");
			String msg_purpose = spin.getAsString("PURPOSE");

			SP privilage = new SP();
			privilage.put("USER_CODE", user_code);
			privilage.put("MSG_TYPE", msg_type);
			privilage.put("MSG_PURPOSE", msg_purpose);
			privilage.put("MBR_ID", mbr_id);
			SecuritiesUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(privilage);

			session = HibernateUtil.getSession();
			// Girisse ayni id'li uye olup olmadigini kontrol et

			spin.put("NAMA_HAMILINE", spin.getAsString("HAMILMINAMILMI"));
			Denomination old = SecuritiesUtil._getDenominationInfo(spin);
			if (old == null) {
				throw new KSPException(ErrorConstants.H008_errorCode,
						"ISIN kodu,tertibi,tertib grubu ,kupur ,bas seri no ve bitis seri no arasında sistemde kayıt olmalıdır.");
			}

			// Update edilecek kayıt, birbirini ezme durumunu engellemek icin
			// kilitlenir.
			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(old);
				session.refresh(old);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanıcı tarafından degistirildi.");
			}

			BigDecimal givenfirstSNo = spin.get("ILKSERINO").toBigDecimal();
			BigDecimal givenlastSNo = spin.get("SONSERINO").toBigDecimal();
			BigDecimal adet = spin.get("ADET").toBigDecimal();

			if (givenfirstSNo.compareTo(givenlastSNo) > 0) {
				throw new KSPException(ErrorConstants.F062_errorCode, "ilk seri numarası son seri numarasından buyuk olamaz");
			}
			else if (adet.compareTo((givenlastSNo.add(new BigDecimal(1))).subtract(givenfirstSNo)) != 0) {
				throw new KSPException(ErrorConstants.F063_errorCode,
						"adet bilgisi son seri no ile ilk seri no arassndaki fark + 1 kadar olmalıdır.");
			}

			// Currency curr =
			// CurrencyUtil.getCurrencyFromCode(spin.getAsString("PARABIRIMI"));

			Currency curr = null;
			if (spin.getAsString("PARABIRIMI").trim().length() > 0) {
				curr = new CurrencyModel().findByCurrencyCode(spin.getAsString("PARABIRIMI"));
			}
			if (curr == null) {
				throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı degil", new String[] { spin.getAsString("PARABIRIMI") });
			}

			BigDecimal oldFSNo = old.getStartSerialno();
			BigDecimal oldLSNo = old.getEndSerialno();

			curr = new CurrencyModel().findByCurrencyCode(spin.getAsString("PARABIRIMI"));

			if (curr == null) {
				throw new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil");
			}

			String senderMember = spin.getAsString("SENDER");
			String messageOid = spin.getAsString("MESSAGE_OID");
			String msgFuncOid = spin.getAsString("MSG_FUNCTION_OID");

			// her ikisi DE eşitse
			if ((givenfirstSNo.compareTo(oldFSNo) == 0) && (givenlastSNo.compareTo(oldLSNo) == 0)) { // 3-9
				if (!spin.existsKey("DENO_DESTRUCT_INFO"))
					SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
							messageOid, SecuritiesConstants.LOG_PURPOSE_GUNCELLEME);
				else
					SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
							messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
				old.setCancelStat(spin.getAsString("IPTALDURUMU"));
				if (spin.existsAndNotBlank("TEMETTUKUPONNO"))
					old.setDividentCouponno(new BigDecimal(spin.getAsString("TEMETTUKUPONNO")));
				old.setDestructionStat(spin.getAsString("IMHADURUMU"));
				old.setNomineeBearer(spin.getAsString("HAMILMINAMILMI"));
				old.setCmbRecStat(spin.getAsString("SPKKAYITDURUMU"));
				old.setAmount(spin.get("ADET").toBigDecimal());
				if (spin.existsAndNotBlank("RUCHANKUPONNO"))
					old.setPreemptiveCouponno(new BigDecimal(spin.getAsString("RUCHANKUPONNO")));
				old.setDematerializationStat(spin.getAsString("KAYDILESMEDURUMU"));
				old.setPaymentBanStat(spin.getAsString("OPPOSEDURUMU"));
				old.setCurrCode(curr.getObjid());
				old.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));

				SecAdditionalDef addDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU"));

				if (addDef == null) {
					throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { spin.getAsString("EKTANIMKODU") });
				}
				if (spin.existsKey("OPPOSE_ID_OID")) {
					old.setOpposeIdOid(spin.getAsString("OPPOSE_ID_OID"));
				}

				old.setSecAdditionalDef(addDef.getObjid());
				session.update(old);
				session.flush();

				SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_GUNCELLEME);

			}
			else if ((givenfirstSNo.compareTo(oldFSNo) == 1) && (givenlastSNo.compareTo(oldLSNo) == -1)) { // 5-7

				SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

				old.setEndSerialno(givenfirstSNo.subtract(new BigDecimal(1)));
				old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
				old.setPaymentBanStatDesc("Bölme");
				session.update(old);

				Denomination tmp1 = new Denomination();
				tmp1.setIsin(old.getIsin());
				tmp1.setSeries(old.getSeries());
				tmp1.setSeriesGroup(old.getSeriesGroup());
				tmp1.setKupur(old.getKupur());
				tmp1.setCancelStat(old.getCancelStat());
				tmp1.setDematerializationStat(old.getDematerializationStat());
				tmp1.setDividentCouponno(old.getDividentCouponno());
				tmp1.setCmbRecStat(old.getCmbRecStat());
				tmp1.setNomineeBearer(old.getNomineeBearer());
				tmp1.setPaymentBanStat(old.getPaymentBanStat());
				tmp1.setPreemptiveCouponno(old.getPreemptiveCouponno());
				tmp1.setStartSerialno(givenlastSNo.add(new BigDecimal(1)));
				tmp1.setEndSerialno(oldLSNo);
				tmp1.setDestructionStat(old.getDestructionStat());
				tmp1.setSecAdditionalDef(old.getSecAdditionalDef());
				tmp1.setAmount((tmp1.getEndSerialno().subtract(tmp1.getStartSerialno()).add(new BigDecimal(1))));
				tmp1.setCurrCode(old.getCurrCode());
				tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				tmp1.setPaymentBanStatDesc("Bölme");
				session.save(tmp1);
				session.flush();

				Denomination tmp2 = new Denomination();
				tmp2.setIsin(old.getIsin());
				tmp2.setSeries(old.getSeries());
				tmp2.setSeriesGroup(old.getSeriesGroup());
				tmp2.setKupur(old.getKupur());
				tmp2.setCancelStat(spin.get("IPTALDURUMU").toString());
				if (spin.existsAndNotBlank("TEMETTUKUPONNO"))
					tmp2.setDividentCouponno(new BigDecimal(spin.get("TEMETTUKUPONNO").toString()));
				tmp2.setDestructionStat(spin.get("IMHADURUMU").toString());
				tmp2.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
				tmp2.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
				tmp2.setNomineeBearer(spin.get("HAMILMINAMILMI").toString());
				tmp2.setCmbRecStat(spin.get("SPKKAYITDURUMU").toString());
				if (spin.existsAndNotBlank("RUCHANKUPONNO"))
					tmp2.setPreemptiveCouponno(new BigDecimal(spin.get("RUCHANKUPONNO").toString()));
				tmp2.setDematerializationStat(spin.get("KAYDILESMEDURUMU").toString());
				tmp2.setPaymentBanStat(old.getPaymentBanStat());
				tmp2.setCurrCode(curr.getObjid());
				tmp2.setAmount((tmp2.getEndSerialno().subtract(tmp2.getStartSerialno()).add(new BigDecimal(1))));
				tmp2.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
				SecAdditionalDef addDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU"));
				if (addDef == null) {
					throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { spin.getAsString("EKTANIMKODU") });
				}

				tmp2.setSecAdditionalDef(addDef.getObjid());
				tmp2.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				if (spin.existsKey("OPPOSE_ID_OID")) {
					tmp2.setOpposeIdOid(spin.getAsString("OPPOSE_ID_OID"));
				}
				/**
				 * Oppose durumu güncellemeden önce eski haliyle loga pasif kayıt atılır.
				 */
				SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
				tmp2.setPaymentBanStat(spin.get("OPPOSEDURUMU").toString());
				session.save(tmp2);
				session.flush();

				SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
				SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

				SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_GUNCELLEME);
			}
			else if ((givenfirstSNo.compareTo(oldFSNo) == 0) && (givenlastSNo.compareTo(oldLSNo) == -1)) { // 3-5

				SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

				Denomination tmp1 = new Denomination();
				tmp1.setIsin(old.getIsin());
				tmp1.setSeries(old.getSeries());
				tmp1.setSeriesGroup(old.getSeriesGroup());
				tmp1.setKupur(old.getKupur());
				tmp1.setCancelStat(old.getCancelStat());
				tmp1.setDematerializationStat(old.getDematerializationStat());
				tmp1.setDividentCouponno(old.getDividentCouponno());
				tmp1.setCmbRecStat(old.getCmbRecStat());
				tmp1.setNomineeBearer(old.getNomineeBearer());
				tmp1.setPaymentBanStat(old.getPaymentBanStat());
				tmp1.setPreemptiveCouponno(old.getPreemptiveCouponno());
				tmp1.setStartSerialno(givenlastSNo.add(new BigDecimal(1)));
				tmp1.setEndSerialno(oldLSNo);
				tmp1.setCurrCode(old.getCurrCode());
				tmp1.setDestructionStat(old.getDestructionStat());
				tmp1.setSecAdditionalDef(old.getSecAdditionalDef());
				tmp1.setAmount((tmp1.getEndSerialno().subtract(tmp1.getStartSerialno()).add(new BigDecimal(1))));
				tmp1.setPaymentBanStatDesc("Bölme");
				if (spin.existsKey("OPPOSE_ID_OID")) {
					tmp1.setOpposeIdOid(old.getOpposeIdOid());
				}
				tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(tmp1);
				session.flush();

				old.setEndSerialno(givenlastSNo);
				old.setCancelStat(spin.get("IPTALDURUMU").toString());
				if (spin.existsAndNotBlank("TEMETTUKUPONNO"))
					old.setDividentCouponno(new BigDecimal(spin.get("TEMETTUKUPONNO").toString()));
				old.setDestructionStat(spin.get("IMHADURUMU").toString());
				old.setNomineeBearer(spin.get("HAMILMINAMILMI").toString());
				old.setCmbRecStat(spin.get("SPKKAYITDURUMU").toString());
				if (spin.existsAndNotBlank("RUCHANKUPONNO"))
					old.setPreemptiveCouponno(new BigDecimal(spin.get("RUCHANKUPONNO").toString()));
				old.setDematerializationStat(spin.get("KAYDILESMEDURUMU").toString());
				old.setCurrCode(curr.getObjid());
				old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
				old.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
				SecAdditionalDef addDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU"));
				if (addDef == null) {
					throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { spin.getAsString("EKTANIMKODU") });
				}
				old.setSecAdditionalDef(addDef.getObjid());

				if (spin.existsKey("OPPOSE_ID_OID")) {
					old.setOpposeIdOid(spin.getAsString("OPPOSE_ID_OID"));
				}
				SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
				old.setPaymentBanStat(spin.get("OPPOSEDURUMU").toString());
				session.update(old);
				session.flush();

				SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
				SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_GUNCELLEME);
			}
			else if ((givenfirstSNo.compareTo(oldFSNo) == 1) && (givenlastSNo.compareTo(oldLSNo) == 0)) { // 5-9,9-9

				SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

				Denomination tmp2 = new Denomination();
				old.setEndSerialno(givenfirstSNo.subtract(new BigDecimal(1)));
				old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
				old.setPaymentBanStatDesc("Bölme");
				session.update(old);
				session.flush();

				tmp2.setIsin(old.getIsin());
				tmp2.setSeries(old.getSeries());
				tmp2.setSeriesGroup(old.getSeriesGroup());
				tmp2.setKupur(old.getKupur());
				tmp2.setCancelStat(spin.get("IPTALDURUMU").toString());
				if (spin.existsAndNotBlank("TEMETTUKUPONNO"))
					tmp2.setDividentCouponno(new BigDecimal(spin.get("TEMETTUKUPONNO").toString()));
				tmp2.setDestructionStat(spin.get("IMHADURUMU").toString());
				tmp2.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
				tmp2.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
				tmp2.setNomineeBearer(spin.get("HAMILMINAMILMI").toString());
				tmp2.setCmbRecStat(spin.get("SPKKAYITDURUMU").toString());
				if (spin.existsAndNotBlank("RUCHANKUPONNO"))
					tmp2.setPreemptiveCouponno(new BigDecimal(spin.get("RUCHANKUPONNO").toString()));
				tmp2.setDematerializationStat(spin.get("KAYDILESMEDURUMU").toString());
				tmp2.setPaymentBanStat(old.getPaymentBanStat());
				tmp2.setCurrCode(curr.getObjid());
				tmp2.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
				tmp2.setAmount((tmp2.getEndSerialno().subtract(tmp2.getStartSerialno()).add(new BigDecimal(1))));

				SecAdditionalDef addDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU"));

				if (addDef == null) {
					throw new KSPException(ErrorConstants.H014_errorCode, "Ek Tanım Kodu tanımlı olmalıdır.", new String[] { spin.getAsString("EKTANIMKODU") });
				}
				tmp2.setSecAdditionalDef(addDef.getObjid());
				tmp2.setRecordStatus(KSPConstants.STATUS_ACTIVE);

				if (spin.existsKey("OPPOSE_ID_OID")) {
					tmp2.setOpposeIdOid(spin.getAsString("OPPOSE_ID_OID"));
				}

				SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
				tmp2.setPaymentBanStat(spin.get("OPPOSEDURUMU").toString());
				session.save(tmp2);
				session.flush();

				SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
				SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
						messageOid, SecuritiesConstants.LOG_PURPOSE_GUNCELLEME);
			}
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	public static SP updateOppose(SP spin) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		try {
			session = HibernateUtil.getSession();
			Oppose old = OpposeUtil.getOpposeInfo(spin);
			if (null != old) {
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(old);
					session.refresh(old);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanıcı tarafından degistirildi.");
				}

				BigDecimal givenfirstSNo = spin.get("ILKSERINO").toBigDecimal();
				BigDecimal givenlastSNo = spin.get("SONSERINO").toBigDecimal();
				BigDecimal adet = spin.get("ADET").toBigDecimal();

				if (givenfirstSNo.compareTo(givenlastSNo) > 0) {
					throw new KSPException(ErrorConstants.F062_errorCode, "ilk seri numarası son seri numarasından buyuk olamaz");
				}
				else if (adet.compareTo((givenlastSNo.add(new BigDecimal(1))).subtract(givenfirstSNo)) != 0) {
					throw new KSPException(ErrorConstants.F063_errorCode,
							"adet bilgisi son seri no ile ilk seri no arassndaki fark + 1 kadar olmalıdır.");
				}

				BigDecimal oldFSNo = old.getDenStartSerialNo();
				BigDecimal oldLSNo = old.getDenEndSerialNo();

				if (new CurrencyModel().findByCurrencyCode(spin.getAsString("PARABIRIMI")) == null) {
					throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));
				}

				/**
				 * Seri numaraları eski kaydın seri numaralarına eşitse
				 */
				if ((givenfirstSNo.compareTo(oldFSNo) == 0) && (givenlastSNo.compareTo(oldLSNo) == 0)) {
					OpposeUtil.createOpposeLog(old, SecuritiesConstants.LOG_STATUS_PASIF);
					old.setSecStat(spin.getAsString("NEW_SEC_STAT"));
					old.setOpposeRefNo(spin.get("NEW_REF_NO").toBigDecimal());
					old.setCourtName(spin.getAsString("COURT_NAME"));
					old.setInvAccIdOid(spin.getAsString("INV_ACC_ID_OID"));
					old.setMbrIdOid(spin.getAsString("MBR_ID_OID"));
					old.setNotificationDate(spin.getAsString("NOTIF_DATE"));
					old.setFileNo(spin.getAsString("FILE_NO"));
					old.setMsgIdOid(spin.getAsString("MSG_ID_OID"));
					old.setStatCode(spin.getAsString("OP_TYPE"));
					session.update(old);
					OpposeUtil.createOpposeLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE);
					spOut.put("OPPOSE_OID", old.getObjid());
				
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) == 1) && (givenlastSNo.compareTo(oldLSNo) == -1)) {
					/**
					 * Seri numaraları aradaysa
					 */
					BigDecimal oldAmount = old.getDenAmount();
					BigDecimal oldTotalAmount = old.getTotalAmount();
					OpposeUtil.createOpposeLog(old, SecuritiesConstants.LOG_STATUS_PASIF);
					old.setDenEndSerialNo(givenfirstSNo.subtract(new BigDecimal(1)));
					old.setDenAmount((old.getDenEndSerialNo().subtract(old.getDenStartSerialNo()).add(new BigDecimal(1))));
					old.setTotalAmount(oldTotalAmount.multiply(old.getDenAmount()).divide(oldAmount, 0, BigDecimal.ROUND_DOWN));
					session.update(old);

					Oppose tmp1 = new Oppose();
					tmp1.setIsinOid(old.getIsinOid());
					tmp1.setDenSeries(old.getDenSeries());
					tmp1.setDenSeriesGroup(old.getDenSeriesGroup());
					tmp1.setDenKupur(old.getDenKupur());
					tmp1.setDenDividentCouponno(old.getDenDividentCouponno());
					tmp1.setDenNomineeBearer(old.getDenNomineeBearer());
					tmp1.setSecStat(old.getSecStat());
					tmp1.setStatCode(old.getStatCode());
					tmp1.setDenPreemptiveCouponno(old.getDenPreemptiveCouponno());
					tmp1.setDenStartSerialNo(givenlastSNo.add(new BigDecimal(1)));
					tmp1.setDenEndSerialNo(oldLSNo);
					tmp1.setAddDefOid(old.getAddDefOid());
					tmp1.setDenAmount((tmp1.getDenEndSerialNo().subtract(tmp1.getDenStartSerialNo()).add(new BigDecimal(1))));
					tmp1.setDenCurrCodeOid(old.getDenCurrCodeOid());
					tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					tmp1.setOpposeRefNo(old.getOpposeRefNo());
					tmp1.setCourtName(old.getCourtName());
					tmp1.setInvAccIdOid(old.getInvAccIdOid());
					tmp1.setMbrIdOid(old.getMbrIdOid());
					tmp1.setNotificationDate(old.getNotificationDate());
					tmp1.setTotalAmount(oldTotalAmount.multiply(tmp1.getDenAmount()).divide(oldAmount, 0, BigDecimal.ROUND_DOWN));
					tmp1.setFileNo(old.getFileNo());
					tmp1.setMsgIdOid(old.getMsgIdOid());
					tmp1.setStatCode(old.getStatCode());
					session.save(tmp1);

					Oppose tmp2 = new Oppose();
					tmp2.setIsinOid(old.getIsinOid());
					tmp2.setDenSeries(old.getDenSeries());
					tmp2.setDenSeriesGroup(old.getDenSeriesGroup());
					tmp2.setDenKupur(old.getDenKupur());
					tmp2.setDenDividentCouponno(old.getDenDividentCouponno());
					tmp2.setDenNomineeBearer(old.getDenNomineeBearer());
					tmp2.setSecStat(spin.getAsString("NEW_SEC_STAT"));
					tmp2.setDenPreemptiveCouponno(old.getDenPreemptiveCouponno());
					tmp2.setDenStartSerialNo(spin.get("ILKSERINO").toBigDecimal());
					tmp2.setDenEndSerialNo(spin.get("SONSERINO").toBigDecimal());
					tmp2.setAddDefOid(old.getAddDefOid());
					tmp2.setDenAmount((tmp2.getDenEndSerialNo().subtract(tmp2.getDenStartSerialNo()).add(new BigDecimal(1))));
					tmp2.setDenCurrCodeOid(old.getDenCurrCodeOid());
					tmp2.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					tmp2.setOpposeRefNo(spin.get("NEW_REF_NO").toBigDecimal());
					tmp2.setCourtName(spin.getAsString("COURT_NAME"));
					tmp2.setInvAccIdOid(spin.getAsString("INV_ACC_ID_OID"));
					tmp2.setMbrIdOid(spin.getAsString("MBR_ID_OID"));
					tmp2.setNotificationDate(spin.getAsString("NOTIF_DATE"));
					tmp2.setTotalAmount(spin.get("TOTAL_AMOUNT").toBigDecimal());
					tmp2.setFileNo(spin.getAsString("FILE_NO"));
					tmp2.setMsgIdOid(spin.getAsString("MSG_ID_OID"));
					tmp2.setStatCode(spin.getAsString("OP_TYPE"));
					session.save(tmp2);
					spOut.put("OPPOSE_OID", tmp2.getObjid());

					OpposeUtil.createOpposeLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE);
					OpposeUtil.createOpposeLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE);
					OpposeUtil.createOpposeLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE);
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) == 0) && (givenlastSNo.compareTo(oldLSNo) < 0)) { //Seri numaraları başlangıçta ise
																												 
					OpposeUtil.createOpposeLog(old, SecuritiesConstants.LOG_STATUS_PASIF);

					Oppose tmp1 = new Oppose();
					tmp1.setIsinOid(old.getIsinOid());
					tmp1.setDenSeries(old.getDenSeries());
					tmp1.setDenSeriesGroup(old.getDenSeriesGroup());
					tmp1.setDenKupur(old.getDenKupur());
					tmp1.setDenDividentCouponno(old.getDenDividentCouponno());
					tmp1.setDenNomineeBearer(old.getDenNomineeBearer());
					tmp1.setSecStat(spin.getAsString("NEW_SEC_STAT"));
					tmp1.setDenPreemptiveCouponno(old.getDenPreemptiveCouponno());
					tmp1.setDenStartSerialNo(givenlastSNo.add(new BigDecimal(1)));
					tmp1.setDenEndSerialNo(oldLSNo);
					tmp1.setAddDefOid(old.getAddDefOid());
					tmp1.setDenAmount((tmp1.getDenEndSerialNo().subtract(tmp1.getDenStartSerialNo()).add(new BigDecimal(1))));
					tmp1.setDenCurrCodeOid(old.getDenCurrCodeOid());
					tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					tmp1.setOpposeRefNo(spin.get("NEW_REF_NO").toBigDecimal());
					tmp1.setCourtName(spin.getAsString("COURT_NAME"));
					tmp1.setInvAccIdOid(spin.getAsString("INV_ACC_ID_OID"));
					tmp1.setMbrIdOid(spin.getAsString("MBR_ID_OID"));
					tmp1.setNotificationDate(spin.getAsString("NOTIF_DATE"));
					tmp1.setTotalAmount(spin.get("TOTAL_AMOUNT").toBigDecimal());
					tmp1.setFileNo(spin.getAsString("FILE_NO"));
					tmp1.setMsgIdOid(spin.getAsString("MSG_ID_OID"));
					tmp1.setStatCode(spin.getAsString("OP_TYPE"));
					session.save(tmp1);
					spOut.put("OPPOSE_OID", tmp1.getObjid());

					old.setDenEndSerialNo(givenlastSNo);
					old.setDenAmount((old.getDenEndSerialNo().subtract(old.getDenStartSerialNo()).add(new BigDecimal(1))));
					old.setTotalAmount(old.getTotalAmount().subtract(spin.get("TOTAL_AMOUNT").toBigDecimal()));
					session.update(old);

					OpposeUtil.createOpposeLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE);
					OpposeUtil.createOpposeLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE);
				}
				else if ((givenfirstSNo.compareTo(oldFSNo) >0 ) && (givenlastSNo.compareTo(oldLSNo) == 0)) {
					/**
					 * Seri numaraları sondaysa
					 */
					OpposeUtil.createOpposeLog(old, SecuritiesConstants.LOG_STATUS_PASIF);
					old.setDenEndSerialNo(givenfirstSNo.subtract(new BigDecimal(1)));
					old.setDenAmount((old.getDenEndSerialNo().subtract(old.getDenStartSerialNo()).add(new BigDecimal(1))));
					old.setTotalAmount(old.getTotalAmount().subtract(spin.get("TOTAL_AMOUNT").toBigDecimal()));
					session.update(old);

					Oppose tmp2 = new Oppose();
					tmp2.setIsinOid(old.getIsinOid());
					tmp2.setDenSeries(old.getDenSeries());
					tmp2.setDenSeriesGroup(old.getDenSeriesGroup());
					tmp2.setDenKupur(old.getDenKupur());
					tmp2.setDenDividentCouponno(old.getDenDividentCouponno());
					tmp2.setDenNomineeBearer(old.getDenNomineeBearer());
					tmp2.setSecStat(spin.getAsString("NEW_SEC_STAT"));
					tmp2.setDenPreemptiveCouponno(old.getDenPreemptiveCouponno());
					tmp2.setDenStartSerialNo(spin.get("ILKSERINO").toBigDecimal());
					tmp2.setDenEndSerialNo(spin.get("SONSERINO").toBigDecimal());
					tmp2.setAddDefOid(old.getAddDefOid());
					tmp2.setDenAmount((tmp2.getDenEndSerialNo().subtract(tmp2.getDenStartSerialNo()).add(new BigDecimal(1))));
					tmp2.setDenCurrCodeOid(old.getDenCurrCodeOid());
					tmp2.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					tmp2.setOpposeRefNo(spin.get("NEW_REF_NO").toBigDecimal());
					tmp2.setCourtName(spin.getAsString("COURT_NAME"));
					tmp2.setInvAccIdOid(spin.getAsString("INV_ACC_ID_OID"));
					tmp2.setMbrIdOid(spin.getAsString("MBR_ID_OID"));
					tmp2.setNotificationDate(spin.getAsString("NOTIF_DATE"));
					tmp2.setTotalAmount(spin.get("TOTAL_AMOUNT").toBigDecimal());
					tmp2.setFileNo(spin.getAsString("FILE_NO"));
					tmp2.setMsgIdOid(spin.getAsString("MSG_ID_OID"));
					tmp2.setStatCode(spin.getAsString("OP_TYPE"));
					session.save(tmp2);
					spOut.put("OPPOSE_OID", tmp2.getObjid());
					OpposeUtil.createOpposeLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE);
					OpposeUtil.createOpposeLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE);
				}
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		
		return spOut;
	}

	/**
	 * opposeRefNo parametresine göre veritabanından ilgili oppose kaydını getiren metod
	 * 
	 * @param opposeRefNo
	 * @return oppose
	 * @throws KSPException
	 * 
	 */
	public static List getOpposeByRefNo(BigDecimal opposeRefNo) throws KSPException {

		Session session = null;
		List list = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select oppose from Oppose as oppose where oppose.opposeRefNo =:opposeRefNo");
			query.setParameter("opposeRefNo", opposeRefNo);
			list = query.list();
			// birden fazla kayıt dönebilir
			if (!list.isEmpty())
				return list;
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return list;
	}

	/**
	 * Küpür bilgilerini döndürür...
	 * 
	 * @param addDefCode
	 * @return @throws KSPException
	 */
	public static Oppose getOpposeInfo(SP spin) throws KSPException {
		List iter = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			if (!spin.getAsString("TERTIBI").equals("") && !spin.getAsString("TERTIPGRUBU").equals("")) {
				query = session
						.createQuery("select opp from Oppose as opp, Currency as curr, Isin as isin "
								+ "where opp.isinOid =isin.objid and "
								+ "isin.isin=:isin and "
								+ "opp.denSeries =:series and "
								+ "opp.denSeriesGroup =:seriesGroup and "
								+ "opp.denKupur =:kupur and "
								+ "opp.denStartSerialNo <=:startSerialno and "
								+ "opp.denEndSerialNo >=:endSerialno and "
								+ "opp.denCurrCodeOid =curr.objid and "
								+ "curr.currencyCode=:currencyCode");
				query.setParameter("isin", spin.getAsString("ISIN"));
				query.setParameter("series", spin.getAsString("TERTIBI"));
				query.setParameter("seriesGroup", spin.getAsString("TERTIPGRUBU"));
				query.setParameter("kupur", new BigDecimal(spin.getAsString("KUPUR")));
				query.setParameter("startSerialno", new BigDecimal(spin.getAsString("ILKSERINO")));
				query.setParameter("endSerialno", new BigDecimal(spin.getAsString("SONSERINO")));
				query.setParameter("currencyCode", spin.getAsString("PARABIRIMI"));
			}
			else if (spin.getAsString("TERTIBI").equals("") && !spin.getAsString("TERTIPGRUBU").equals("")) {
				query = session
						.createQuery("select opp from Oppose as opp, Currency as curr, Isin as isin "
								+ "where opp.isinOid =isin.objid and "
								+ "isin.isin=:isin and "
								+ "opp.denSeries is null and "
								+ "opp.denSeriesGroup =:seriesGroup and "
								+ "opp.denKupur =:kupur and "
								+ "opp.denStartSerialNo <=:startSerialno and "
								+ "opp.denEndSerialNo >=:endSerialno and "
								+ "opp.denCurrCodeOid=curr.objid and "
								+ "curr.currencyCode=:currencyCode");

				query.setParameter("isin", spin.getAsString("ISIN"));
				query.setParameter("seriesGroup", spin.getAsString("TERTIPGRUBU"));
				query.setParameter("kupur", new BigDecimal(spin.getAsString("KUPUR")));
				query.setParameter("startSerialno", new BigDecimal(spin.getAsString("ILKSERINO")));
				query.setParameter("endSerialno", new BigDecimal(spin.getAsString("SONSERINO")));
				query.setParameter("currencyCode", spin.getAsString("PARABIRIMI"));
			}
			else if (!spin.getAsString("TERTIBI").equals("") && spin.getAsString("TERTIPGRUBU").equals("")) {
				query = session
						.createQuery("select opp from Oppose as opp, Currency as curr, Isin as  isin "
								+ "where opp.isinOid =isin.objid and "
								+ "isin.isin=:isin and "
								+ "opp.denSeries =:series and "
								+ "opp.denSeriesGroup is null  and "
								+ "opp.denKupur =:kupur and "
								+ "opp.denStartSerialNo <=:startSerialno and "
								+ "opp.denEndSerialNo >=:endSerialno and "
								+ "opp.denCurrCodeOid=curr.objid and "
								+ "curr.currencyCode=:currencyCode");

				query.setParameter("isin", spin.getAsString("ISIN"));
				query.setParameter("series", spin.getAsString("TERTIBI"));
				query.setParameter("kupur", new BigDecimal(spin.getAsString("KUPUR")));
				query.setParameter("startSerialno", new BigDecimal(spin.getAsString("ILKSERINO")));
				query.setParameter("endSerialno", new BigDecimal(spin.getAsString("SONSERINO")));
				query.setParameter("currencyCode", spin.getAsString("PARABIRIMI"));
			}
			else if (spin.getAsString("TERTIBI").equals("") && spin.getAsString("TERTIPGRUBU").equals("")) {
				query = session
						.createQuery("select opp from Oppose as opp, Currency as curr, Isin as isin "
								+ "where opp.isinOid =isin.objid and "
								+ "isin.isin=:isin and "
								+ "opp.denSeries is null and "
								+ "opp.denSeriesGroup is null and "
								+ "opp.denKupur =:kupur and "
								+ "opp.denStartSerialNo <=:startSerialno and "
								+ "opp.denEndSerialNo >=:endSerialno and "
								+ "opp.denCurrCodeOid=curr.objid and "
								+ "curr.currencyCode=:currencyCode");

				query.setParameter("isin", spin.getAsString("ISIN"));
				query.setParameter("kupur", new BigDecimal(spin.getAsString("KUPUR")));
				query.setParameter("startSerialno", new BigDecimal(spin.getAsString("ILKSERINO")));
				query.setParameter("endSerialno", new BigDecimal(spin.getAsString("SONSERINO")));
				query.setParameter("currencyCode", spin.getAsString("PARABIRIMI"));
			}

			if (query != null) {
				query.setMaxResults(1);
				iter = query.list();
				if (iter.size() == 1) {
					return (Oppose) iter.get(0);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	/**
	 * Küpür bilgilerini döndürür...
	 * 
	 * @param addDefCode
	 * @return @throws KSPException
	 */
	public static OpposeEntry getOpposeEntryInfo(SP spin) throws KSPException {
		List iter = null;
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			Query<?> query = null;
			if (!spin.getAsString("SERIES").equals("") && !spin.getAsString("SERIES_GROUP").equals("")) {
				query = session
						.createQuery("select opp from OpposeEntry as opp, Isin as isin "
								+ "where opp.isinOid =isin.objid and "
								+ "isin.isin=:isin and "
								+ "opp.denSeries =:series and "
								+ "opp.denSeriesGroup =:seriesGroup and "
								+ "opp.denKupur =:kupur and "
								+ "((opp.denStartSerialNo <=:startSerialno and "
								+ "opp.denEndSerialNo >=:endSerialno) "
								+ "or (opp.denStartSerialNo<=:endSerialno  and opp.denStartSerialNo>=:startSerialno) "
								+ "or (opp.denEndSerialNo>=:startSerialno and opp.denEndSerialNo<=:endSerialno)) and "
								+ "opp.denCurrCodeOid =:currencyCode and "
								+ "opp.opStat = 'GR' ");
				query.setParameter("isin", spin.getAsString("ISIN"));
				query.setParameter("series", spin.getAsString("SERIES"));
				query.setParameter("seriesGroup", spin.getAsString("SERIES_GROUP"));
				query.setParameter("kupur", new BigDecimal(spin.getAsString("KUPUR")));
				query.setParameter("startSerialno", new BigDecimal(spin.getAsString("START_SERIAL_NO")));
				query.setParameter("endSerialno", new BigDecimal(spin.getAsString("END_SERIAL_NO")));
				query.setParameter("currencyCode", spin.getAsString("CURR_CODE_OID"));
			}
			else if (spin.getAsString("SERIES").equals("") && !spin.getAsString("SERIES_GROUP").equals("")) {
				query = session
						.createQuery("select opp from OpposeEntry as opp, Isin as isin "
								+ "where opp.isinOid =isin.objid and "
								+ "isin.isin=:isin and "
								+ "opp.denSeries is null and "
								+ "opp.denSeriesGroup =:seriesGroup and "
								+ "opp.denKupur =:kupur and "
								+ "((opp.denStartSerialNo <=:startSerialno and "
								+ "opp.denEndSerialNo >=:endSerialno) "
								+ "or (opp.denStartSerialNo<=:endSerialno  and opp.denStartSerialNo>=:startSerialno) "
								+ "or (opp.denEndSerialNo>=:startSerialno and opp.denEndSerialNo<=:endSerialno)) and "
								+ "opp.denCurrCodeOid=:currencyCode and "
								+ "opp.opStat = 'GR' ");
				query.setParameter("isin", spin.getAsString("ISIN"));
				query.setParameter("seriesGroup", spin.getAsString("SERIES_GROUP"));
				query.setParameter("kupur", new BigDecimal(spin.getAsString("KUPUR")));
				query.setParameter("startSerialno", new BigDecimal(spin.getAsString("START_SERIAL_NO")));
				query.setParameter("endSerialno", new BigDecimal(spin.getAsString("END_SERIAL_NO")));
				query.setParameter("currencyCode", spin.getAsString("CURR_CODE_OID"));
			}
			else if (!spin.getAsString("SERIES").equals("") && spin.getAsString("SERIES_GROUP").equals("")) {
				query = session
						.createQuery("select opp from OpposeEntry as opp,Isin as  isin "
								+ "where opp.isinOid =isin.objid and "
								+ "isin.isin=:isin and "
								+ "opp.denSeries =:series and "
								+ "opp.denSeriesGroup is null  and "
								+ "opp.denKupur =:kupur and "
								+ "((opp.denStartSerialNo <=:startSerialno and "
								+ "opp.denEndSerialNo >=:endSerialno) "
								+ "or (opp.denStartSerialNo<=:endSerialno  and opp.denStartSerialNo>=:startSerialno) "
								+ "or (opp.denEndSerialNo>=:startSerialno and opp.denEndSerialNo<=:endSerialno)) and "
								+ "opp.denCurrCodeOid=:currencyCode and "
								+ "opp.opStat = 'GR' ");

				query.setParameter("isin", spin.getAsString("ISIN"));
				query.setParameter("series", spin.getAsString("SERIES"));
				query.setParameter("kupur", new BigDecimal(spin.getAsString("KUPUR")));
				query.setParameter("startSerialno", new BigDecimal(spin.getAsString("START_SERIAL_NO")));
				query.setParameter("endSerialno", new BigDecimal(spin.getAsString("END_SERIAL_NO")));
				query.setParameter("currencyCode", spin.getAsString("CURR_CODE_OID"));
			}
			else if (spin.getAsString("SERIES").equals("") && spin.getAsString("SERIES_GROUP").equals("")) {
				query = session
						.createQuery("select opp from OpposeEntry as opp,Isin as isin "
								+ "where opp.isinOid =isin.objid and "
								+ "isin.isin=:isin and "
								+ "opp.denSeries is null and "
								+ "opp.denSeriesGroup is null and "
								+ "opp.denKupur =:kupur and "
								+ "((opp.denStartSerialNo <=:startSerialno and "
								+ "opp.denEndSerialNo >=:endSerialno) "
								+ "or (opp.denStartSerialNo<=:endSerialno  and opp.denStartSerialNo>=:startSerialno) "
								+ "or (opp.denEndSerialNo>=:startSerialno and opp.denEndSerialNo<=:endSerialno)) and "
								+ "opp.denCurrCodeOid=:currencyCode and "
								+ "opp.opStat = 'GR' ");

				query.setParameter("isin", spin.getAsString("ISIN"));
				query.setParameter("kupur", new BigDecimal(spin.getAsString("KUPUR")));
				query.setParameter("startSerialno", new BigDecimal(spin.getAsString("START_SERIAL_NO")));
				query.setParameter("endSerialno", new BigDecimal(spin.getAsString("END_SERIAL_NO")));
				query.setParameter("currencyCode", spin.getAsString("CURR_CODE_OID"));
			}

			if (query != null) {
				query.setMaxResults(1);

				iter = query.list();
				if (iter.size() == 1) {
					return (OpposeEntry) iter.get(0);
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static void createOpposeLog(Oppose opp, String logStat) throws KSPException {
		try {
			OpposesLog opposeLog = new OpposesLog();
			opposeLog.setCourtName(opp.getCourtName());
			opposeLog.setFileNo(opp.getFileNo());
			opposeLog.setInvAccIdOid(opp.getInvAccIdOid());
			opposeLog.setMbrIdOid(opp.getMbrIdOid());
			opposeLog.setNotificationDate(opp.getNotificationDate());
			opposeLog.setOpposeRefNo(opp.getOpposeRefNo());
			opposeLog.setStatCode(opp.getStatCode());
			opposeLog.setSecStat(opp.getSecStat());
			opposeLog.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			EntityUtil.saveOrUpdateEntity(opposeLog);
		}
		
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
	}

}