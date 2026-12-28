package tr.com.mkk.ksp.erec;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CP_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GMS_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_FIELD_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ODEME_BILGILERI_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROJE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ITFA_ENTRY_OBJECT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_APP_CAN_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID_LIST;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.erec.internal.ErecConstants;
import tr.com.mkk.ksp.erec.internal.ErecUtil;
import tr.com.mkk.ksp.erec.internal.GmsParamMappingUtil;
import tr.com.mkk.ksp.erec.orm.GmsCouponDesc;
import tr.com.mkk.ksp.erec.orm.GmsDesc;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.TaksitliItfa;
import tr.com.mkk.ksp.securities.orm.TaksitliItfaEntries;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author scelik
 *
 */

@Component(name = MksComponent.Erec)
public class GS16 {


	public static SP processApprove(SP spin) throws KSPException {

		Session session = null;
		SP spout = new SP();
		String messageIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);

		try {
			session = HibernateUtil.getSession();

			String projectCode = spin.getAsString(PARAM_KEY_PROJE_KODU);
			String isinCode = spin.getAsString(PARAM_KEY_ISIN);
			String opType = spin.getAsString(PARAM_KEY_OP_TYPE);

			if (opType.equals("Tanım")) {
				String[] opStatList = new String[] { ErecConstants.OP_STAT_GIRIS_ONAY, ErecConstants.OP_STAT_GIRIS };
				GmsDesc gms = ErecUtil.getGMSIsinDetails(projectCode, isinCode, opStatList, ErecConstants.OP_TYPE_AKTIF);
				if (gms == null)
					throw new KSPException(ErrorConstants.GS016_errorCode, "GMS_DESC listelerinde ISIN kodu için  durum kodu GR olan kayıt olmalıdır.");
			}
			else if (opType.equals("Düzeltme")) {
				String[] opStatList = new String[] { ErecConstants.OP_STAT_GUNCELLEME };
				GmsDesc gms = ErecUtil.getGMSIsinDetails(projectCode, isinCode, opStatList, ErecConstants.OP_TYPE_AKTIF);
				if (gms == null)
					throw new KSPException(ErrorConstants.GS014_errorCode, "GMS_DESC listelerinde ISIN kodu için  durum kodu GN olan kayıt olmalıdır.");
			}

			IsinsMic im = ErecUtil.getDefinedObj(isinCode, "");
			GmsDesc gmsDesc = session.get(GmsDesc.class, spin.getAsString(PARAM_KEY_GMS_OBJID));

			if (opType.equals("Düzeltme")) {
				String[] opStatList = new String[] { ErecConstants.OP_STAT_GIRIS_ONAY };
				GmsDesc oldGmsDesc = ErecUtil.getGMSIsinDetails(projectCode, isinCode, opStatList, ErecConstants.OP_TYPE_AKTIF);

				ErecUtil.updateGmsDesc(oldGmsDesc.getObjid(), ErecConstants.OP_TYPE_PASIF);

				logGMSDesc(oldGmsDesc, gmsDesc, messageIdOid, im.getObjid());
			}

			if (opType.equals("Tanım"))
				logGMSDesc(null, gmsDesc, messageIdOid, im.getObjid());

			ErecUtil.updateGmsDesc(gmsDesc.getObjid(), ErecConstants.OP_STAT_GIRIS_ONAY, messageIdOid);

			approveOdemeBilgileri(session, spin, messageIdOid);
			approveTaksitliItfaBilgileri(session, spin, messageIdOid);

			ErecUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spout;
	}

	public static SP processCancel(SP spin) throws KSPException {
		SP spout = new SP();
		String messageIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);

		try {
			ErecUtil.updateGmsDesc(spin.getAsString(PARAM_KEY_GMS_OBJID), ErecConstants.OP_STAT_GIRIS_IPTAL, ErecConstants.OP_TYPE_PASIF, messageIdOid);
			cancelOdemeBilgileri(spin, messageIdOid);
			cancelTaksitliItfaBilgileri(spin, messageIdOid);

			ErecUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, "", false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spout;
	}

	private static void approveOdemeBilgileri(Session session, SP spIn, String messageIdOid) throws KSPException, DaoException {

		String opType = spIn.getAsString("OP_TYPE");
		List<String> objidList = new ArrayList<>();
		List<String> oldObjidList = new ArrayList<>();
		for (int i = 0; i < spIn.getSize(PARAM_KEY_ODEME_BILGILERI_LIST); i++) {
			String objid = spIn.getAsString(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_CP_OBJID);
			objidList.add(objid);
			GmsCouponDesc gmsCouponDesc = session.get(GmsCouponDesc.class, objid);

			if (opType.equals("Düzeltme") && null != gmsCouponDesc.getGmsCouponDescOid()) {
				oldObjidList.add(gmsCouponDesc.getObjid());
			}
		}
		ErecUtil.updateGmsCouponDesc(objidList, ErecConstants.OP_STAT_GIRIS_ONAY, ErecConstants.OP_TYPE_AKTIF, messageIdOid);
		ErecUtil.updateGmsCouponDescOpType(oldObjidList, ErecConstants.OP_TYPE_PASIF);

	}

	private static void cancelOdemeBilgileri(SP spIn, String messageIdOid) throws KSPException, DaoException {
		List<String> objidList = new ArrayList<>();
		for (int i = 0; i < spIn.getSize(PARAM_KEY_ODEME_BILGILERI_LIST); i++) {
			objidList.add(spIn.getAsString(PARAM_KEY_ODEME_BILGILERI_LIST, i, PARAM_KEY_CP_OBJID));
		}
		ErecUtil.updateGmsCouponDesc(objidList, ErecConstants.OP_STAT_GIRIS_IPTAL, ErecConstants.OP_TYPE_PASIF, messageIdOid);
	}

	private static void approveTaksitliItfaBilgileri(Session session, SP spIn, String messageIdOid) throws KSPException, DaoException {

		String opType = spIn.getAsString(PARAM_KEY_OP_TYPE);

		SP serviceSP = new SP();
		for (int i = 0; i < spIn.getSize(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST); i++) {
			String objid = spIn.getAsString(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, i, PARAM_KEY_CP_OBJID);
			TaksitliItfaEntries taksitliItfaEntry = session.get(TaksitliItfaEntries.class, objid);

			serviceSP.putObject(PARAM_KEY_TAKSITLI_ITFA_ENTRY_OBJECT, taksitliItfaEntry);
			serviceSP.put(PARAM_KEY_MESSAGE_OID, messageIdOid);
			serviceSP.setServiceName(MksServiceEnum.GS16_SAVE_TAKSITLI_ITFA_AND_UPDATE_ENTRIES);
			ServiceExecuter.execute(serviceSP);

			if (opType.equals("Düzeltme") && null != taksitliItfaEntry.getTaksitliItfaOid()) {
				TaksitliItfa oldTaksitliItfa = session.get(TaksitliItfa.class, taksitliItfaEntry.getTaksitliItfaOid());
				deleteTaksitliItfa(oldTaksitliItfa.getObjid());
			}
		}
	}

	@MksService(serviceName = MksServiceEnum.GS16_SAVE_TAKSITLI_ITFA_AND_UPDATE_ENTRIES)
	public SP saveTaksitliItfaAndUpdateTaksitliItfaEntry(SP spIn) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			TaksitliItfa taksitliItfa = new TaksitliItfa();
			TaksitliItfaEntries taksitliItfaEntries = (TaksitliItfaEntries) spIn.getAsObject(PARAM_KEY_TAKSITLI_ITFA_ENTRY_OBJECT);

			taksitliItfa.setIsinOid(taksitliItfaEntries.getIsinOid());
			taksitliItfa.setOdemeTarihi(taksitliItfaEntries.getOdemeTarihi());
			taksitliItfa.setOdemeOrani(taksitliItfaEntries.getOdemeOrani());
			taksitliItfa.setOdemeDovizKuru(taksitliItfaEntries.getOdemeDovizKuru());
			taksitliItfa.setOdemeMiktari(taksitliItfaEntries.getOdemeMiktari());
			session.save(taksitliItfa);
			session.flush();

			List<String> objidList = new ArrayList<>();
			objidList.add(spIn.getAsString(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, 0, PARAM_KEY_CP_OBJID));
			updateTaksitliItfaEntries(objidList, spIn.getAsString(PARAM_KEY_MESSAGE_OID), ErecConstants.OP_STAT_GIRIS_ONAY);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	private static void cancelTaksitliItfaBilgileri(SP spIn, String messageIdOid) throws KSPException, DaoException {
		List<String> objidList = new ArrayList<>();
		for (int i = 0; i < spIn.getSize(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST); i++) {
			objidList.add(spIn.getAsString(PARAM_KEY_TAKSITLI_ODEME_BILGILERI_LIST, i, PARAM_KEY_CP_OBJID));
		}
		updateTaksitliItfaEntries(objidList, messageIdOid, ErecConstants.OP_STAT_GIRIS_IPTAL);
	}

	public static void logGMSDesc(GmsDesc oldGmsDesc, GmsDesc newGmsDesc, String msgIdOid, String isinMicOid) throws KSPException {
		SP tempSP = new SP();
		tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		tempSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
		tempSP.setServiceName(MksServiceEnum.CREATE_GMS_OPERATION_LOG);
		try {
			if (oldGmsDesc != null) {
				if (oldGmsDesc.getAciklama() != null && newGmsDesc.getAciklama() != null && oldGmsDesc.getAciklama().compareTo(newGmsDesc.getAciklama()) != 0) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_ACIKLAMA);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldGmsDesc.getAciklama());
					tempSP.put(PARAM_KEY_NEW_VALUE, newGmsDesc.getAciklama());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldGmsDesc.getBorsaIslemSirasi(), newGmsDesc.getBorsaIslemSirasi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_BORSA_ISLEM_SIRASI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldGmsDesc.getBorsaIslemSirasi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newGmsDesc.getBorsaIslemSirasi());
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldGmsDesc.getKiymetNevi(), newGmsDesc.getKiymetNevi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_KIYMET_NEVI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldGmsDesc.getKiymetNevi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newGmsDesc.getKiymetNevi());
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getSatisVaadiSuresi() != null && newGmsDesc.getSatisVaadiSuresi() != null && oldGmsDesc.getIfaKuru().compareTo(newGmsDesc.getIfaKuru()) != 0) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_SATIS_VAADI_SURESI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldGmsDesc.getSatisVaadiSuresi() != null ? oldGmsDesc.getSatisVaadiSuresi().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newGmsDesc.getSatisVaadiSuresi() != null ? newGmsDesc.getSatisVaadiSuresi().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getIfaKuru() != null && newGmsDesc.getIfaKuru() != null && oldGmsDesc.getIfaKuru().compareTo(newGmsDesc.getIfaKuru()) != 0) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_IFA_KURU);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldGmsDesc.getIfaKuru() != null ? oldGmsDesc.getIfaKuru().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newGmsDesc.getIfaKuru() != null ? newGmsDesc.getIfaKuru().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getAsliEdimBaslangicTarihi() != null && newGmsDesc.getAsliEdimBaslangicTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getAsliEdimBaslangicTarihi(), newGmsDesc.getAsliEdimBaslangicTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_ASLI_EDIM_BASLANGIC_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getAsliEdimBaslangicTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getAsliEdimBaslangicTarihi()));
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getAsliEdimBitisTarihi() != null && newGmsDesc.getAsliEdimBitisTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getAsliEdimBitisTarihi(), newGmsDesc.getAsliEdimBitisTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_ASLI_EDIM_BITIS_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getAsliEdimBitisTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getAsliEdimBitisTarihi()));
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getAsliEdimIfaBaslangicTarihi() != null && newGmsDesc.getAsliEdimIfaBaslangicTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getAsliEdimIfaBaslangicTarihi(), newGmsDesc.getAsliEdimIfaBaslangicTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_ASLI_EDIM_IFA_BASLANGIC_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getAsliEdimIfaBaslangicTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getAsliEdimIfaBaslangicTarihi()));
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getAsliEdimIfaBitisTarihi() != null && newGmsDesc.getAsliEdimIfaBitisTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getAsliEdimIfaBitisTarihi(), newGmsDesc.getAsliEdimIfaBitisTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_ASLI_EDIM_IFA_BITIS_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getAsliEdimIfaBitisTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getAsliEdimIfaBitisTarihi()));
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getAsliEdimVazgecmeTarihi() != null && newGmsDesc.getAsliEdimVazgecmeTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getAsliEdimVazgecmeTarihi(), newGmsDesc.getAsliEdimVazgecmeTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_ASLI_EDIM_VAZGECME_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getAsliEdimVazgecmeTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getAsliEdimVazgecmeTarihi()));
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getKurulKararToplantiTarihi() != null && newGmsDesc.getKurulKararToplantiTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getKurulKararToplantiTarihi(), newGmsDesc.getKurulKararToplantiTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_KURUL_KARAR_TOPLANTI_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getKurulKararToplantiTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getKurulKararToplantiTarihi()));
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getTaliEdimIfaBaslangicTarihi() != null && newGmsDesc.getTaliEdimIfaBaslangicTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getTaliEdimIfaBaslangicTarihi(), newGmsDesc.getTaliEdimIfaBaslangicTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_TALI_EDIM_IFA_BASLANGIC_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getTaliEdimIfaBaslangicTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getTaliEdimIfaBaslangicTarihi()));
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getTaliEdimIfaBitisTarihi() != null && newGmsDesc.getTaliEdimIfaBitisTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getTaliEdimIfaBitisTarihi(), newGmsDesc.getTaliEdimIfaBitisTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_TALI_EDIM_IFA_BITIS_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getTaliEdimIfaBitisTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getTaliEdimIfaBitisTarihi()));
					ServiceExecuter.execute(tempSP);
				}
				if (oldGmsDesc.getTaliEdimOdemeTarihi() != null && newGmsDesc.getTaliEdimOdemeTarihi() != null
				        && !MKKDateTimeUtil.compareTwoDatesWithoutTime(oldGmsDesc.getTaliEdimOdemeTarihi(), newGmsDesc.getTaliEdimOdemeTarihi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_TALI_EDIM_ODEME_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldGmsDesc.getTaliEdimOdemeTarihi()));
					tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newGmsDesc.getTaliEdimOdemeTarihi()));
					ServiceExecuter.execute(tempSP);
				}
			}
			else {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, GmsParamMappingUtil.FIELD_RECORD_STATUS);
				tempSP.put(PARAM_KEY_OLD_VALUE, "");
				tempSP.put(PARAM_KEY_NEW_VALUE, "TANIMLANDI");
				ServiceExecuter.execute(tempSP);
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	private static void deleteTaksitliItfa(String objid) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update TaksitliItfa ti set ti.recordStatus = 'D' where ti.objid =:objid)");
		updateQuery.setParameter(QUERY_PARAM_OBJID, objid);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("deleteTaksitliItfa [ %s ] >> %d record(s) deleted", objid, updatedRecordCount));
	}

	private static void updateTaksitliItfaEntries(List<String> objidList, String appCanMsgIdOid, String opStat) throws DaoException {
		Session session = HibernateUtil.getSession();

		Query<?> updateQuery = session.createQuery("update TaksitliItfaEntries tie set tie.appCanMsgIdOid = :appCanMsgIdOid, tie.opStat = :opStat where tie.objid in (:objidList)");

		updateQuery.setParameter(QUERY_PARAM_APP_CAN_MSG_ID_OID, appCanMsgIdOid);
		updateQuery.setParameter(QUERY_PARAM_OP_STAT, opStat);
		updateQuery.setParameterList(QUERY_PARAM_OBJID_LIST, objidList);

		int updatedRecordCount = updateQuery.executeUpdate();
		MkkLogger.log(MkkLevel.INFO, String.format("updateTaksitliItfaEntries [ %s ] >> %d record(s) update", "", updatedRecordCount));
	}

}