package tr.com.mkk.ksp.generalassembly;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EVENT_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FROM_KAP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GEN_ASSL_DEFINITION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GEN_ASSL_PLACE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GEN_ASSL_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GEN_ASSL_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GEN_ASSL_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISSUER_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEQ_GNLA_BLKG_REFNO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SWIFT_PROCESS_REF_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PROCESS_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_PLACE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_DEFINITION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_GEN_ASSL_START_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_GEN_ASSL_START_TIME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_GEN_ASSL_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GROUP_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_IVR_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_GK_REF_NUM;
import static tr.com.mkk.ksp.common.intface.KSPConstants.HISSE_SENEDI_PIYASASI;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ONAY;
import static tr.com.mkk.ksp.common.intface.KSPConstants.GIRIS;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SENDER;
import static tr.com.mkk.ksp.common.intface.KSPConstants.MKK_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.STATUS_ACTIVE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.GENEL_KURUL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL;
import static tr.com.mkk.ksp.common.intface.KSPConstants.SECURITY_CLASS_CODE_VDK;
import static tr.com.mkk.ksp.common.intface.KSPConstants.ARACI_KURULUS;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.PURPOSE_APPROVE_GK_INFO;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.PURPOSE_MT564NEWM_MEET_GK;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.GK_OP_STAT_ON;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.FIELD_PLACE;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.FIELD_DEFINITION;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.FIELD_GEN_ASSL_START_TIME;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.FIELD_GEN_ASSL_START_DATE;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.FIELD_GK_TYPE;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.GUNCELLEME_ISLEMI;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.PURPOSE_MT564REPL_MEET_GK;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.UPDATE_ON_GK_INFO_ON_GUNCELLEME;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.UPDATE_ON_GK_INFO_AK;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.GK_INFO_STATUS_CANCEL;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.PURPOSE_MT564WITH_MEET_GK;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.IPTAL_ISLEMI;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.CANCEL_ON_GK_INFO_ON_IPTAL;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.GK_INFO_STATUS_APPROVE_DESC;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.GK_INFO_STATUS_CANCEL_DESC;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.FIELD_STATE;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.CANCEL_ON_GK_INFO_AK;
import static tr.com.mkk.ksp.generalassembly.internal.GKConstants.GK_LAST_CHANGE_TIME;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.H049_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants._0000_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.TM328_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.GK015_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.T089_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.GK001_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.GK010_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.TM131_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.GK004_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.Y305_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.GK009_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.GK042_errorCode;
import static tr.com.mkk.ksp.common.intface.ErrorConstants.GK045_errorCode;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.generalassembly.internal.GKUtil;
import tr.com.mkk.ksp.generalassembly.orm.GkInfo;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.GeneralAssembly)
public class GK10 {

	/**
	 * <b>Servis adi: </b>GK_INSERT_GK_INFO <br>
	 * <b>Amac: </b><br>
	 * GK_INFOS tablosuna Genel Kurul Bilgileri girişi yapılır.</br>
	 * <br>
	 * <b>Spect: </b>GK10 GENEL KURUL BİLGİLERİNİN İLETİLMESİ
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	
	 private static final String GK_TARIH_GUNCEL_OLMALI = "GK tarihi>Güncel tarih olmalıdır";
	 private static final String GENEL_KURUL_BLOKAJ_REFARANS = "Genel Kurul Blokaj Referans numarası tanımlı olmalıdır";
	 
	@MksService(serviceName = MksServiceEnum.GK_INSERT_GK_INFO)
	public SP insertGkInfo(SP spIn) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String msgType = spIn.getAsString(PARAM_KEY_TYPE);
			String msgFunction = spIn.getAsString(PARAM_KEY_PURPOSE);
			String msgIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String gkType = spIn.getAsString(PARAM_KEY_GEN_ASSL_TYPE);
			String issuerMbrId = spIn.getAsString(PARAM_KEY_ISSUER_MBR_ID);
			String isinCode = spIn.getAsString(PARAM_KEY_ISIN);
			String place = spIn.getAsString(PARAM_KEY_GEN_ASSL_PLACE);
			String definition = spIn.getAsString(PARAM_KEY_GEN_ASSL_DEFINITION);
			String kapEventId = spIn.getAsStringNotFound(PARAM_KEY_EVENT_ID);
			boolean isFromKap = spIn.existsAndNotBlank(PARAM_KEY_FROM_KAP);
			MKKDateTime sysdate = new MKKDateTime(true);
			MKKDateTime startDate = new MKKDateTime(spIn.getAsString(PARAM_KEY_GEN_ASSL_START_DATE));
			MKKDateTime startTime = new MKKDateTime(spIn.getAsString(PARAM_KEY_GEN_ASSL_START_TIME));
			String[] statusList = { ONAY };
			String userType = GKUtil.getDefinedUser(spIn.getAsString(PARAM_KEY_SENDER));
			SP spIsin = GKUtil.getIsin(isinCode, "");
			String detClassCode = spIsin.getAsString(PARAM_KEY_DET_CLASS_CODE);

			String issuerMbrOid = GKUtil.validateMember(userType, issuerMbrId, msgType, msgFunction, "", SENDER);


			if (spIsin.existsKey(PARAM_KEY_DET_CLASS_CODE))
					checkSecTypeCode(isinCode, detClassCode, HISSE_SENEDI_PIYASASI);
			
			if (!spIsin.existsKey(PARAM_KEY_ISIN_OID))
				throw new KSPException(H049_errorCode, "ISIN kodu tanımlı olmalıdır", new String[] { isinCode });


			if (GKUtil.hasGKInfo(startDate, spIsin.getAsString(PARAM_KEY_ISIN_OID), statusList, gkType))
				throw new KSPException(GK015_errorCode,
						"Aynı genel kurul tarih ve ISIN bilgilerine sahip daha önceden tanımlanmış 'ON-Onay' durumunda kayıt olmamalıdır.");

			if (!issuerMbrId.equals(MKK_CODE)) {
				String isinMember = spIsin.getAsString(PARAM_KEY_MBR_ID_OID);

				if (!isinMember.equals(issuerMbrOid))
					throw new KSPException(TM328_errorCode,
							"Mesajı ileten üye kodu MKK değil ise; Üye kodu ISIN'ın ihraçcısı olmalıdır.");
			}

			String isinOid = spIsin.getAsString(PARAM_KEY_ISIN_OID);

			if (!MKKDateTimeUtil.isAfterDate(startDate, sysdate))
				throw new KSPException(T089_errorCode, GK_TARIH_GUNCEL_OLMALI);

			GkInfo gkInfo = new GkInfo();
			gkInfo.setGkRefNum(GKUtil.getNewID(PARAM_KEY_SEQ_GNLA_BLKG_REFNO));
			gkInfo.setIssuerMbrOid(issuerMbrOid);
			gkInfo.setIsinOid(isinOid);
			gkInfo.setPlace(place);
			gkInfo.setGkDef(definition);
			gkInfo.setStartDate(startDate.toString());
			gkInfo.setStartTime(startTime.toString());
			gkInfo.setStatus(GIRIS);
			gkInfo.setRecordStatus(STATUS_ACTIVE);
			gkInfo.setMsgIdOid(msgIdOid);
			gkInfo.setGkType(gkType);
			gkInfo.setKapEventId(kapEventId);

			session.save(gkInfo);
			session.flush();

			SP privilage = new SP();

			if (!isFromKap) {
				privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
				privilage.put(PARAM_KEY_USER_CODE, CSSession.getSession().getSessionParameter(CS_SESSION_PARAM_KEY_CORE_USER_CODE).toString());
				privilage.put(PARAM_KEY_MBR_ID, spIn.get(PARAM_KEY_ISSUER_MBR_ID).toString());
				privilage.put(PARAM_KEY_MSG_TYPE, GENEL_KURUL);
				privilage.put(PARAM_KEY_MSG_PURPOSE, PURPOSE_APPROVE_GK_INFO);
				privilage = ServiceExecuter.execute(privilage);
			}

			SP notifSP = new SP(spIn);

			if (isFromKap || !privilage.isEmpty()) {
				try {
					SP spApprove = new SP(spIn);
					spApprove.put(PARAM_KEY_REFNO, gkInfo.getGkRefNum());
					spApprove.setServiceName(MksServiceEnum.GK_APPROVE_GK_INFO);
					spApprove.put(PARAM_KEY_MSG_FUNCTION_OID, GKUtil.getDefinedMsgFuncOid(GENEL_KURUL, PURPOSE_APPROVE_GK_INFO));
					spApprove.put(PARAM_KEY_PURPOSE, PURPOSE_APPROVE_GK_INFO);
					ServiceExecuter.execute(spApprove);
				}
				catch (Exception e) {
					MkkLogger.log(MkkLevel.INFO, "GK10 islevi, onaylanirken hata aldi.Onay yetkisi var.");
				}
			}

			if (spIn.existsKey(PARAM_KEY_GEN_ASSL_PLACE))
				spIn.put(PARAM_KEY_GEN_ASSL_PLACE, spIn.getAsString(PARAM_KEY_GEN_ASSL_PLACE));

			if (spIn.existsKey(PARAM_KEY_GEN_ASSL_DEFINITION))
				spIn.put(PARAM_KEY_GEN_ASSL_DEFINITION, spIn.getAsString(PARAM_KEY_GEN_ASSL_DEFINITION));

			GKUtil.makeNotification(_0000_errorCode, notifSP);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>GK_APPROVE_GK_INFO <br>
	 * <b>Amac: </b><br>
	 * Genel Kurul Bilgileri onay</br>
	 * <br>
	 * <b>Spect: </b>GK10 GENEL KURUL BİLGİLERİNİN İLETİLMESİ
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GK_APPROVE_GK_INFO)
	public SP approveGkInfo(SP spIn) throws KSPException {
		Session session = null;
		SP spOut = new SP();

		try {
			GkInfo gkInfo;
			String refNo = spIn.getAsString(PARAM_KEY_REFNO);
			boolean fromKap = spIn.existsAndNotBlank(PARAM_KEY_FROM_KAP);
			String isinCode = spIn.getAsString(PARAM_KEY_ISIN);

			session = HibernateUtil.getSession();

			Query<GkInfo> query = session.createQuery("select gkInfo from GkInfo gkInfo where gkInfo.gkRefNum = :gkRefNum");
			query.setParameter(QUERY_PARAM_GK_REF_NUM, new BigDecimal(refNo));
			List<GkInfo> list = query.list();
			
			if (!list.isEmpty())
				gkInfo = list.get(0);
			else
				throw new KSPException(TM131_errorCode, GENEL_KURUL_BLOKAJ_REFARANS);

			// Lock the object
			GKUtil.lockObject(gkInfo);
			Isin isin = GKUtil.getDefinedIsinByOid(gkInfo.getIsinOid());
			String detClassCode = isin.getDetClassCode();

			if (!gkInfo.getStatus().equals(GIRIS))
				throw new KSPException(GK001_errorCode, "Durum Kodu Giriş Olmalıdır!");

			
			checkSecTypeCode(isinCode, detClassCode, HISSE_SENEDI_PIYASASI);

			MKKDateTime sysdate = new MKKDateTime(true);
			MKKDateTime startDate = new MKKDateTime(gkInfo.getStartDate());
			MKKDateTime startTime = new MKKDateTime(gkInfo.getStartTime());
			String place = gkInfo.getPlace();
			String definition = gkInfo.getGkDef();

			String newPlace = spIn.getAsStringNotFound(PARAM_KEY_GEN_ASSL_PLACE);
			String newDefinition = spIn.getAsStringNotFound(PARAM_KEY_GEN_ASSL_DEFINITION);
			String newStartDate = spIn.getAsStringNotFound(PARAM_KEY_GEN_ASSL_START_DATE);
			String newStartTime = spIn.getAsStringNotFound(PARAM_KEY_GEN_ASSL_START_TIME);
			String isinOid = gkInfo.getIsinOid();

			if ((!newPlace.equals("") && !newPlace.equals(place)) || (!newDefinition.equals("") && !newDefinition.equals(definition))
					|| (!newStartDate.equals("") && !newStartDate.equals(startDate.toString()))
					|| (!newStartTime.equals("") && !newStartTime.equals(startTime.toString())))
				throw new KSPException(GK010_errorCode,
						"Dikkat. Genel Kurul Bilgilerinde değişiklik yapıldığından güncelleme yapıldıktan sonra onaylanabilir");

			if (!MKKDateTimeUtil.isAfterDate(startDate, sysdate))
				throw new KSPException(T089_errorCode, GK_TARIH_GUNCEL_OLMALI);

			// -------------------------------------------------------------------------------------------------------
			// GK_INFOS tablosunda aynı genel kurul tarihi ve isin için "ON"
			// statülü başka kayıt olmamalıdır.
			// -------------------------------------------------------------------------------------------------------
			String[] statusList = { ONAY };

			if (GKUtil.hasGKInfo(startDate, isinOid, statusList, gkInfo.getGkType()))
				throw new KSPException(GK015_errorCode,
						"Aynı genel kurul tarih ve ISIN bilgilerine sahip daha önceden tanımlanmış 'ON-Onay' durumunda kayıt olmamalıdır.");

			gkInfo.setStatus(ONAY);
			gkInfo.setRecordStatus(STATUS_ACTIVE);
			if (!fromKap)
				gkInfo.setSwiftRefNo(ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.GET_SWIFT_PROCESS_REF)).getAsString(PARAM_KEY_SWIFT_PROCESS_REF_NO));
			session.update(gkInfo);
			session.flush();

			if (spIn.existsKey(PARAM_KEY_GEN_ASSL_PLACE))
				spIn.put(PARAM_KEY_GEN_ASSL_PLACE, spIn.getAsString(PARAM_KEY_GEN_ASSL_PLACE));

			if (spIn.existsKey(PARAM_KEY_GEN_ASSL_DEFINITION))
				spIn.put(PARAM_KEY_GEN_ASSL_DEFINITION, spIn.getAsString(PARAM_KEY_GEN_ASSL_DEFINITION));

			spIn.putAll(prepareNotifParams(gkInfo.getIsinOid(), gkInfo.getIssuerMbrOid()));
			GKUtil.makeNotification(_0000_errorCode, spIn);
			if (!fromKap)
				GKUtil.createSwiftNotif(gkInfo, spIn, PURPOSE_MT564NEWM_MEET_GK);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>GK_UPDATE_GK_INFO <br>
	 * <b>Amac: </b><br>
	 * Genel Kurul Bilgileri onay</br>
	 * <br>
	 * <b>Spect: </b>GK10 GENEL KURUL BİLGİLERİNİN İLETİLMESİ
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GK_UPDATE_GK_INFO)
	public SP updateGkInfo(SP spIn) throws KSPException {
		Session session = null;

		try {
			GkInfo gkInfo;
			BigDecimal refNo = spIn.get(PARAM_KEY_REFNO).toBigDecimal();
			String msgIdOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			String userCode = spIn.getAsString(PARAM_KEY_USER_CODE);
			String isinCode = spIn.getAsString(PARAM_KEY_ISIN);

			String place = spIn.getAsString(PARAM_KEY_GEN_ASSL_PLACE);
			String gkType = spIn.getAsString(PARAM_KEY_GEN_ASSL_TYPE);
			String definition = spIn.getAsString(PARAM_KEY_GEN_ASSL_DEFINITION);
			MKKDateTime sysdate = new MKKDateTime(true);
			MKKDateTime sysTime = new MKKDateTime(new MKKDateTime(false).toTimeString().substring(0, 4) + "00");
			MKKDateTime startDate = new MKKDateTime(spIn.getAsString(PARAM_KEY_GEN_ASSL_START_DATE));
			MKKDateTime startTime = new MKKDateTime(spIn.getAsString(PARAM_KEY_GEN_ASSL_START_TIME));
			MKKDateTime gkLastChangeTime = new MKKDateTime(CacheUtil.getGeneralParamByKeyCode(GK_LAST_CHANGE_TIME, "").getKeyValue());

			session = HibernateUtil.getSession();

			Query<GkInfo> query = session.createQuery("select gkI from GkInfo gkI where gkI.gkRefNum = :gkRefNum");
			query.setParameter("gkRefNum", refNo);
			List<GkInfo> list = query.list();
			if (!list.isEmpty())
				gkInfo = list.get(0);
			else
				throw new KSPException(TM131_errorCode, GENEL_KURUL_BLOKAJ_REFARANS);
			// Lock the object
			GKUtil.lockObject(gkInfo);

			if (!(gkInfo.getStatus().equals(GIRIS) || gkInfo.getStatus().equals(ONAY)))
				throw new KSPException(GK004_errorCode, "Durum Kodu Giriş veya Onay Olmalıdır!");

			boolean anyChange = false;
			if (!StringUtils.equals(place, gkInfo.getPlace()))
				anyChange = true;
			if (!StringUtils.equals(definition, StringUtils.isBlank(gkInfo.getGkDef()) ? "" : gkInfo.getGkDef()))
				anyChange = true;
			if (!StringUtils.equals(startDate.toString(), gkInfo.getStartDate()))
				anyChange = true;
			if (!StringUtils.equals(startTime.toString(), gkInfo.getStartTime()))
				anyChange = true;
			if (!StringUtils.equals(gkType, gkInfo.getGkType()))
				anyChange = true;
			if (!anyChange)
				throw new KSPException(Y305_errorCode, "Herhangi bir değişiklik yapılmadı.");
			if (!MKKDateTimeUtil.isAfterDate(startDate, sysdate) && !MKKDateTimeUtil.isEqualsDate(startDate, new MKKDateTime(gkInfo.getStartDate()))) 
					throw new KSPException(T089_errorCode, GK_TARIH_GUNCEL_OLMALI);
		 
			if (!userCode.equals(MKK_CODE)) {
				MKKDateTime gkInfoStartDate = new MKKDateTime(gkInfo.getStartDate());
				if (MKKDateTimeUtil.isEqualsDate(sysdate, gkInfoStartDate)
						|| (MKKDateTimeUtil.isEqualsDate(sysdate, MKKDateTimeUtil.addDays(gkInfoStartDate, -1)) && MKKDateTimeUtil.isAfterTime(sysTime, gkLastChangeTime)))
					throw new KSPException(GK042_errorCode,
							"İşlem yapılmaya çalışılan  kaydın Güncelleme/İptal işlemi yapılabilme süresi dolmuştur ");
			}

			if (MKKDateTimeUtil.isAfterDate(sysdate, startDate) && !gkInfo.getPlace().equals(place))
				throw new KSPException(GK009_errorCode, "Genel Kurul Yeri Değiştirilemez.");

			if (MKKDateTimeUtil.isEqualsDate(sysdate, startDate) && MKKDateTimeUtil.isAfterTime(sysTime, startTime) && !gkInfo.getPlace().equals(place))
				throw new KSPException(GK009_errorCode, "Genel Kurul Yeri Değiştirilemez.");

			String oldOpStat = gkInfo.getStatus();
			if (!StringUtils.equals(place, gkInfo.getPlace())) {
				spIn.put(PARAM_KEY_OLD_PLACE, gkInfo.getPlace());
				if (StringUtils.equals(GK_OP_STAT_ON, oldOpStat))
					GKUtil.setGkInfoLog(gkInfo.getPlace(), place, FIELD_PLACE, msgIdOid, gkInfo);
			}
			if (!StringUtils.equals(definition, StringUtils.isBlank(gkInfo.getGkDef()) ? "" : gkInfo.getGkDef())) {
				spIn.put(PARAM_KEY_OLD_DEFINITION, gkInfo.getGkDef());
				if (StringUtils.equals(GK_OP_STAT_ON, oldOpStat))
					GKUtil.setGkInfoLog(gkInfo.getGkDef(), definition, FIELD_DEFINITION, msgIdOid, gkInfo);
			}
			Date startDateTime = MKKDateTimeUtil.parseMKKDateTimeFormattedString(gkInfo.getStartDate() + gkInfo.getStartTime());
			if (!StringUtils.equals(startDate.toString(), gkInfo.getStartDate())) {
				spIn.put(PARAM_KEY_OLD_GEN_ASSL_START_DATE, MKKDateTimeUtil.formatAsDateSlash(startDateTime));
				if (StringUtils.equals(GK_OP_STAT_ON, oldOpStat))
					GKUtil.setGkInfoLog(MKKDateTimeUtil.formatAsDateSlash(startDateTime), startDate.toDateString("/"),
							FIELD_GEN_ASSL_START_DATE, msgIdOid, gkInfo);
			}
			if (!StringUtils.equals(startTime.toString(), gkInfo.getStartTime())) {
				spIn.put(PARAM_KEY_OLD_GEN_ASSL_START_TIME, MKKDateTimeUtil.formatAsTimeColon(startDateTime));
				if (StringUtils.equals(GK_OP_STAT_ON, oldOpStat))
					GKUtil.setGkInfoLog(MKKDateTimeUtil.formatAsTimeColon(startDateTime), startTime.toTimeString(":"), FIELD_GEN_ASSL_START_TIME,
							msgIdOid, gkInfo);
			}
			if (!StringUtils.equals(gkType, gkInfo.getGkType())) {
				spIn.put(PARAM_KEY_OLD_GEN_ASSL_TYPE, gkInfo.getGkType());
				if (StringUtils.equals(GK_OP_STAT_ON, oldOpStat))
					GKUtil.setGkInfoLog(gkInfo.getGkType(), gkType, FIELD_GK_TYPE, msgIdOid, gkInfo);
			}

			spIn.put(PARAM_KEY_PROCESS_TYPE, GUNCELLEME_ISLEMI);
			Isin isin = GKUtil.getDefinedIsinByOid(gkInfo.getIsinOid());
			spIn.put(PARAM_KEY_ISIN_DEF, isin.getIsinDesc());
			String detClassCode = isin.getDetClassCode();

			checkSecTypeCode(isinCode, detClassCode, HISSE_SENEDI_PIYASASI);

			gkInfo.setPlace(place);
			gkInfo.setGkType(gkType);
			gkInfo.setGkDef(definition);
			gkInfo.setStartDate(startDate.toString());
			gkInfo.setStartTime(startTime.toString());
			gkInfo.setRecordStatus(STATUS_ACTIVE);

			session.update(gkInfo);
			session.flush();

			String genAsslPlaceBak = null;
			String genAsslDefinitonBak = null;

			if (spIn.existsKey(PARAM_KEY_GEN_ASSL_PLACE)) {
				genAsslPlaceBak = spIn.getAsString(PARAM_KEY_GEN_ASSL_PLACE);
				spIn.put(PARAM_KEY_GEN_ASSL_PLACE, spIn.getAsString(PARAM_KEY_GEN_ASSL_PLACE));
			}

			if (spIn.existsKey(PARAM_KEY_GEN_ASSL_DEFINITION)) {
				genAsslDefinitonBak = spIn.getAsString(PARAM_KEY_GEN_ASSL_DEFINITION);
				spIn.put(PARAM_KEY_GEN_ASSL_DEFINITION, spIn.getAsString(PARAM_KEY_GEN_ASSL_DEFINITION));
			}

			spIn.putAll(prepareNotifParams(gkInfo.getIsinOid(), gkInfo.getIssuerMbrOid()));

			GKUtil.makeNotification(_0000_errorCode, spIn);

			SP spAraciKurum = GKUtil.callAccountGetMembersByTypeAndClass(ARACI_KURULUS);
			String mbrId;

			if (null != oldOpStat && GK_OP_STAT_ON.equals(oldOpStat)) {
				GKUtil.createSwiftNotif(gkInfo, spIn, PURPOSE_MT564REPL_MEET_GK);
				spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
				spIn.remove(PARAM_KEY_PURPOSE);
				spIn.put(PARAM_KEY_PURPOSE, UPDATE_ON_GK_INFO_ON_GUNCELLEME);
				GKUtil.makeNotification(_0000_errorCode, spIn);

				spIn.put(PARAM_KEY_GEN_ASSL_START_DATE, startDate.toDateString("/"));
				spIn.put(PARAM_KEY_GEN_ASSL_START_TIME, startTime.toTimeString(":"));
				spIn.put(PARAM_KEY_GEN_ASSL_PLACE, genAsslPlaceBak);
				spIn.put(PARAM_KEY_GEN_ASSL_DEFINITION, genAsslDefinitonBak);

				for (int j = 0; j < spAraciKurum.getSize(PARAM_KEY_LIST); j++) {
					mbrId = spAraciKurum.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_MBR_ID);
					spIn.put(PARAM_KEY_MBR_ID, mbrId);
					spIn.remove(PARAM_KEY_MSG_FUNCTION_OID);
					spIn.remove(PARAM_KEY_PURPOSE);
					spIn.put(PARAM_KEY_PURPOSE, UPDATE_ON_GK_INFO_AK);

					GKUtil.makeNotification(_0000_errorCode, spIn);
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * Genel Kurul İptal işlemleri
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.GK_CANCEL_GK_INFO)
	public SP cancelGkInfo(SP spIn) throws KSPException {
		Session session = null;
		String gkInfoOid = null;

		try {
			BigDecimal refNo = spIn.get(PARAM_KEY_REFNO).toBigDecimal();
			String userCode = spIn.getAsString(PARAM_KEY_USER_CODE);
			GkInfo gkInfo;
			String messageOid = spIn.getAsString(PARAM_KEY_MESSAGE_OID);
			boolean fromKap = spIn.existsAndNotBlank(PARAM_KEY_FROM_KAP);
			MKKDateTime sysdate = new MKKDateTime(true);
			MKKDateTime sysTime = new MKKDateTime(new MKKDateTime(false).toTimeString().substring(0, 4) + "00");
			MKKDateTime gkLastChangeTime = new MKKDateTime(CacheUtil.getGeneralParamByKeyCode(GK_LAST_CHANGE_TIME, "").getKeyValue());
			MKKDateTime startDate = new MKKDateTime(spIn.getAsString(PARAM_KEY_GEN_ASSL_START_DATE));
			MKKDateTime startTime = new MKKDateTime(spIn.getAsString(PARAM_KEY_GEN_ASSL_START_TIME));

			session = HibernateUtil.getSession();

			Query<GkInfo> query = session.createQuery("select gkInfo from GkInfo gkInfo where gkInfo.gkRefNum = :gkRefNum");
			query.setParameter("gkRefNum", refNo);
			List<GkInfo> list = query.list();
			if (!list.isEmpty()) {
				gkInfo = list.get(0);
				gkInfoOid = gkInfo.getObjid();
			}
			else {
				throw new KSPException(TM131_errorCode, GENEL_KURUL_BLOKAJ_REFARANS);
			}

			if (!userCode.equals(MKK_CODE)) {
				MKKDateTime gkInfoStartDate = new MKKDateTime(gkInfo.getStartDate());
				if (MKKDateTimeUtil.isEqualsDate(sysdate, gkInfoStartDate)
						|| (MKKDateTimeUtil.isEqualsDate(sysdate, MKKDateTimeUtil.addDays(gkInfoStartDate, -1)) && MKKDateTimeUtil.isAfterTime(sysTime, gkLastChangeTime)))
					throw new KSPException(GK042_errorCode,
							"İşlem yapılmaya çalışılan  kaydın Güncelleme/İptal işlemi yapılabilme süresi dolmuştur ");
			}

			String oldOpStat = gkInfo.getStatus();

			gkInfo = session.get(GkInfo.class, gkInfoOid, LockOptions.UPGRADE.setTimeOut(LockOptions.NO_WAIT));
		 
			// Lock the object
			GKUtil.lockObject(gkInfo);

			if (!(gkInfo.getStatus().equals(GIRIS) || gkInfo.getStatus().equals(ONAY)))
				throw new KSPException(GK004_errorCode, "Durum kodu GR-Giriş veya ON-Onay olmalıdır!");

			gkInfo.setStatus(GK_INFO_STATUS_CANCEL);
			session.update(gkInfo);
			session.flush();

			String genAsslPlaceBak = null;
			String genAsslDefinitonBak = null;

			if (spIn.existsKey(PARAM_KEY_GEN_ASSL_PLACE)) {
				genAsslPlaceBak = spIn.getAsString(PARAM_KEY_GEN_ASSL_PLACE);
				spIn.put(PARAM_KEY_GEN_ASSL_PLACE, spIn.getAsString(PARAM_KEY_GEN_ASSL_PLACE));
			}

			if (spIn.existsKey(PARAM_KEY_GEN_ASSL_DEFINITION)) {
				genAsslDefinitonBak = spIn.getAsString(PARAM_KEY_GEN_ASSL_DEFINITION);
				spIn.put(PARAM_KEY_GEN_ASSL_DEFINITION, spIn.getAsString(PARAM_KEY_GEN_ASSL_DEFINITION));
			}

			spIn.putAll(prepareNotifParams(gkInfo.getIsinOid(), gkInfo.getIssuerMbrOid()));

			GKUtil.makeNotification(_0000_errorCode, spIn);

			// Tüm aracı kurumları çek
			if (GK_OP_STAT_ON.equals(oldOpStat)) {
				if (!fromKap)
					GKUtil.createSwiftNotif(gkInfo, spIn, PURPOSE_MT564WITH_MEET_GK);
				SP spAraciKurum = GKUtil.callAccountGetMembersByTypeAndClass(ARACI_KURULUS);
				String mbrId;
				spIn.put(PARAM_KEY_PROCESS_TYPE, IPTAL_ISLEMI);

				spIn.put(PARAM_KEY_PURPOSE, CANCEL_ON_GK_INFO_ON_IPTAL);
				GKUtil.makeNotification(_0000_errorCode, spIn);

				GKUtil.setGkInfoLog(GK_INFO_STATUS_APPROVE_DESC, GK_INFO_STATUS_CANCEL_DESC, FIELD_STATE,
						messageOid, gkInfo);

				spIn.put(PARAM_KEY_GEN_ASSL_START_DATE, startDate.toDateString("/"));
				spIn.put(PARAM_KEY_GEN_ASSL_START_TIME, startTime.toTimeString(":"));
				// her bir aracı kurum için bildirim yap
				spIn.put(PARAM_KEY_GEN_ASSL_PLACE, genAsslPlaceBak);
				spIn.put(PARAM_KEY_GEN_ASSL_DEFINITION, genAsslDefinitonBak);

				for (int j = 0; j < spAraciKurum.getSize(PARAM_KEY_LIST); j++) {
					mbrId = spAraciKurum.getAsString(PARAM_KEY_LIST, j, PARAM_KEY_MBR_ID);
					spIn.put(PARAM_KEY_MBR_ID, mbrId);
					spIn.put(PARAM_KEY_PURPOSE, CANCEL_ON_GK_INFO_AK);
					spIn.put(PARAM_KEY_TYPE, GENEL_KURUL);
					spIn.put(PARAM_KEY_OLD_OP_STAT, oldOpStat);
					spIn.put(PARAM_KEY_OP_STAT, GK_INFO_STATUS_CANCEL);
					GKUtil.makeNotification(_0000_errorCode, spIn);
				}

			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	private static SP prepareNotifParams(String isinOid, String mbrIdOid) throws KSPException {
		SP spOut = new SP();
		SP isinSP;
		try {
			isinSP = GKUtil.getIsin("", isinOid);
			SP isinMicSP = new SP();
			isinMicSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinMicSP.put(PARAM_KEY_ISIN, isinSP.getAsString(PARAM_KEY_ISIN));
			isinMicSP = ServiceExecuter.execute(isinMicSP);
			SP groupCodeSP = GKUtil.getGroupCode(isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_GROUP_CODE));
			SP mbrSP = GKUtil.getMember("", mbrIdOid);

			spOut.put(PARAM_KEY_ISIN_IVR_CODE, isinSP.existsKey(PARAM_KEY_IVR_CODE) ? isinSP.getAsString(PARAM_KEY_IVR_CODE) : "");
			spOut.put(PARAM_KEY_EXCH_CODE, isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_EXCH_CODE));
			spOut.put(PARAM_KEY_GROUP_CODE, isinMicSP.getAsString(PARAM_KEY_ISIN_MIC, 0, PARAM_KEY_GROUP_CODE));
			spOut.put(PARAM_KEY_GROUP_DESC, groupCodeSP.getAsString(PARAM_KEY_DESC));
			spOut.put(PARAM_KEY_MBR_TITLE, mbrSP.getAsString(PARAM_KEY_MBR_TITLE));
			spOut.put(PARAM_KEY_MBR_IVR_CODE, mbrSP.getAsString(PARAM_KEY_MBR_IVR_CODE));
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		return spOut;
	}
	
	private static String checkSecTypeCode(String isin, String detClassCode, String xMarket) throws KSPException {
		SP spOut = new SP();
		String secClassCode = "";
		
		try {
			spOut.put(PARAM_KEY_ISIN, isin);
			spOut.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			spOut =	ServiceExecuter.execute(spOut);
			
			secClassCode = spOut.getAsString(PARAM_KEY_SEC_CLASS_CODE);
			
			if (!StringUtils.equals(xMarket, detClassCode) && !(secClassCode.equals(SECURITY_CLASS_CODE_OZEL_SEKTOR_TAHVIL) || secClassCode.equals(SECURITY_CLASS_CODE_VDK)))
				throw new KSPException(GK045_errorCode);
		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		
		return secClassCode;
		
	}
}