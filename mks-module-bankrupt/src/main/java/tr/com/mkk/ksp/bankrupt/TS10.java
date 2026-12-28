package tr.com.mkk.ksp.bankrupt;

import java.math.BigDecimal;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.bankrupt.internal.BankruptConstants;
import tr.com.mkk.ksp.bankrupt.orm.Tasfiye;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * TS10- Tasfiye Giriş
 * 
 * @author yyilmaz
 */
@Component(name = MksComponent.Bankrupt)
public class TS10 {

	/**
	 * <b>Servis adi: </b>BANKRUPT_TS10_CREATE <br>
	 * <b>Amac: </b> TS10 Tasfiye Giriş Ekranından girilen bilgileri Tasfiye
	 * tablosuna yazar <br>
	 * <b>Spect: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11043911 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.BANKRUPT_TS10_CREATE)
	public SP createSP(SP inSp) throws KSPException {
		Session session = null;
		SP outSp = new SP();

		try {
			session = HibernateUtil.getSession();

			/**
			 * Specte yer alan TS01 Kontrolüne gerek duyulmamıştır.
			 */

			// TS02 Kontrolü
			if (MKKDateTimeUtil.isAfterDate(new MKKDateTime(inSp.getAsString(BankruptConstants.KARARTARIHI)), new MKKDateTime(true))) {
				throw new KSPException(BankruptConstants.TS02_ErrorCode, "Karar Tarihi Bugünün Tarihinden Sonraki" +
						"Bir Tarih Olamaz");

			}

			// TS03 Kontrolü
			StringBuilder strSql = new StringBuilder();
			// strSql.append("select tsf ");
			strSql.append("select tsf from Tasfiye tsf ");
			strSql.append("where tsf.tasfiyeTipi='TS' ");
			strSql.append("and tsf.islemTipi='GR' ");
			strSql.append("and tsf.kayitDurumu='A' ");
			strSql.append("and tsf.regNoOid =:regNoOid");

			Query<?> query = session.createQuery(strSql.toString());

			query.setParameter("regNoOid", inSp.getAsString(BankruptConstants.REG_NO_OID));

			List resultList = query.list();
			if (resultList.size() > 0) {
				throw new KSPException(BankruptConstants.TS03_ErrorCode,
						"Sicile Ait Tasfiye Tipi ='TS',İşlem Tipi='GR'," +
								"Kayıt Durumu='A' tipinde kayıt olmaması gereklidir.");
			}

			// TS04 Kontrolü
			StringBuilder strSql2 = new StringBuilder();
			strSql2.append("select t ");
			strSql2.append("from Tasfiye t ");
			strSql2.append("where t.tasfiyeTipi='TS' ");
			strSql2.append("and t.islemTipi='ON' ");
			strSql2.append("and t.kayitDurumu='A' ");
			strSql2.append("and t.regNoOid =:regNoOid ");

			Query<?> query2 = session.createQuery(strSql2.toString());

			query2.setParameter("regNoOid", inSp.getAsString(BankruptConstants.REG_NO_OID));

			List resultList2 = query2.list();
			if (resultList2.size() > 0) {
				throw new KSPException(BankruptConstants.TS04_ErrorCode,
						"Sicile Ait Tasfiye Tipi ='TS',İşlem Tipi='ON'," +
								"Kayıt Durumu='A' tipinde kayıt olmaması gereklidir.");
			}

			/**
			 * TASFIYE tablosuna spectde belirtildiği kayıt eklenir.
			 */
			/* Başlangıçta Prototype pattern kullanılacagı varsayılmıştı. */

			Tasfiye tasfiyeClone = new Tasfiye();

			tasfiyeClone.setRegNoOid(inSp.getAsString(BankruptConstants.REG_NO_OID));
			tasfiyeClone.setAciklama(inSp.getAsString(BankruptConstants.ACIKLAMA));
			tasfiyeClone.setBildirenKurum(inSp.getAsString(BankruptConstants.BILDIREN));
			tasfiyeClone.setIslemTarihi(new MKKDateTime().getDateTime());
			tasfiyeClone.setIslemTipi(BankruptConstants.ISLEMTIPI_GR);
			tasfiyeClone.setKararNumarasi(inSp.getAsString(BankruptConstants.KARARNO));
			tasfiyeClone.setKararTarihi(MKKDateTimeUtil.parseMKKDateFormattedString(inSp.getAsString(BankruptConstants.KARARTARIHI)));
			tasfiyeClone.setKayitDurumu(BankruptConstants.KAYITDURUMU_A);

			String mbrUserCode = inSp.getAsString(BankruptConstants.UYEKODU);
			SP mbrUserSp = new SP();
			mbrUserSp.put("USER_CODE", mbrUserCode);
			mbrUserSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			mbrUserSp = ServiceExecuter.execute(mbrUserSp);
			tasfiyeClone.setMbrUserCodeOid(mbrUserSp.getAsString("USER_OID"));

			tasfiyeClone.setTasfiyeTipi(BankruptConstants.TASFIYETIPI_TS);
			tasfiyeClone.setRecordStatus(BankruptConstants.TASFIYE_RECORDSTATUS_A);

			// referans numarası üretiliyor
			long refNo = Long.parseLong(HibernateUtil.sequenceGenerator("SEQ_BANKRUPT_REF_NO"));

			tasfiyeClone.setRefNo(new BigDecimal(refNo));
			outSp.put(BankruptConstants.REF_NO, refNo);

			session.save(tasfiyeClone);
			session.flush();

			/**
			 * TS10AU'da yetkisi varsa direk onaylamak için TASFIYE_OID alanı
			 * sp'ye eklenir.
			 */
			outSp.put("TASFIYE_OID", tasfiyeClone.getObjid());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSp;

	}

}