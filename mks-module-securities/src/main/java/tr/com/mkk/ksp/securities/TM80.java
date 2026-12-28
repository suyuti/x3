package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BUTTON_CONTROL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCHANGE_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LEGAL_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OF_EXCHANGE_STATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;

import java.util.Arrays;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.SecOpState;

/**
 * TM80-Kıymet İşlem Durumu Tanımlama,Güncelleme ve Silme İşlemleri
 * 
 * @author yyilmaz
 */
@Component(name = MksComponent.Securities)
public class TM80 {

	/**
	 * <b>Servis adi: </b>SECURITIES_TM80_LOAD_SEC_OP_STATE_BY_ISIN <br>
	 * <b>Amac: </b> TM80'de seçilen isin a ait işlem durumu tanımlanmışsa
	 * sistemden değerleri ekrana getirir. <br>
	 * <b>Spect: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM80_LOAD_SEC_OP_STATE_BY_ISIN)
	public SP loadSP(SP spIn) throws KSPException {
		SP spOut = new SP();

		try {
			String isinMicOid = SecuritiesUtil.getIsinMicOid(spIn.getAsString(PARAM_KEY_ISIN), spIn.getAsString(PARAM_KEY_MIC));

			/**
			 * İlgili isinMicOid Sec_Op_States tablosunda varsa ekrana diğer değerler otomatik yansır 
			 * Dikkat edilecek husus o isinMicOid'ye ait kaydın op_stat='ON' ve record_status='A' olmalıdır.
			 */
			List<SecOpState> list = SecuritiesUtil.getSecOpStateList(Arrays.asList(KSPConstants.OP_STAT_ONAY), "", isinMicOid);
			if (!list.isEmpty()) {
				for (SecOpState secOpState : list) {
					spOut.put(PARAM_KEY_EXCHANGE_STATE   , secOpState.getExchangeState());
					spOut.put(PARAM_KEY_OF_EXCHANGE_STATE, secOpState.getOfExchangeState());
					spOut.put(PARAM_KEY_LEGAL_STATE      , secOpState.getLegalState());
					spOut.put(PARAM_KEY_OP_STAT          , secOpState.getOpStat());
					spOut.put(PARAM_KEY_BUTTON_CONTROL   , "DOLU");
				}
			}
			else
				spOut.put(PARAM_KEY_BUTTON_CONTROL, "BOS");
			
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM80_NEW_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM80 Kıymet İşlem Durumu ekranından girilen bilgileri
	 * Sec_Op_States tablosuna yazar <br>
	 * <b>Spect: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045846 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM80_NEW_SEC_OP_STATE)
	public SP createSP(SP inSp) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			String isinMicOid = SecuritiesUtil.getIsinMicOid(inSp.getAsString(PARAM_KEY_ISIN), inSp.getAsString(PARAM_KEY_MIC));

			// TM800
			List<SecOpState> secOpStateList = SecuritiesUtil.getSecOpStateList(Arrays.asList(KSPConstants.OP_STAT_GIRIS ,KSPConstants.OP_STAT_GUNCELLEME,KSPConstants.OP_STAT_SILME )
					, KSPConstants.ACTIVE
					, isinMicOid);
			
			if (!secOpStateList.isEmpty())
				throw new KSPException(ErrorConstants.TM800_errorCode, "İlgili kıymetin Giriş durumunda kaydı bulunmaktadır.");

			// TM806
			List<SecOpState> opStatList = SecuritiesUtil.getSecOpStateList(Arrays.asList(KSPConstants.OP_STAT_ONAY), KSPConstants.ACTIVE, isinMicOid);
			if (!opStatList.isEmpty())
				throw new KSPException(ErrorConstants.TM806_errorCode, "İlgili kıymet Kıymet İşlem Durum listesinde tanımlı olmamalıdır.");

			// Sec_Op_States tablosuna spectde belirtildiği kayıt eklenir.
			SecOpState sop = new SecOpState();
			sop.setOpStat(KSPConstants.OP_STAT_GIRIS);
			sop.setState(KSPConstants.OP_STAT_AKTIF);
			sop.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			sop.setIsinMicOid(isinMicOid);
			sop.setExchangeState(inSp.getAsString(PARAM_KEY_EXCHANGE_STATE));
			sop.setOfExchangeState(inSp.getAsString(PARAM_KEY_OF_EXCHANGE_STATE));
			sop.setLegalState(inSp.getAsString(PARAM_KEY_LEGAL_STATE));

			session.save(sop);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM80_DELETE_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM80 Kıymet İşlem Durumu ekranından silinen bilgileri
	 * Sec_Op_States tablosuna yazar <br>
	 * <b>Spect: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045848 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM80_DELETE_SEC_OP_STATE)
	public SP deleteSP(SP inSp) throws KSPException {
		SP outSp = new SP();
		try {
			Session session = HibernateUtil.getSession();
			
			String isinMicOid = SecuritiesUtil.getIsinMicOid(inSp.getAsString(PARAM_KEY_ISIN), inSp.getAsString(PARAM_KEY_MIC));

			// TM800
			List<SecOpState> secOpStateList = SecuritiesUtil.getSecOpStateList(Arrays.asList(KSPConstants.OP_STAT_GIRIS, KSPConstants.OP_STAT_GUNCELLEME, KSPConstants.OP_STAT_SILME), KSPConstants.ACTIVE, isinMicOid);
			if (!secOpStateList.isEmpty())
				throw new KSPException(ErrorConstants.TM800_errorCode, "İlgili kıymetin Giriş durumunda kaydı bulunmaktadır.");

			// TM801
			List<SecOpState> secOpStateList2 = SecuritiesUtil.getSecOpStateList(Arrays.asList(KSPConstants.OP_STAT_ONAY), KSPConstants.ACTIVE, isinMicOid);
			if (secOpStateList2.isEmpty())
				throw new KSPException(ErrorConstants.TM801_errorCode, "İlgili kıymet Kıymet İşlem Durum listesinde tanımlı olmalıdır. ");

			for (SecOpState currentSop : secOpStateList2) {
				// Making current record to passive
				currentSop.setState(KSPConstants.OP_STAT_PASIF);
				EntityUtil.saveOrUpdateEntity(currentSop);

				SecOpState sopNew = new SecOpState();
				sopNew.setOpStat(KSPConstants.OP_STAT_SILME_GIRIS);
				sopNew.setState(KSPConstants.OP_STAT_AKTIF);
				sopNew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				sopNew.setExchangeState(currentSop.getExchangeState());
				sopNew.setIsinMicOid(isinMicOid);
				sopNew.setLegalState(currentSop.getLegalState());
				sopNew.setOfExchangeState(currentSop.getOfExchangeState());
				EntityUtil.saveOrUpdateEntity(sopNew);
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return outSp;

	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM80_UPDATE_SEC_OP_STATE <br>
	 * <b>Amac: </b> TM80 Kıymet İşlem Durumu ekranından değiştirilen bilgileri
	 * Sec_Op_States tablosuna yazar <br>
	 * <b>Spect: </b>
	 * http://confluence.mkk.com.tr/pages/viewpage.action?pageId=11045847 <br>
	 * <b>Input: </b> SP <br>
	 * <b>Output: </b>SP
	 * 
	 * @param inSp girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM80_UPDATE_SEC_OP_STATE)
	public SP updateSP(SP inSp) throws KSPException {
		try {
			String isinMicOid = SecuritiesUtil.getIsinMicOid(inSp.getAsString(PARAM_KEY_ISIN), inSp.getAsString(PARAM_KEY_MIC));
			
			// TM800
			List<SecOpState> secOpStateList = SecuritiesUtil.getSecOpStateList(Arrays.asList(KSPConstants.OP_STAT_GUNCELLEME, KSPConstants.OP_STAT_SILME), KSPConstants.ACTIVE, isinMicOid);
			if (!secOpStateList.isEmpty())
				throw new KSPException(ErrorConstants.TM800_errorCode, "İlgili kıymetin Giriş durumunda kaydı bulunmaktadır.");

			// TM801
			List<SecOpState> secOpStateList2 = SecuritiesUtil.getSecOpStateList(Arrays.asList(KSPConstants.OP_STAT_ONAY), KSPConstants.ACTIVE, isinMicOid);
			if (secOpStateList2.isEmpty())
				throw new KSPException(ErrorConstants.TM801_errorCode, "İlgili kıymet Kıymet İşlem Durum listesinde tanımlı olmalıdır. ");

			// Güncelleme yapılacak kayıt için kontrol yapılıyor.
			SecOpState sop = secOpStateList2.get(0);
			if (StringUtils.equals(inSp.getAsString(PARAM_KEY_EXCHANGE_STATE), sop.getExchangeState() == null ? "" : sop.getExchangeState())
			        && StringUtils.equals(inSp.getAsString(PARAM_KEY_OF_EXCHANGE_STATE), sop.getOfExchangeState() == null ? "" : sop.getOfExchangeState())
			        && StringUtils.equals(inSp.getAsString(PARAM_KEY_LEGAL_STATE), sop.getLegalState() == null ? "" : sop.getLegalState())) {
				throw new KSPException(ErrorConstants.TM805_errorCode, "Borsa İşlem Durumu/Borsa Dışı İşlem Durumu/Hukuki Durum kriterlerinden en az biri değiştirilmelidir");
			}
			else {
				Session session = HibernateUtil.getSession();

				for (SecOpState currentSop : secOpStateList2) {
					// Making current record to passive
					currentSop.setState(KSPConstants.OP_STAT_PASIF);
					EntityUtil.saveOrUpdateEntity(currentSop);
				}

				SecOpState sopNew = new SecOpState();// yeni kayıt
				sopNew.setOpStat(KSPConstants.OP_STAT_GUNCELLEME);
				sopNew.setState(KSPConstants.OP_STAT_AKTIF);
				sopNew.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				sopNew.setExchangeState(inSp.getAsString(PARAM_KEY_EXCHANGE_STATE));
				sopNew.setIsinMicOid(isinMicOid);
				sopNew.setLegalState(inSp.getAsString(PARAM_KEY_LEGAL_STATE));
				sopNew.setOfExchangeState(inSp.getAsString(PARAM_KEY_OF_EXCHANGE_STATE));
				session.save(sopNew);
				session.flush();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}
}