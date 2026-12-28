/*
 * Created on Dec 30, 2003
 * 
 */
package tr.com.mkk.ksp.securities;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Iterator;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.BigDecimalFormatter;
import tr.com.mkk.ksp.common.JdbcUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.CurrencyModel;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.DenomUpdateEntry;
import tr.com.mkk.ksp.securities.orm.Denomination;
import tr.com.mkk.ksp.securities.orm.DenominationEntries;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.SecAdditionalDef;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM16 {
	/**
	 * <b>Servis adi: </b>SECURITIES_UPDATE_DENOMINATION <br>
	 * <b>Amac: </b>Kıymet kupur bölme islemi icin yazılmıs bir servistir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımlamaları->TM16 Kupur Bilgilerinin Guncellenmesi <br>
	 * <b>Input: </b>ILKSERINO, SONSERINO, ADET, PARABIRIMI, IPTALDURUMU, TEMETTUKUPONNO, IMHADURUMU, HAMILMINAMILMI, SPKKAYITDURUMU, RUCHANKUPONNO, KAYDILESMEDURUMU, OPPOSEDURUMU,
	 * KIYMETDURUMUACIKLAMA <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_DENOMINATION)
	public SP updateDenomination(SP spin) throws KSPException {
		Session session = null;
		String msgChannel = spin.existsKey(SecuritiesConstants.MSG_CHANNEL) ? spin.getAsString(SecuritiesConstants.MSG_CHANNEL) : "";
		try {
			String processType = spin.getAsString("PROCESS_TYPE");
			String workType = spin.existsKey("WORK_TYPE") ? spin.getAsString("WORK_TYPE") : "";
			BigDecimal givenfirstSNo = null;
			BigDecimal givenlastSNo = null;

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

			if (!workType.equals("CANCEL")) {
				/**
				 * Ekranda yapılmış olması gereken kontroller yapılıyor.
				 */
				validate(spin);

				/**
				 * seri numaraları kontroleri
				 */
				givenfirstSNo = spin.get("ILKSERINO").toBigDecimal();
				givenlastSNo = spin.get("SONSERINO").toBigDecimal();
				BigDecimal adet = spin.get("ADET").toBigDecimal();

				if (givenfirstSNo.compareTo(givenlastSNo) > 0) {
					throw new KSPException(ErrorConstants.F062_errorCode, "ilk seri numarası son seri numarasından buyuk olamaz");
				}
				else if (adet.compareTo((givenlastSNo.add(new BigDecimal(1))).subtract(givenfirstSNo)) != 0) {
					throw new KSPException(ErrorConstants.F063_errorCode,
							"adet bilgisi son seri no ile ilk seri no arassndaki fark + 1 kadar olmalıdır.");
				}
			}

			/**
			 * !Bu kontrol her durumda yapılıyor. Giriş durumu kayıt kontrolü yapılıyor. (processType="ENTRY" için)diğer paramatrelerle birlikte henuz değiştirilmemiş seri no lar arasında herhangibir
			 * kayıt olmamalıdır.
			 */
			SP tempSP = new SP();
			tempSP.put("PARABIRIMI", spin.getAsString("PARABIRIMI"));
			tempSP.put("ISIN", spin.getAsString("ISIN"));
			tempSP.put("TERTIBI", spin.getAsString("TERTIBI"));
			tempSP.put("TERTIPGRUBU", spin.existsKey("TERTIPGRUBU") ? spin.getAsString("TERTIPGRUBU") : "");
			tempSP.put("KUPUR", spin.getAsString("KUPUR"));
			tempSP.put("ILKSERINO", spin.getAsString("OLD_ILKSERINO"));
			tempSP.put("SONSERINO", spin.getAsString("OLD_SONSERINO"));
			tempSP.put("HAMILMINAMILMI", spin.getAsString("HAMILMINAMILMI"));

			if (processType.equals("ENTRY") && isEntryExistOnEntriesForKB(tempSP))
				throw new KSPException(ErrorConstants.H095_errorCode, "KUPUR KAYIT GIRIS  listesinde kayıt olmamalıdır");
			else if (!workType.equals("CANCEL") && processType.equals("APP_CAN") && !isEntryExistOnEntriesForKB(tempSP)) {
				throw new KSPException(ErrorConstants.H096_errorCode, "KUPUR KAYIT GIRIS  listesinde kayıt olmalıdır");
			}

			if (!workType.equals("CANCEL")) {
				/**
				 * Sistemde ilgili kriterlere göre bölünecek küpür var mı kontrolu yapılıyor.
				 */
				Denomination old = null;
				// eğer CSV ise
				old = SecuritiesUtil._getDenominationInfo(spin);

				if (null == old) {
					throw new KSPException(ErrorConstants.H008_errorCode,
							"ISIN kodu,tertibi,tertib grubu ,kupur ,bas seri no ve bitis seri no arası + Nevi bazında sistemde kayıt olmalıdır.");
				}

				/**
				 * CSV ve Ekrandan(TM16AU) gelen istekler için değişiklik kontrolu yapılıyor. iptal durumunda yapılmaz.
				 */
				isAnyChangeExist(spin, old);

				if ((spin.get("ILKSERINO").toString().equals(old.getStartSerialno().toString()))
						&& (spin.get("SONSERINO").toString().equals(old.getEndSerialno().toString())))
					ExceptionHandler.throwCSException("Başlangıç ve bitiş numaraları değiştirilmeksizin küpür bölme yapılamaz.");

				String currOid = null;

				Currency curr = new CurrencyModel().findByCurrencyCode(spin.getAsString("PARABIRIMI").trim());
				if (curr == null) {
					throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı degil", new String[] { spin.getAsString("PARABIRIMI").trim() });
				}
				currOid = curr.getObjid();

				SP userSP = new SP();
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP.put("USER_CODE", spin.getAsString("SENDER"));
				userSP = ServiceExecuter.execute(userSP);

				if (processType.equals("ENTRY")) {
					DenominationEntries newDenominationEntries = new DenominationEntries();
					BigDecimal denominationRefNo = SecuritiesUtil.getNewID(SecuritiesConstants.VAL_SEQ_DENOMENTRY_REF_NO);
					newDenominationEntries.setRefNo(denominationRefNo.toString());
					newDenominationEntries.setIsinOid(SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "").getObjid());
					if (spin.existsKey("EKTANIMKODUOID"))
						newDenominationEntries.setAddDefCodeOid(spin.getAsString("EKTANIMKODUOID"));
					else
						newDenominationEntries.setAddDefCodeOid(SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU")).getObjid());
					newDenominationEntries.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
					newDenominationEntries.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
					newDenominationEntries.setSeries(spin.getAsString("TERTIBI"));
					if (spin.existsKey("TERTIPGRUBU"))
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
					newDenominationEntries.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
					newDenominationEntries.setCurrCodeOid(currOid);
					newDenominationEntries.setStatusCode(SecuritiesConstants.STAT_KUPUR_BOLME_GIRIS);
					newDenominationEntries.setEntryDate(spin.getAsString("RECEIVED_DATE"));
					newDenominationEntries.setEntryMbrUserCodeOid(userSP.getAsString("USER_OID"));
					newDenominationEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					newDenominationEntries.setDenomOid(old.getObjid());
					session.save(newDenominationEntries);
					session.flush();
				}
				else if (processType.equals("APP_CAN")) {
					DenominationEntries dene = new DenominationEntries();
					Query<?> query = session.createQuery("select dene from DenominationEntries dene " +
							"where dene.refNo = :refNo " +
							"and dene.statusCode = 'BG' ");
					query.setParameter("refNo", spin.getAsString("REFNO"));
					List lst = query.list();
					if (lst.size() > 0)
						dene = (DenominationEntries) lst.get(0);

					if (workType.equals("APPROVE")) {
						if (dene.getStartSerialno().compareTo(givenfirstSNo) != 0 ||
								dene.getEndSerialno().compareTo(givenlastSNo) != 0) {
							dene.setStatusCode(SecuritiesConstants.STAT_KUPUR_BOLME_GUNCELLEME);
							session.update(dene);

							DenominationEntries newDenominationEntries = new DenominationEntries();
							newDenominationEntries.setRefNo(dene.getRefNo());
							newDenominationEntries.setIsinOid(SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "").getObjid());
							newDenominationEntries.setAddDefCodeOid(SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU")).getObjid());
							newDenominationEntries.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
							newDenominationEntries.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
							newDenominationEntries.setSeries(spin.getAsString("TERTIBI"));
							if (spin.existsKey("TERTIPGRUBU"))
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
							newDenominationEntries.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
							newDenominationEntries.setCurrCodeOid(currOid);
							newDenominationEntries.setStatusCode(SecuritiesConstants.STAT_KUPUR_BOLME_ONAY);
							newDenominationEntries.setEntryDate(spin.getAsString("RECEIVED_DATE"));
							newDenominationEntries.setEntryMbrUserCodeOid(userSP.getAsString("USER_OID"));
							newDenominationEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(newDenominationEntries);
						}
						else {
							dene.setStatusCode(SecuritiesConstants.STAT_KUPUR_BOLME_ONAY);
							session.update(dene);
						}
						session.flush();

						BigDecimal oldFSNo = old.getStartSerialno();
						BigDecimal oldLSNo = old.getEndSerialno();

						Currency currency = new CurrencyModel().findByCurrencyCode(spin.getAsString("PARABIRIMI"));

						if (currency == null)
							throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

						String currencyCodeOid = currency.getObjid();

						String senderMember = spin.getAsString("SENDER");
						String messageOid = spin.getAsString("MESSAGE_OID");
						String msgFuncOid = spin.getAsString("MSG_FUNCTION_OID");

						// Update edilecek kayıt, birbirini ezme durumunu
						// engellemek icin kilitlenir.
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(old);
							session.refresh(old);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanıcı tarafından degistirildi.");

						}

						// her ikisi DE eşitse
						if ((givenfirstSNo.compareTo(oldFSNo) == 0) && (givenlastSNo.compareTo(oldLSNo) == 0)) { // 3-9
							if (!spin.existsKey("DENO_DESTRUCT_INFO"))
								SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
							else
								SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
							old.setCancelStat(spin.getAsString("IPTALDURUMU"));
							old.setDividentCouponno(new BigDecimal(spin.getAsString("TEMETTUKUPONNO")));
							old.setDestructionStat(spin.getAsString("IMHADURUMU"));
							old.setNomineeBearer(spin.getAsString("HAMILMINAMILMI"));
							old.setCmbRecStat(spin.getAsString("SPKKAYITDURUMU"));
							old.setAmount(spin.get("ADET").toBigDecimal());
							old.setPreemptiveCouponno(new BigDecimal(spin.getAsString("RUCHANKUPONNO")));
							old.setDematerializationStat(spin.getAsString("KAYDILESMEDURUMU"));
							old.setPaymentBanStat(spin.getAsString("OPPOSEDURUMU"));
							old.setCurrCode(currencyCodeOid);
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

							if (!spin.existsKey("DENO_DESTRUCT_INFO"))
								SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
							else
								SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);

						}
						else if ((givenfirstSNo.compareTo(oldFSNo) == 1) && (givenlastSNo.compareTo(oldLSNo) == -1)) { // 5-7

							SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
									messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

							old.setEndSerialno(givenfirstSNo.subtract(new BigDecimal(1)));
							old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
							old.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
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
							tmp1.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
							session.save(tmp1);
							session.flush();

							Denomination tmp2 = new Denomination();
							tmp2.setIsin(old.getIsin());
							tmp2.setSeries(old.getSeries());
							tmp2.setSeriesGroup(old.getSeriesGroup());
							tmp2.setKupur(old.getKupur());
							tmp2.setCancelStat(spin.get("IPTALDURUMU").toString());
							tmp2.setDividentCouponno(new BigDecimal(spin.get("TEMETTUKUPONNO").toString()));
							tmp2.setDestructionStat(spin.get("IMHADURUMU").toString());
							tmp2.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
							tmp2.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
							tmp2.setNomineeBearer(spin.get("HAMILMINAMILMI").toString());
							tmp2.setCmbRecStat(spin.get("SPKKAYITDURUMU").toString());
							tmp2.setPreemptiveCouponno(new BigDecimal(spin.get("RUCHANKUPONNO").toString()));
							tmp2.setDematerializationStat(spin.get("KAYDILESMEDURUMU").toString());
							tmp2.setPaymentBanStat(spin.get("OPPOSEDURUMU").toString());
							tmp2.setCurrCode(currencyCodeOid);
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
							session.save(tmp2);
							session.flush();

							SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
									messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
							SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
									messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

							if (!spin.existsKey("DENO_DESTRUCT_INFO"))
								SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
							else
								SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);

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
							tmp1.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
							if (spin.existsKey("OPPOSE_ID_OID")) {
								tmp1.setOpposeIdOid(old.getOpposeIdOid());
							}
							tmp1.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(tmp1);
							session.flush();

							old.setEndSerialno(givenlastSNo);
							old.setCancelStat(spin.get("IPTALDURUMU").toString());
							old.setDividentCouponno(new BigDecimal(spin.get("TEMETTUKUPONNO").toString()));
							old.setDestructionStat(spin.get("IMHADURUMU").toString());
							old.setNomineeBearer(spin.get("HAMILMINAMILMI").toString());
							old.setCmbRecStat(spin.get("SPKKAYITDURUMU").toString());
							old.setPreemptiveCouponno(new BigDecimal(spin.get("RUCHANKUPONNO").toString()));
							old.setDematerializationStat(spin.get("KAYDILESMEDURUMU").toString());
							old.setPaymentBanStat(spin.get("OPPOSEDURUMU").toString());
							old.setCurrCode(currencyCodeOid);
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
							session.update(old);
							session.flush();

							if (!spin.existsKey("DENO_DESTRUCT_INFO"))
								SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
							else
								SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);

							SecuritiesUtil.createDenLog(tmp1, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
									messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
						}
						else if ((givenfirstSNo.compareTo(oldFSNo) == 1) && (givenlastSNo.compareTo(oldLSNo) == 0)) { // 5-9,9-9

							SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
									messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);

							Denomination tmp2 = new Denomination();
							old.setEndSerialno(givenfirstSNo.subtract(new BigDecimal(1)));
							old.setAmount((old.getEndSerialno().subtract(old.getStartSerialno()).add(new BigDecimal(1))));
							old.setPaymentBanStatDesc(spin.getAsString("KIYMETDURUMUACIKLAMA"));
							session.update(old);
							session.flush();

							tmp2.setIsin(old.getIsin());
							tmp2.setSeries(old.getSeries());
							tmp2.setSeriesGroup(old.getSeriesGroup());
							tmp2.setKupur(old.getKupur());
							tmp2.setCancelStat(spin.get("IPTALDURUMU").toString());
							tmp2.setDividentCouponno(new BigDecimal(spin.get("TEMETTUKUPONNO").toString()));
							tmp2.setDestructionStat(spin.get("IMHADURUMU").toString());
							tmp2.setStartSerialno(spin.get("ILKSERINO").toBigDecimal());
							tmp2.setEndSerialno(spin.get("SONSERINO").toBigDecimal());
							tmp2.setNomineeBearer(spin.get("HAMILMINAMILMI").toString());
							tmp2.setCmbRecStat(spin.get("SPKKAYITDURUMU").toString());
							tmp2.setPreemptiveCouponno(new BigDecimal(spin.get("RUCHANKUPONNO").toString()));
							tmp2.setDematerializationStat(spin.get("KAYDILESMEDURUMU").toString());
							tmp2.setPaymentBanStat(spin.get("OPPOSEDURUMU").toString());
							tmp2.setCurrCode(currencyCodeOid);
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

							session.save(tmp2);
							session.flush();

							SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
									messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
							if (!spin.existsKey("DENO_DESTRUCT_INFO"))
								SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_BOLME);
							else
								SecuritiesUtil.createDenLog(tmp2, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
										messageOid, SecuritiesConstants.LOG_PURPOSE_KUPUR_IMHA);
						}
					}
				}
				session.flush();
			}
			else {
				/** Eğer Cancel durumundaysa */
				DenominationEntries dene = null;
				Query<?> query = session.createQuery("select dene from DenominationEntries dene " +
						"where dene.refNo = :refNo " +
						"and dene.statusCode = 'BG' ");
				query.setParameter("refNo", spin.getAsString("REFNO"));
				List lst = query.list();
				if (lst.size() > 0) {
					dene = (DenominationEntries) lst.get(0);
					dene.setStatusCode(SecuritiesConstants.STAT_KUPUR_BOLME_IPTAL);
					session.update(dene);
					session.flush();
				} // Cancel edilecek kaydın bulunamaması kontrolu method
					// girişinde yapılmıştı.
			}

			if (SecuritiesConstants.MSG_CHANNEL_CSV.equals(msgChannel)) {
				String csvRow = spin.getAsString("CSV_ROW");
				SecuritiesUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"), csvRow, ErrorConstants._0000_errorCode,
						true);
			}
		}
		catch (Exception e) {
			if (SecuritiesConstants.MSG_CHANNEL_CSV.equals(msgChannel)) {
				String csvRow = spin.getAsString("CSV_ROW");
				SecuritiesUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"), csvRow, new KSPException(e).getCode(), true);

			}
			else
				ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_UPDATE_ALL_DENOMINATION <br>
	 * <b>Amac: </b>Kupur bilgilerinde toplu guncelleme yapılır <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ISIN, EK_TANIM, TEMETTU_KUPON_NO, RUCHAN_KUPON_NO, NAMA_HAMILINE, IPTAL_DURUMU, IMHA_DURUMU, SPK_KAYIT_DURUMU, KAYDILESME_DURUMU <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_ALL_DENOMINATION)
	public SP updateAllDenomination(SP spin) throws KSPException {
		Session session = null;
		Connection conn = null;
		PreparedStatement stmt = null;
		ResultSet result = null;

		String ISIN = spin.get("ISIN").toString();
		String TEMETTU_KUPON_NO = spin.get("TEMETTU_KUPON_NO").toString();
		String RUCHAN_KUPON_NO = spin.get("RUCHAN_KUPON_NO").toString();
		String NAMA_HAMILINE = spin.get("NAMA_HAMILINE").toString();
		String IPTAL_DURUMU = spin.get("IPTAL_DURUMU").toString();
		String IMHA_DURUMU = spin.get("IMHA_DURUMU").toString();
		String SPK_KAYIT_DURUMU = spin.get("SPK_KAYIT_DURUMU").toString();
		String KAYDILESME_DURUMU = spin.get("KAYDILESME_DURUMU").toString();

		String processType = spin.getAsString("PROCESS_TYPE");
		String workType = spin.existsKey("WORK_TYPE") ? spin.getAsString("WORK_TYPE") : "";

		Isin isn = StringUtils.isEmpty(ISIN) ? null : SecuritiesUtil._getIsin(ISIN, "");
		String isinOid = (null == isn) ? "" : isn.getObjid();

		try {
			session = HibernateUtil.getSession();
			DenomUpdateEntry due = null;

			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP.put("USER_CODE", spin.getAsString("SENDER"));
			userSP = ServiceExecuter.execute(userSP);

			if (processType.equals("ENTRY")) {
				String sorgu = "";
				sorgu += "select due from DenomUpdateEntry due " +
						"where due.isinOid = :isinOid " +
						"and due.opStat = 'GR' ";
				Query queue = session.createQuery(sorgu);
				queue.setParameter("isinOid", isinOid);
				List lst = queue.list();
				if (lst.size() > 0)
					due = (DenomUpdateEntry) lst.get(0);

				if (due != null)
					throw new KSPException(ErrorConstants.TM684_errorCode,
							"DenomUpdateEntries tablosunda aynı isin'a ait 'GR' durumlu kayıt olmamalıdır.");

				due = new DenomUpdateEntry();
				BigDecimal denominationRefNo = SecuritiesUtil.getNewID(SecuritiesConstants.VAL_SEQ_DENOMENTRY_REF_NO);
				due.setRefNo(denominationRefNo.toString());
				due.setIsinOid(isinOid);
				due.setDividentCouponno(TEMETTU_KUPON_NO);
				due.setPreemptiveCouponno(RUCHAN_KUPON_NO);
				due.setNomineeBearer(NAMA_HAMILINE);
				due.setCancelStat(IPTAL_DURUMU);
				due.setDestructionStat(IMHA_DURUMU);
				due.setCmbRecStat(SPK_KAYIT_DURUMU);
				due.setDematerializationStat(KAYDILESME_DURUMU);
				due.setOpStat(SecuritiesConstants.STAT_GIRIS);
				due.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
				due.setEntryDate(new MKKDateTime().getDateTime());
				due.setEnterUsercodeOid(userSP.getAsString("USER_OID"));
				due.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				session.save(due);
				session.flush();
			}
			else if (processType.equals("APP_CAN")) {
				Query queue = session.createQuery("select due from DenomUpdateEntry due " +
						"where due.refNo = :refNo " +
						"and due.opStat = 'GR' ");
				queue.setParameter("refNo", spin.getAsString("REFNO"));
				List lst = queue.list();
				if (lst.size() > 0)
					due = (DenomUpdateEntry) lst.get(0);
				else
					throw new KSPException(
							ErrorConstants.TM683_errorCode,
							"DenomUpdateEntries tablosunda kaydın durum kodu 'GR' olmalıdır.");

				if (workType.equals("CANCEL")) {
					due.setOpStat(SecuritiesConstants.STAT_IPTAL);
					due.setApproveDate(new MKKDateTime().getDateTime());
					due.setApproveUsercodeOid(userSP.getAsString("USER_OID"));
					session.update(due);
					session.flush();
				}
				else if (workType.equals("APPROVE")) {
					String tkn = due.getDividentCouponno() != null ? due.getDividentCouponno() : "";
					String rkn = due.getPreemptiveCouponno() != null ? due.getPreemptiveCouponno() : "";
					String nh = due.getNomineeBearer() != null ? due.getNomineeBearer() : "";
					String dd = due.getCancelStat() != null ? due.getCancelStat() : "";
					String id = due.getDestructionStat() != null ? due.getDestructionStat() : "";
					String skd = due.getCmbRecStat() != null ? due.getCmbRecStat() : "";
					String kd = due.getDematerializationStat() != null ? due.getDematerializationStat() : "";

					if (!tkn.equals(TEMETTU_KUPON_NO) || !rkn.equals(RUCHAN_KUPON_NO) ||
							!nh.equals(NAMA_HAMILINE) || !dd.equals(IPTAL_DURUMU) || !id.equals(IMHA_DURUMU) ||
							!skd.equals(SPK_KAYIT_DURUMU) || !kd.equals(KAYDILESME_DURUMU)) {
						due.setOpStat(SecuritiesConstants.STAT_DUZELTME);
						due.setApproveUsercodeOid(userSP.getAsString("USER_OID"));
						due.setApproveDate(new MKKDateTime().getDateTime());
						session.update(due);

						DenomUpdateEntry due2 = new DenomUpdateEntry();
						due2.setRefNo(due.getRefNo());
						due2.setIsinOid(isinOid);
						due2.setDividentCouponno(TEMETTU_KUPON_NO);
						due2.setPreemptiveCouponno(RUCHAN_KUPON_NO);
						due2.setNomineeBearer(NAMA_HAMILINE);
						due2.setCancelStat(IPTAL_DURUMU);
						due2.setDestructionStat(IMHA_DURUMU);
						due2.setCmbRecStat(SPK_KAYIT_DURUMU);
						due2.setDematerializationStat(KAYDILESME_DURUMU);
						due2.setApproveDate(new MKKDateTime().getDateTime());
						due2.setEntryDate(new MKKDateTime().getDateTime());
						due2.setOpStat(SecuritiesConstants.STAT_ONAY);
						due2.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
						due2.setEnterUsercodeOid(userSP.getAsString("USER_OID"));
						due2.setApproveUsercodeOid(userSP.getAsString("USER_OID"));
						due2.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						session.save(due2);
						session.flush();
					}
					else {
						due.setOpStat(SecuritiesConstants.STAT_ONAY);
						due.setApproveDate(new MKKDateTime().getDateTime());
						due.setApproveUsercodeOid(userSP.getAsString("USER_OID"));
						session.update(due);
						session.flush();
					}

					boolean needsNotification = StringUtils.isNotEmpty(TEMETTU_KUPON_NO) || StringUtils.isNotEmpty(RUCHAN_KUPON_NO);
					SP notifSP = null;
					if (needsNotification) {
						notifSP = SecuritiesUtil.call_ACCESS_CONTROL_PROCESS_MESSAGE("UPDATE_ALL_DENOMINATION", spin.getAsString("SENDER"),
								spin.getAsString("SENDER_MEMBER"), KSPConstants.KIYMET_TANIMLAMA, String.valueOf(BaseConstants.CHANNEL_WEB));
						notifSP.put("ISIN", isn.getIsin());
						notifSP.put("ISIN_DESC", isn.getIsinDesc());
						notifSP.put("ISLEM_TARIHI", new MKKDateTime(true).toDateString());
					}

					Denomination denom = getDenominationFromisinOid(isinOid);

					String sqlStr = "UPDATE DENOMINATIONS  SET RECORD_STATUS=RECORD_STATUS ";

					if (StringUtils.isNotEmpty(TEMETTU_KUPON_NO)) {
						sqlStr += ", DIVIDENT_COUPONNO = ? ";
						notifSP.put("YENI_TEMETTU_KUPON_NO", TEMETTU_KUPON_NO);
						notifSP.put("ESKI_TEMETTU_KUPON_NO", (denom.getDividentCouponno() == null) ? "" : denom.getDividentCouponno().toString());
					}
					if (StringUtils.isNotEmpty(RUCHAN_KUPON_NO)) {
						sqlStr += ", PREEMPTIVE_COUPONNO = ? ";
						notifSP.put("YENI_RUCHAN_KUPON_NO", RUCHAN_KUPON_NO);
						notifSP.put("ESKI_RUCHAN_KUPON_NO", (denom.getPreemptiveCouponno() == null) ? "" : denom.getPreemptiveCouponno().toString());
					}
					if (StringUtils.isNotEmpty(NAMA_HAMILINE)) {
						sqlStr += ", NOMINEE_BEARER = ? ";
					}
					if (StringUtils.isNotEmpty(IPTAL_DURUMU)) {
						sqlStr += ", CANCEL_STAT = ? ";
					}
					if (StringUtils.isNotEmpty(IMHA_DURUMU)) {
						sqlStr += ", DESTRUCTION_STAT = ? ";
					}
					if (StringUtils.isNotEmpty(SPK_KAYIT_DURUMU)) {
						sqlStr += ", CMB_REC_STAT = ? ";
					}
					if (StringUtils.isNotEmpty(KAYDILESME_DURUMU)) {
						sqlStr += ", DEMATERIALIZATION_STAT = ? ";
					}

					sqlStr += "WHERE ISIN_OID=? ";

					try {
						/**
						 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
						 * edilir. Hata kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Güncelleme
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

						conn = JdbcUtil.getConnection(KSPConstants.MKKDS);
						stmt = conn.prepareStatement(sqlStr);

						int index = 0;
						if (StringUtils.isNotEmpty(TEMETTU_KUPON_NO)) {
							stmt.setString(++index, TEMETTU_KUPON_NO);
						}
						if (StringUtils.isNotEmpty(RUCHAN_KUPON_NO)) {
							stmt.setString(++index, RUCHAN_KUPON_NO);
						}
						if (StringUtils.isNotEmpty(NAMA_HAMILINE)) {
							stmt.setString(++index, NAMA_HAMILINE);
						}
						if (StringUtils.isNotEmpty(IPTAL_DURUMU)) {
							stmt.setString(++index, IPTAL_DURUMU);
						}
						if (StringUtils.isNotEmpty(IMHA_DURUMU)) {
							stmt.setString(++index, IMHA_DURUMU);
						}
						if (StringUtils.isNotEmpty(SPK_KAYIT_DURUMU)) {
							stmt.setString(++index, SPK_KAYIT_DURUMU);
						}
						if (StringUtils.isNotEmpty(KAYDILESME_DURUMU)) {
							stmt.setString(++index, KAYDILESME_DURUMU);
						}
						stmt.setString(++index, isinOid);
						result = stmt.executeQuery();
						if (needsNotification)
							SecuritiesUtil.call_NOTIFICATION(notifSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

					}
					catch (Exception e) {
						ExceptionHandler.throwException(e);
					}
					finally {
						JdbcUtil.close(result);
						JdbcUtil.close(stmt);
						JdbcUtil.close(conn);
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_UPDATE_MULTI_DENOMINATION <br>
	 * <b>Amac: </b>Toplu Kupur guncelleme islemini gerceklestirir. <br>
	 * <b>Spect: </b>Menkul Kıymet Tanımları->TM16 Kupur Bilgilerinin Guncellenmesi. <br>
	 * <b>Input: </b>NEW_ISIN, NEW_ILKSERINO, NEW_SONSERINO, NEW_TERTIBI, NEW_TERTIPGRUBU, NEW_KUPUR, NEW_PARABIRIMI, NEW_TEMETTUKUPONNO, NEW_RUCHANKUPONNO, ISIN, ILKSERINO, SONSERINO, TERTIBI,
	 * TERTIPGRUBU, KUPUR, PARABIRIMI <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>EXIST
	 * </ul>
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_MULTI_DENOMINATION)
	public SP updateTableDenomination(SP spin) throws KSPException {
		/** küpür tablo güncelleme */
		Session session = null;

		String newIsin = spin.getAsString("NEW_ISIN");
		String newIlkSeriNo = spin.getAsString("NEW_ILKSERINO");
		String newSonSeriNo = spin.getAsString("NEW_SONSERINO");
		String newTertip = spin.getAsString("NEW_TERTIBI");
		String newTertipGrubu = spin.getAsString("NEW_TERTIPGRUBU");
		String newKupur = spin.getAsString("NEW_KUPUR");
		String newParaBirimi = spin.getAsString("NEW_PARABIRIMI");
		String newTemettu = spin.getAsString("NEW_TEMETTUKUPONNO");
		String newRuchan = spin.getAsString("NEW_RUCHANKUPONNO");
		String senderMember = spin.getAsString("SENDER");
		String processType = spin.getAsString("PROCESS_TYPE");
		String denomOid = spin.getAsString("DENOM_OID");
		String workType = spin.existsKey("WORK_TYPE") ? spin.getAsString("WORK_TYPE") : "";
		String msgChannel = spin.existsKey(SecuritiesConstants.MSG_CHANNEL) ? spin.getAsString(SecuritiesConstants.MSG_CHANNEL) : "";
		String newNomineeBearer = spin.getAsString("HAMILMINAMILMI");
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

			/**
			 * Eğer işlem cancel ise bu kontrolleri yapmamıza gerek yok.
			 */
			if (!workType.equals("CANCEL")) {

				/** Giriş durumu kayıt kontrolü yapılıyor. */
				SP tempSP = new SP();
				tempSP.put("PARABIRIMI", newParaBirimi);
				tempSP.put("ISIN", newIsin);
				tempSP.put("TERTIBI", newTertip);
				tempSP.put("TERTIPGRUBU", newTertipGrubu);
				tempSP.put("KUPUR", newKupur);
				tempSP.put("ILKSERINO", newIlkSeriNo);
				tempSP.put("SONSERINO", newSonSeriNo);
				tempSP.put("KIYMETDURUMUACIKLAMA", spin.get("NEW_KIYMETDURUMUACIKLAMA"));
				tempSP.put(SecuritiesConstants.MSG_CHANNEL, msgChannel);
				if (SecuritiesConstants.MSG_CHANNEL_CSV.equals(msgChannel)) {
					tempSP.put("ORDER_INDEX", spin.getAsString("ORDER_INDEX"));
				}
				/**
				 * Ekranda yapılmış olması gereken kontroller yapılıyor.
				 */
				validate(tempSP);

				// Yeni isin kontrolu yapılıyor.
				if (SecuritiesUtil._getIsin(newIsin, "") == null)
					throw new KSPException(ErrorConstants.H049_errorCode, "ISIN tanımlı degil");
			}

			/** Bu kontrolu her durumda yapıyoruz. */
			if (processType.equals("ENTRY") && isEntryExistOnEntriesForTG(denomOid))
				throw new KSPException(ErrorConstants.H095_errorCode, "KUPUR KAYIT GIRIS  listesinde kayıt olmamalıdır");
			else if (!workType.equals("CANCEL") && processType.equals("APP_CAN") && !isEntryExistOnEntriesForTG(denomOid))
				throw new KSPException(ErrorConstants.H096_errorCode, "KUPUR KAYIT GIRIS  listesinde kayıt olmamalıdır");

			if (!workType.equals("CANCEL")) {
				/**
				 * Para birimi validasyonu yapılıyor
				 */
				String newCurrOid = null;

				Currency curr = new CurrencyModel().findByCurrencyCode(spin.getAsString("PARABIRIMI").trim());
				if (curr == null) {
					throw new KSPException(ErrorConstants.TM352_errorCode, "Doviz kodu tanımlı degil", new String[] { spin.getAsString("PARABIRIMI").trim() });
				}

				if (!StringUtils.isEmpty(newParaBirimi)) {
					Currency newCurr = new CurrencyModel().findByCurrencyCode(newParaBirimi);
					if (newCurr == null)
						throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));
					newCurrOid = newCurr.getObjid();
				}

				Denomination old = null;
				old = SecuritiesUtil._getDenominationInfo(spin);
				if (null == old) {
					throw new KSPException(ErrorConstants.H008_errorCode,
							"ISIN kodu,tertibi,tertib grubu ,kupur ,nevi,bas seri no ve bitis seri no arasında sistemde kayıt olmalıdır.");
				}

				/**
				 * Eğer tertip ve/veya tertipgrubu, kupur değerleri değiştirilmişse aynı isin, serino.. vs. değiştirilen yeni değerlere sahip bir kayıt denominations tablosunda var mı kontrolu
				 * yapılır.
				 */

				BigDecimal kupur = new BigDecimal(spin.getAsString("KUPUR"));
				BigDecimal kupurYeni = new BigDecimal(newKupur);
				if (!StringUtils.equals(newTertip, spin.getAsString("TERTIBI")) ||
						!StringUtils.equals(newTertipGrubu, spin.getAsString("TERTIPGRUBU")) ||
						!StringUtils.equals(newIsin, spin.getAsString("ISIN")) ||
						!StringUtils.equals(newParaBirimi, spin.getAsString("PARABIRIMI")) ||
						!StringUtils.equals(newNomineeBearer, old.getNomineeBearer()) ||
						!(kupur.compareTo(kupurYeni) == 0)) {
					Denomination newDen = SecuritiesUtil._getDenominationInfoForNew(newIsin,
							newTertip, newTertipGrubu, newKupur, newIlkSeriNo, newSonSeriNo, newParaBirimi, newNomineeBearer);
					if (null != newDen) {
						throw new KSPException(ErrorConstants.H080_errorCode,
								"ISIN kodu ,tertibi ,tertib grubu ,kupur ,nevi ,bas seri no ve bitis seri no arasında sistemde kayıt olmamalıdır.");
					}
				}

				SecAdditionalDef secAddDef = null;
				if (spin.existsKey("EKTANIMKODUOID"))
					secAddDef = session.get(SecAdditionalDef.class, spin.getAsString("EKTANIMKODUOID"));
				else
					secAddDef = SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU"));

				SP userSP = new SP();
				userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
				userSP.put("USER_CODE", spin.getAsString("SENDER"));
				userSP = ServiceExecuter.execute(userSP);

				if (processType.equals("ENTRY")) {
					DenominationEntries newDenominationEntries = new DenominationEntries();
					BigDecimal denominationRefNo = SecuritiesUtil.getNewID(SecuritiesConstants.VAL_SEQ_DENOMENTRY_REF_NO);
					newDenominationEntries.setRefNo(denominationRefNo.toString());
					newDenominationEntries.setIsinOid(SecuritiesUtil._getIsin(spin.getAsString("NEW_ISIN"), "").getObjid());
					if (spin.existsKey("EKTANIMKODUOID"))
						newDenominationEntries.setAddDefCodeOid(spin.getAsString("EKTANIMKODUOID"));
					if (spin.existsKey("EKTANIMKODU"))
						newDenominationEntries.setAddDefCodeOid(SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU")).getObjid());
					newDenominationEntries.setStartSerialno(old.getStartSerialno());
					newDenominationEntries.setEndSerialno(old.getEndSerialno());
					newDenominationEntries.setSeries(spin.getAsString("NEW_TERTIBI"));
					if (spin.existsKey("NEW_TERTIPGRUBU"))
						newDenominationEntries.setSeriesGroup(spin.getAsString("NEW_TERTIPGRUBU"));
					newDenominationEntries.setKupur(spin.get("NEW_KUPUR").toBigDecimal());
					newDenominationEntries.setAmount(spin.get("ADET").toBigDecimal());
					newDenominationEntries.setNomineeBearer(spin.getAsString("HAMILMINAMILMI"));
					newDenominationEntries.setDividentCouponno(new BigDecimal(spin.getAsString("NEW_TEMETTUKUPONNO")));
					newDenominationEntries.setPreemptiveCouponno(new BigDecimal(spin.getAsString("NEW_RUCHANKUPONNO")));
					newDenominationEntries.setCancelStat(spin.getAsString("IPTALDURUMU"));
					newDenominationEntries.setDestructionStat(spin.getAsString("IMHADURUMU"));
					newDenominationEntries.setDematerializationStat(spin.getAsString("KAYDILESMEDURUMU"));
					newDenominationEntries.setCmbRecStat(spin.getAsString("SPKKAYITDURUMU"));
					newDenominationEntries.setPaymentBanStat(spin.getAsString("OPPOSEDURUMU"));
					newDenominationEntries.setPaymentBanStatDesc(spin.getAsString("NEW_KIYMETDURUMUACIKLAMA"));
					newDenominationEntries.setCurrCodeOid(newCurrOid);
					newDenominationEntries.setStatusCode(SecuritiesConstants.STAT_TABLO_GUNCEL_GIRIS);
					newDenominationEntries.setEntryDate(spin.getAsString("RECEIVED_DATE"));
					newDenominationEntries.setEntryMbrUserCodeOid(userSP.getAsString("USER_OID"));
					newDenominationEntries.setDenomOid(old.getObjid());
					newDenominationEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					session.save(newDenominationEntries);
					session.flush();
				}
				else if (processType.equals("APP_CAN")) {
					DenominationEntries dene = null;
					Query<?> query = session.createQuery("select dene from DenominationEntries dene " +
							"where dene.refNo = :refNo " +
							"and dene.statusCode = 'GG' " +
							"and dene.nomineeBearer=:nomineeBearer ");
					query.setParameter("refNo", spin.getAsString("REFNO"));
					query.setParameter("nomineeBearer", spin.getAsString("HAMILMINAMILMI"));
					List lst = query.list();
					if (lst.size() > 0)
						dene = (DenominationEntries) lst.get(0);
					else
						throw new KSPException(ErrorConstants.H096_errorCode, "KUPUR KAYIT GIRIS  listesinde kayıt olmalıdır");

					if (workType.equals("APPROVE")) {
						if (spin.getAsString("IS_CHANGE").equals("1")) {
							dene.setStatusCode(SecuritiesConstants.STAT_TABLO_GUNCEL_GUNCELLEME);
							session.update(dene);

							DenominationEntries newDenominationEntries = new DenominationEntries();
							newDenominationEntries.setRefNo(dene.getRefNo());
							newDenominationEntries.setIsinOid(SecuritiesUtil._getIsin(spin.getAsString("NEW_ISIN"), "").getObjid());
							newDenominationEntries.setAddDefCodeOid(SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU")).getObjid());
							newDenominationEntries.setStartSerialno(old.getStartSerialno());
							newDenominationEntries.setEndSerialno(old.getEndSerialno());
							newDenominationEntries.setSeries(spin.getAsString("NEW_TERTIBI"));
							if (spin.existsKey("NEW_TERTIPGRUBU"))
								newDenominationEntries.setSeriesGroup(spin.getAsString("NEW_TERTIPGRUBU"));
							newDenominationEntries.setKupur(spin.get("NEW_KUPUR").toBigDecimal());
							newDenominationEntries.setAmount(spin.get("ADET").toBigDecimal());
							newDenominationEntries.setNomineeBearer(spin.getAsString("HAMILMINAMILMI"));
							newDenominationEntries.setDividentCouponno(new BigDecimal(spin.getAsString("NEW_TEMETTUKUPONNO")));
							newDenominationEntries.setPreemptiveCouponno(new BigDecimal(spin.getAsString("NEW_RUCHANKUPONNO")));
							newDenominationEntries.setCancelStat(spin.getAsString("IPTALDURUMU"));
							newDenominationEntries.setDestructionStat(spin.getAsString("IMHADURUMU"));
							newDenominationEntries.setDematerializationStat(spin.getAsString("KAYDILESMEDURUMU"));
							newDenominationEntries.setCmbRecStat(spin.getAsString("SPKKAYITDURUMU"));
							newDenominationEntries.setPaymentBanStat(spin.getAsString("OPPOSEDURUMU"));
							newDenominationEntries.setPaymentBanStatDesc(spin.getAsString("NEW_KIYMETDURUMUACIKLAMA"));
							newDenominationEntries.setCurrCodeOid(newCurrOid);
							newDenominationEntries.setStatusCode(SecuritiesConstants.STAT_TABLO_GUNCEL_ONAY);
							newDenominationEntries.setEntryDate(spin.getAsString("RECEIVED_DATE"));
							newDenominationEntries.setEntryMbrUserCodeOid(userSP.getAsString("USER_OID"));
							newDenominationEntries.setDenomOid(old.getObjid());
							newDenominationEntries.setRecordStatus(KSPConstants.STATUS_ACTIVE);
							session.save(newDenominationEntries);
						}
						else {
							dene.setStatusCode(SecuritiesConstants.STAT_TABLO_GUNCEL_ONAY);
							session.update(dene);
						}
						session.flush();

						// Update edilecek kayıt, birbirini ezme durumunu
						// engellemek icin kilitlenir.
						try {
							session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(old);
							session.refresh(old);
						}
						catch (HibernateException e) {
							throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanıcı tarafından degistirildi.");
						}

						String messageOid = spin.getAsString("MESSAGE_OID");
						String msgFuncOid = spin.getAsString("MSG_FUNCTION_OID");
						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_PASIF, senderMember, msgFuncOid,
								messageOid, SecuritiesConstants.LOG_PURPOSE_GUNCELLEME);

						// Kaydileşme durumu 'Hayır'dan 'Evet'e güncellenecekse
						// bildirim kaydı atılır.
						if (SecuritiesConstants.DEMATERIALIZATION_STAT_NO.equals(spin.getAsString("KAYDILESMEDURUMU")) &&
								SecuritiesConstants.DEMATERIALIZATION_STAT_YES.equals(old.getDematerializationStat())) {
							SP notifSP = new SP().putAll(spin);
							notifSP.put("PURPOSE", SecuritiesConstants.DEMATERILIZATION_STAT_UPDATE_NOTIF);
							notifSP.remove("MSG_FUNCTION_OID");
							SecuritiesUtil.call_NOTIFICATION(notifSP, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
						}

						old.setIsin(SecuritiesUtil._getIsin(newIsin, "").getObjid());
						old.setSecAdditionalDef(secAddDef.getObjid());
						old.setSeries(newTertip);
						old.setSeriesGroup(newTertipGrubu);
						if (!newKupur.equals(""))
							old.setKupur(new BigDecimal(newKupur));
						old.setNomineeBearer(spin.getAsString("HAMILMINAMILMI"));
						old.setPreemptiveCouponno(new BigDecimal(newRuchan));
						old.setDividentCouponno(new BigDecimal(newTemettu));
						old.setCancelStat(spin.getAsString("IPTALDURUMU"));
						old.setDestructionStat(spin.getAsString("IMHADURUMU"));
						old.setCmbRecStat(spin.getAsString("SPKKAYITDURUMU"));
						old.setDematerializationStat(spin.getAsString("KAYDILESMEDURUMU"));
						old.setPaymentBanStat(spin.getAsString("OPPOSEDURUMU"));
						if (!newParaBirimi.equals(""))
							old.setCurrCode(newCurrOid);
						old.setPaymentBanStatDesc(spin.getAsString("NEW_KIYMETDURUMUACIKLAMA"));

						session.update(old);
						session.flush();

						SecuritiesUtil.createDenLog(old, SecuritiesConstants.LOG_STATUS_ACTIVE, senderMember, msgFuncOid,
								messageOid, SecuritiesConstants.LOG_PURPOSE_GUNCELLEME);

					}
				}
			}
			else {
				/** Eğer İptal işlemi yapılıyorsa */
				DenominationEntries dene = null;
				Query<?> query = session.createQuery("select dene from DenominationEntries dene " +
						"where dene.refNo = :refNo " +
						"and dene.statusCode = 'GG' ");
				query.setParameter("refNo", spin.getAsString("REFNO"));
				List lst = query.list();
				if (lst.size() > 0) {
					dene = (DenominationEntries) lst.get(0);
					dene.setStatusCode(SecuritiesConstants.STAT_TABLO_GUNCEL_IPTAL);
					session.update(dene);
				} // Cancel edilecek kaydın bulunamaması kontrolu method
					// girişinde yapılmıştı.
				session.flush();
			}
			if (SecuritiesConstants.MSG_CHANNEL_CSV.equals(msgChannel)) {
				String csvRow = spin.getAsString("CSV_ROW");
				SecuritiesUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"), csvRow, ErrorConstants._0000_errorCode,
						true);
			}
		}
		catch (Exception e) {
			if (SecuritiesConstants.MSG_CHANNEL_CSV.equals(msgChannel)) {
				MkkLogger.log(MkkLevel.WARN, e);
				String csvRow = spin.getAsString("CSV_ROW");
				SecuritiesUtil.createCSVLog(spin.getAsString("MESSAGE_OID"), spin.getAsString("ORDER_INDEX"), csvRow, new KSPException(e).getCode(), true);
			}
			else
				ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * CSV den gelen değerler ile ilgili kontroller yapılır
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void validate(SP spin) throws KSPException {
		String msgChannel = spin.existsKey(SecuritiesConstants.MSG_CHANNEL) ? spin.getAsString(SecuritiesConstants.MSG_CHANNEL) : "";
		if (SecuritiesConstants.MSG_CHANNEL_CSV.equals(msgChannel)) {
			String orderIndex = spin.existsKey("ORDER_INDEX") ? spin.getAsString("ORDER_INDEX") : "";
			if (StringUtils.isEmpty(orderIndex) || "0".equals(orderIndex))
				throw new KSPException(ErrorConstants.M082_errorCode, "M082");
		}

		String isin = spin.getAsString("ISIN");
		if (StringUtils.isEmpty(isin))
			throw new KSPException(ErrorConstants.TM452_errorCode, "TM452");
		else {
			Isin isinObj = SecuritiesUtil._getIsin(isin, "");
			if (null == isinObj)
				throw new KSPException(ErrorConstants.H049_errorCode, "H049");
		}
		String addDefCode = "";
		if (spin.existsKey("EKTANIMKODU")) {
			addDefCode = spin.getAsString("EKTANIMKODU");
			if (null == SecuritiesUtil.getDefinedAddDef("", addDefCode))
				throw new KSPException(ErrorConstants.TM407_errorCode, "TM407");
		}
		String startSerialNo = spin.getAsString("ILKSERINO");
		if (StringUtils.isEmpty(startSerialNo))
			throw new KSPException(ErrorConstants.TM093_errorCode, "TM093");

		String endSerialNo = spin.getAsString("SONSERINO");
		if (StringUtils.isEmpty(endSerialNo))
			throw new KSPException(ErrorConstants.TM093_errorCode, "TM093");

		String kupur = spin.getAsString("KUPUR");
		if (StringUtils.isEmpty(kupur))
			throw new KSPException(ErrorConstants.TM051_errorCode, "TM051");

		String dovizKodu = spin.getAsString("PARABIRIMI");
		if (StringUtils.isEmpty(dovizKodu))
			throw new KSPException(ErrorConstants.TM352_errorCode, "TM352", new String[] { dovizKodu });

		String aciklama = spin.getAsString("KIYMETDURUMUACIKLAMA");
		if (StringUtils.isEmpty(aciklama) || aciklama.length() > 100)
			throw new KSPException(ErrorConstants.TM050_errorCode, "TM050");

	}

	/**
	 * 
	 * Küpür bölme işleminde giriş ve onay durumları için ilgili kaydın tabloda varlığını kontrol eden method'dur. <br>
	 * <b>Used By : Küpür bölme: Both Aurora screens and CSV</b></br>
	 * 
	 * @return ilgili kaydın tablodaki varlığı boolean olarak dönülür.
	 * @param spin: AU classından gelen içinde küpür bölme ve güncelleme için ekrandan veya CSV den gelen değerler yüklüdür.
	 * @param session: Çağrı yapan methoddan gelen hibernate oturumu
	 * @see {@link #updateDenomination(SP)}
	 * @throws KSPException
	 * 
	 * @since MKS-4.10
	 */
	public static boolean isEntryExistOnEntriesForKB(SP spin) throws Exception {
		Iterator it = null;
		// Kupur Doviz Kodu + ISIN kodu + Tertibi + Tertib Grubu + Kupur +
		// (Bas Seri Numarası ile Bitis Seri No arası) + Nevi bazında KUPUR
		// KAYIT GIRIS listesinde kayıt olmamalıdır.
		// Hata kodu = "H095"
		StringBuilder sqlStr = new StringBuilder();

		Session session = HibernateUtil.getSession();

		sqlStr.append("select denEntries ");
		sqlStr.append("from DenominationEntries denEntries, Currency as curr, Isin as isin ");
		sqlStr.append("where denEntries.currCodeOid=curr.objid ");
		sqlStr.append("and curr.currencyCode=:paraBirimi ");
		sqlStr.append("and denEntries.statusCode in ('BG', 'GG') ");
		sqlStr.append("and denEntries.isinOid=isin.objid ");
		sqlStr.append("and isin.isin=:isin ");

		if (!spin.getAsString("TERTIBI").equals("")) // tertibi alanı boşa
														// güncellenmiş
														// olabilir.
			sqlStr.append("and denEntries.series=:tertibi ");
		else
			sqlStr.append("and denEntries.series is null ");
		if (!spin.getAsString("TERTIPGRUBU").equals("")) // ekrandan boşa
															// güncellenmiş
															// olabilir.
			sqlStr.append("and denEntries.seriesGroup = :tertipGrubu ");
		else
			sqlStr.append("and denEntries.seriesGroup is null ");
		sqlStr.append("and denEntries.kupur=:kupur ");
		sqlStr.append("and (denEntries.startSerialno >=:startSerialno  and denEntries.endSerialno <=:endSerialno) ");
		sqlStr.append("and denEntries.nomineeBearer=:nomineeBearer ");
		Query<?> query;
		try {
			query = session.createQuery(sqlStr.toString());

			query.setParameter("paraBirimi", spin.getAsString("PARABIRIMI"));
			query.setParameter("isin", spin.getAsString("ISIN"));

			if (!spin.getAsString("TERTIBI").equals("")) // tertibi alanı boş
															// girilmiş
															// olabilir.
				query.setParameter("tertibi", spin.getAsString("TERTIBI"));
			if (!spin.getAsString("TERTIPGRUBU").equals("")) // ekrandan hiç
																// gelmemiş
																// olabilir.
				query.setParameter("tertipGrubu", spin.getAsString("TERTIPGRUBU"));

			query.setParameter("kupur", spin.get("KUPUR").toBigDecimal());
			query.setParameter("startSerialno", spin.get("ILKSERINO").toBigDecimal());
			query.setParameter("endSerialno", spin.get("SONSERINO").toBigDecimal());
			query.setParameter("nomineeBearer", spin.getAsString("HAMILMINAMILMI"));

			it = query.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		boolean isExist = false;
		DenominationEntries de = null;
		if (it.hasNext()) {
			isExist = true;
			de = (DenominationEntries) it.next();
			// Veritabanından alınacak kayıt başka process için refresh edilir.
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(de);
				session.refresh(de);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanıcı tarafından degistirildi.");
			}
		}
		return isExist;
	}

	/**
	 * 
	 * Küpür güncelleme işleminde giriş ve onay durumları için ilgili kaydın tabloda varlığını kontrol eden method'dur. <br>
	 * <b>Used By :Küpür Güncelleme; Only Aurora screens </b></br>
	 * 
	 * @return ilgili kaydın tablodaki varlığı boolean olarak dönülür.
	 * @param denomOid : DenominationEntries tablosunda bulunan giriş durumundaki kaydın, Denominations tablosundaki ana kaydına ait olan obje id değeridir.
	 * @param session: Çağrı yapan methoddan gelen hibernate oturumu
	 * @see {@link #updateTableDenomination(SP)}
	 * @throws KSPException
	 * 
	 * @since MKS-4.10
	 */
	public static boolean isEntryExistOnEntriesForTG(String denomOid) throws Exception {
		if (StringUtils.isEmpty(denomOid))
			return false;

		Iterator it = null;
		// Kupur Doviz Kodu + ISIN kodu + Tertibi + Tertib Grubu + Kupur +
		// (Bas Seri Numarası ile Bitis Seri No arası) bazında KUPUR KAYIT GIRIS
		// listesinde kayıt olmamalıdır.
		// Hata kodu = "H095"
		StringBuilder sqlStr = new StringBuilder();

		Session session = HibernateUtil.getSession();

		sqlStr.append("select denEntries ");
		sqlStr.append("from DenominationEntries denEntries ");
		sqlStr.append("where denEntries.denomOid=:denomOid ");
		sqlStr.append("and denEntries.statusCode =:statusCode ");
		Query<?> query;
		try {
			query = session.createQuery(sqlStr.toString());
			query.setParameter("denomOid", denomOid);
			query.setParameter("statusCode", "GG");
			it = query.iterate();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		boolean isExist = false;
		DenominationEntries de = null;
		if (it.hasNext()) {
			isExist = true;
			de = (DenominationEntries) it.next();
			// Veritabanından alınacak kayıt başka process için refresh edilir.
			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(de);
				session.refresh(de);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu baska bir kullanıcı tarafından degistirildi.");
			}
		}
		return isExist;
	}

	/**
	 * Küpür güncelleme işleminde herhangi bir değişikliğin yapılmışlığını kontrol eder. <br>
	 * <b>Used By : Küpür bölme; Both Aurora screens and CSV</b></br>
	 * 
	 * @return void//Ekrandan gelen bilgilerle varolan bilgiler karşılaştırılıp değişiklik durumunda Exception atılır.
	 * @param spin: AU classından gelen içinde, küpür bölme için, ekrandan veya CSV den gelen değerler yüklüdür.
	 * @param old: Çağrı yapan methoddan gelen <code>Denomination</code> nesnesi.
	 * @see {@link #updateDenomination(SP)}
	 * @throws KSPException
	 * 
	 * @since MKS-4.10
	 */
	private static void isAnyChangeExist(SP spin, Denomination old)
			throws KSPException {
		boolean isChange = false;

		if (spin.existsKey("ISIN")) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getIsin()),
					SecuritiesUtil._getIsin(spin.getAsString("ISIN"), "")
							.getObjid())) {
				isChange = true;
			}
		}
		if (spin.existsKey("EKTANIMKODU")) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getSecAdditionalDef()),
					SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU")).getObjid())) {
				isChange = true;
			}
		}
		if (spin.existsKey("EKTANIMKODU")) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getSecAdditionalDef()),
					SecuritiesUtil.getDefinedAddDef("", spin.getAsString("EKTANIMKODU")).getObjid())) {
				isChange = true;
			}
		}
		if (spin.existsKey("TERTIPGRUBU")) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getSeriesGroup()),
					spin.getAsString("TERTIPGRUBU"))) {
				isChange = true;
			}
		}
		if (spin.existsKey("TERTIBI")) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getSeries()),
					spin.getAsString("TERTIBI"))) {
				isChange = true;
			}
		}

		if (spin.existsKey("KUPUR")) {
			BigDecimalFormatter formatter = new BigDecimalFormatter();
			String temp = formatter.getFormattedValue(old.getKupur(), 3);
			String spKupur = formatter.getFormattedValue(spin.getAsString("KUPUR"), 3);
			if (!StringUtils.equals(temp,
					spKupur)) {
				isChange = true;
			}
		}

		if (spin.existsKey("IPTALDURUMU")) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getCancelStat()),
					spin.getAsString("IPTALDURUMU"))) {
				isChange = true;
			}
		}
		if (spin.existsKey("RUCHANKUPONNO") && !isChange) {
			if (!StringUtils.equals(StringUtils.defaultString((old.getPreemptiveCouponno() == null) ? "" : old.getPreemptiveCouponno().toString()),
					spin.getAsString("RUCHANKUPONNO"))) {
				isChange = true;
			}
		}
		if (spin.existsKey("IMHADURUMU") && !isChange) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getDestructionStat()),
					spin.getAsString("IMHADURUMU"))) {
				isChange = true;
			}
		}
		if (spin.existsKey("HAMILMINAMILMI") && !isChange) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getNomineeBearer()),
					spin.getAsString("HAMILMINAMILMI"))) {
				isChange = true;
			}
		}
		if (spin.existsKey("SPKKAYITDURUMU") && !isChange) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getCmbRecStat()),
					spin.getAsString("SPKKAYITDURUMU"))) {
				isChange = true;
			}
		}
		if (spin.existsKey("TEMETTUKUPONNO") && !isChange) {
			if (!StringUtils.equals(StringUtils.defaultString((old.getDividentCouponno() == null) ? "" : old.getDividentCouponno().toString()),
					spin.getAsString("TEMETTUKUPONNO"))) {
				isChange = true;
			}
		}
		if (spin.existsKey("KAYDILESMEDURUMU") && !isChange) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getDematerializationStat()),
					spin.getAsString("KAYDILESMEDURUMU"))) {
				isChange = true;
			}
		}
		if (spin.existsKey("OPPOSEDURUMU") && !isChange) {
			if (!StringUtils.equals(StringUtils.defaultString(old.getPaymentBanStat()),
					spin.getAsString("OPPOSEDURUMU"))) {
				isChange = true;
			}
		}
		if (isChange)
			throw new KSPException(
					ErrorConstants.H078_errorCode,
					"Küpür Bölme ile başlangıç seri no ve bitiş seri no sahaları dışındaki sahalarda değişiklik yapılamaz");
	}

	private static Denomination getDenominationFromisinOid(String isinOid) throws KSPException {
		try {
			String denomStr = "select d from Denomination d where d.isin=:isinOid";
			Session session = HibernateUtil.getSession();
			Query denomQuery = session.createQuery(denomStr);
			denomQuery.setParameter("isinOid", isinOid);
			List dlst = denomQuery.list();
			if (dlst.size() > 0) {
				return (Denomination) dlst.get(0);
			}
			else {
				return new Denomination();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
}