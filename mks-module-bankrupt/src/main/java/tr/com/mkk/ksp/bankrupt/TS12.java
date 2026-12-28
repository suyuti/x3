package tr.com.mkk.ksp.bankrupt;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.internal.BankruptUtil;
import tr.com.mkk.ksp.bankrupt.orm.Tasfiye;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.common.intface.ErrorConstants;

@Component(name = MksComponent.Bankrupt)
public class TS12 {

	/**
	 * <b>Servis adi: </b>TS12_ADD_NEW_ENTRY <br>
	 * <b>Amac: </b> TS12 Tasfiye Kaldırma Giriş <br>
	 * <b>Spect: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11044071 <br>
	 * <b>Input: </b>
	 * INV_REG_NO_OID,KARAR_TARIHI,KARAR_NO,BILDIREN_KURUM,ACIKLAMA,SENDER,
	 * USER_OID <br>
	 * <b>Output: </b>TASFIYE_OID
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.TS12_ADD_NEW_ENTRY)
	public SP addNewEntry(SP sp) throws KSPException {

		Session session = null;
		try {

			String regNoOid = sp.getAsString("INV_REG_NO_OID");
			String kararTarihi = sp.getAsString("KARAR_TARIHI");
			String kararNo = sp.getAsString("KARAR_NO");
			String bildirenKurum = sp.getAsString("BILDIREN_KURUM");
			String aciklama = sp.getAsString("ACIKLAMA");
			String sender = sp.getAsString("SENDER");
			String userCodeOid = BankruptUtil.getDefinedUser(sender).getAsString("USER_OID");
			session = HibernateUtil.getSession();

			/** TS02 Kontrolu yapılır */
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(kararTarihi), new MKKDateTime(true))) {
				throw new KSPException(BankruptConstants.TS02_ErrorCode,
						"Karar Tarihi Bugünün Tarihinden Sonraki"
								+ "Bir Tarih Olamaz");
			}

			/**
			 * Tasfiye tablosunda onay durumunda kayıt olmalı kontrolu sorgusu
			 */
			List tasfiyeOnList = BankruptUtil.getTasfiye(regNoOid, "TS", "ON", "A");

			if (tasfiyeOnList.size() == 0) {
				throw new KSPException(BankruptConstants.TS05_ErrorCode,
						"Onay durumunda kayıt olmalıdır");
			}
			/** RefNo değeri alınır. */
			BigDecimal refNo = ((Tasfiye) tasfiyeOnList.get(0)).getRefNo();
			/**
			 * Tasfiye tablosundan giriş durumunda kayıt olmamalı kontrolu
			 * sorgusu
			 */
			List tasfiyeGrList = BankruptUtil.getTasfiye(regNoOid, "TK", "GR", "A");

			if (tasfiyeGrList.size() != 0) {
				throw new KSPException(BankruptConstants.TS06_ErrorCode,
						"Giriş durumunda kayıt olmamalıdır");
			}

			Tasfiye tasfiye = new Tasfiye();
			tasfiye.setAciklama(aciklama);
			tasfiye.setBildirenKurum(bildirenKurum);
			tasfiye.setIslemTarihi(new MKKDateTime().getDateTime());
			tasfiye.setIslemTipi("GR");
			tasfiye.setKararNumarasi(kararNo);
			tasfiye.setKararTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(kararTarihi));
			tasfiye.setKayitDurumu("A");
			tasfiye.setMbrUserCodeOid(userCodeOid);
			tasfiye.setRefNo(refNo);
			tasfiye.setRegNoOid(regNoOid);
			tasfiye.setTasfiyeTipi("TK");
			tasfiye.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(tasfiye);
			session.flush();
			/**
			 * Bildirim işlemi yapılır.
			 */
			BankruptUtil.call_NOTIFICATION(sp, "1", ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			/**
			 * Onay servisinin kullanması için tasfiye objid değeri sp ye
			 * yüklenir
			 */
			sp.put("TASFIYE_OID", tasfiye.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return sp;
	}

}