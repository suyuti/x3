package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IHRACCI_UYE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LOG_FIELD_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NAKAVT_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TANIM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VADE_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VARANT_OBJID;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.VarantDesc;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class TM28 {

	/**
	 * <b>Servis adi: </b>SECURITIES_TM28_PROCESS_APPROVE_VARANT <br>
	 * <b>Amac: </b>Varant Özellik Bilgileri giriş ve güncellemelerini onaylar
	 * <br>
	 * <b>Spec: </b>TM28 (https://confluence.mkk.com.tr/x/TAKQ) <br>
	 * <b>Input: </b>SENDER, PURPOSE, TYPE, SENDER_MEMBER, MESSAGE_OID,
	 * VARANT_OBJID <br>
	 * <b>Output:-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM28_PROCESS_APPROVE_VARANT)
	public SP processApproveVarant(SP spin) throws KSPException {
		
		String userCode     = spin.getAsString(PARAM_KEY_SENDER);
		String msgFunction  = spin.getAsString(PARAM_KEY_PURPOSE);
		String msgType      = spin.getAsString(PARAM_KEY_TYPE);
		String senderMember = spin.getAsString(PARAM_KEY_SENDER_MEMBER);
		String messageIdOid = spin.getAsString(PARAM_KEY_MESSAGE_OID);

		SecuritiesUtil.checkUserPrivilage(userCode, senderMember, msgType, msgFunction);

		try {
			Session session = HibernateUtil.getSession();
			
			VarantDesc oldVR = null;
			
			VarantDesc vrntDesc = session.get(VarantDesc.class, spin.getAsString(PARAM_KEY_VARANT_OBJID));
			if (!vrntDesc.getOpStat().equals(SecuritiesConstants.OP_STAT_ENTRY))
				throw new KSPException(ErrorConstants.TM686_errorCode, "VARANT_DESC tablosundaki ilgili kaydın durum kodu “GR-Giriş” olmalıdır.");

			if (!KSPConstants.MKK_CODE.equals(senderMember) && !spin.getAsString(PARAM_KEY_IHRACCI_UYE).equals(senderMember))
				throw new KSPException(ErrorConstants.H161_errorCode, "İhraççı Üye, mesajı gönderen kullanıcının bağlı olduğu üye olmalıdır.");

			SP isinsMic = ServiceExecuter.execute(new SP()
					.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC)
					.put(PARAM_KEY_ISIN, vrntDesc.getIsin().getIsin())
					.put(PARAM_KEY_MIC, KSPConstants.MICS_XIST));

			if (isinsMic.existsAndNotEmpty(PARAM_KEY_EXCH_CODE)) {
				SP isin = ServiceExecuter.execute(new SP().setServiceName(MksServiceEnum.SECURITIES_GET_ISIN).put(PARAM_KEY_ISIN, vrntDesc.getIsin().getIsin()));
				if (!isin.existsKey(PARAM_KEY_ISIN_OID))
					throw new KSPException(ErrorConstants.H009_errorCode, "ISIN kodu, sistemde tanımlı olan ISIN kodları içerisinde olmamalıdır.");

				if (!isinsMic.existsKey(PARAM_KEY_ISIN_MIC_OID))
					throw new KSPException(ErrorConstants.H010_errorCode, "ISIN + MIC kodu, MENKUL KIYMET listesinde bulunmalıdır.");
			}

			if (vrntDesc.getOpType().equals(SecuritiesConstants.OP_TYPE_DESC)) {
				Query<?> tm687Query = session.createQuery("select vrntDesc from VarantDesc vrntDesc where vrntDesc.isin.objid = :isinOid and vrntDesc.opStat = :opStat ");
				tm687Query.setParameter("isinOid", vrntDesc.getIsin().getObjid());
				tm687Query.setParameter("opStat", SecuritiesConstants.OP_STAT_APPROVE);
				if (!tm687Query.list().isEmpty())
					throw new KSPException(ErrorConstants.TM687_errorCode, "İşlem Türü = T- Tanım ise, VARANT_DESC listesinde ilgili ISIN kodu için kayıt olmamalıdır.");
			}

			if (null != vrntDesc.getItfaVadeTarihi() && !StringUtils.isEmpty(vrntDesc.getItfaVadeTarihi().toString()) && !StringUtils.isEmpty(vrntDesc.getSonIslemTarihi().toString())) {
				MKKDateTime itfaTarihi = new MKKDateTime(vrntDesc.getItfaVadeTarihi());
				if (MKKDateTimeUtil.isBeforeDate(itfaTarihi, new MKKDateTime(true)))
					throw new KSPException(ErrorConstants.TM689_errorCode, "İtfa ödeme tarihi güncel tarihten küçük olmamalıdır.");
			}

			if (!spin.existsAndNotEmpty(PARAM_KEY_NAKAVT_TARIHI) && (spin.getAsString(PARAM_KEY_KIYMET_TURU).equals("STS") || spin.getAsString(PARAM_KEY_KIYMET_TURU).equals("ATS")))
				SecuritiesUtil.checkDateTM008(spin);

			if (vrntDesc.getOpType().equals(SecuritiesConstants.OP_TYPE_UPDATE)) {
				Query<VarantDesc> query = session.createQuery("select vrntDesc from VarantDesc vrntDesc where vrntDesc.isin.objid = :isinOid and vrntDesc.opStat = :opStat ");
				query.setParameter("isinOid", vrntDesc.getIsin().getObjid());
				query.setParameter("opStat" , SecuritiesConstants.OP_STAT_APPROVE);

				List<VarantDesc> listVR = query.list();
				if (listVR.size() == 1) {
					oldVR = listVR.get(0);
					compareLogVarantDesc(oldVR, vrntDesc, messageIdOid, isinsMic.getAsString(PARAM_KEY_ISIN_MIC_OID));
					oldVR.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(oldVR);
					session.flush();

					// VARANT_KIYMET_ITFA_DETAYI tablosundaki eski kaydın record_status sahası D yapilir
					deleteOldRecords(oldVR.getObjid());
				}
			}
			else if (vrntDesc.getOpType().equals(SecuritiesConstants.OP_TYPE_DESC))
				compareLogVarantDesc(null, vrntDesc, messageIdOid, isinsMic.getAsString(PARAM_KEY_ISIN_MIC_OID));

			SP upIsin = new SP();
			upIsin.setServiceName(MksServiceEnum.SECURITIES_CREATE_OR_UPDATE_DIBS_ISIN);
			upIsin.put(PARAM_KEY_TYPE          , "UPDATE");
			upIsin.put(PARAM_KEY_ISIN_OID      , vrntDesc.getIsin().getObjid());
			upIsin.put(PARAM_KEY_TANIM         , Tools.defaultEmptyIfNull(vrntDesc.getIsin().getIsinDesc()));
			upIsin.put(PARAM_KEY_DET_CLASS_CODE, Tools.defaultEmptyIfNull(vrntDesc.getIsin().getDetClassCode()));
			upIsin.put(PARAM_KEY_MBR_ID_OID    , Tools.defaultEmptyIfNull(vrntDesc.getIsin().getMbrIdOid()));
			upIsin.put(PARAM_KEY_MESSAGE_OID   , spin.getAsString(PARAM_KEY_MESSAGE_OID));
			upIsin.put(PARAM_KEY_VADE_TARIHI   , Tools.defaultEmptyIfNull(vrntDesc.getIsin().getVadesi()));
			ServiceExecuter.execute(upIsin);

			SP upIsinMic = new SP();
			upIsinMic.setServiceName(MksServiceEnum.SECURITIES_CREATE_OR_UPDATE_DIBS_ISINMIC);
			upIsinMic.put(PARAM_KEY_TYPE       , "UPDATE");
			upIsinMic.put(PARAM_KEY_ISIN_OID   , vrntDesc.getIsin().getObjid());
			upIsinMic.put(PARAM_KEY_MIC        , KSPConstants.MICS_XIST);
			upIsinMic.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
			upIsinMic.put(PARAM_KEY_EXCH_CODE  , isinsMic.getAsStringNotFound(PARAM_KEY_EXCH_CODE));
			ServiceExecuter.execute(upIsinMic);
			
			vrntDesc.setAppMsgIdOid(messageIdOid);
			vrntDesc.setOpStat(SecuritiesConstants.OP_STAT_APPROVE);
			session.update(vrntDesc);
			session.flush();

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");

			/**
			 * Tanımlama/Güncelleme onayı için, sistem yapılan işlemi
			 * TM28_VARANT_TANIMLAMA_GÜNCELLEME_ONAY fonksiyonuyla aşağıdaki
			 * parametrelerle BİLDİRİM sistemine iletir.
			 * https://jira.mkk.com.tr/browse/PRT-17462
			 */
			SP msgFunctionSp = new SP();
			msgFunctionSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_MSG_FUNC);
			msgFunctionSp.put(PARAM_KEY_MSG_FUNC_CODE, SecuritiesConstants.PURPOSE_TM28_VARANT_TANIMLAMA_GUNCELLEME_ONAY);
			msgFunctionSp.put(PARAM_KEY_MSG_TYPE_CODE, msgType);
			msgFunctionSp = ServiceExecuter.execute(msgFunctionSp);

			spin.put(PARAM_KEY_MSG_FUNCTION_OID, msgFunctionSp.getAsString(PARAM_KEY_MSG_FUNC_OID));
			
			SP memberSp = new SP();
			memberSp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			memberSp.put(PARAM_KEY_MEMBER_ID, spin.getAsString(PARAM_KEY_IHRACCI_UYE));
			memberSp = ServiceExecuter.execute(memberSp);
			spin.put(PARAM_KEY_MBR_TITLE, memberSp.getAsString(PARAM_KEY_MBR_TITLE));
			
			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			SecuritiesUtil.createItfaSwiftNotifForVarant(spin, vrntDesc, oldVR, vrntDesc.getOpType());

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_TM28_PROCESS_CANCEL_VARANT <br>
	 * <b>Amac: </b>Varant Özellik Bilgileri giriş ve güncellemelerini iptal
	 * eder <br>
	 * <b>Spec: </b>TM28 (https://confluence.mkk.com.tr/x/TAKQ) <br>
	 * <b>Input: </b>SENDER, PURPOSE, TYPE, SENDER_MEMBER, MESSAGE_OID,
	 * VARANT_OBJID <br>
	 * <b>Output:-
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM28_PROCESS_CANCEL_VARANT)
	public SP processCancelVarant(SP spin) throws KSPException {
		SecuritiesUtil.checkUserPrivilage(spin.getAsString(PARAM_KEY_SENDER), spin.getAsString(PARAM_KEY_SENDER_MEMBER), spin.getAsString(PARAM_KEY_TYPE), spin.getAsString(PARAM_KEY_PURPOSE));

		try {
			Session session = HibernateUtil.getSession();

			VarantDesc vrntDesc = session.get(VarantDesc.class, spin.getAsString("VARANT_OBJID"));
			if (!vrntDesc.getOpStat().equals(SecuritiesConstants.OP_STAT_ENTRY))
				throw new KSPException(ErrorConstants.TM686_errorCode, "VARANT_DESC tablosundaki ilgili kaydın durum kodu “GR-Giriş” olmalıdır.");

			vrntDesc.setAppMsgIdOid(spin.getAsString("MESSAGE_OID"));
			vrntDesc.setOpStat(SecuritiesConstants.OP_STAT_CANCEL);
			session.update(vrntDesc);
			session.flush();

			deleteOldRecords(vrntDesc.getObjid());

			SecuritiesUtil.call_NOTIFICATION(spin, "1", ErrorConstants._0000_errorCode, "Mesaj başarıyla işlenmiştir.");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return  new SP();
	}
	
	/**
	 * 
	 * @param oldVR
	 * @param newVR
	 * @param msgIdOid
	 * @param isinMicOid
	 * @throws KSPException
	 */
	private static void compareLogVarantDesc(VarantDesc oldVR, VarantDesc newVR, String msgIdOid, String isinMicOid) throws KSPException {
		SP tempSP = new SP();
		tempSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
		tempSP.put(PARAM_KEY_MSG_ID_OID, msgIdOid);
		tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
		try {
			if (oldVR != null) {
				if (oldVR.getHalkaArzTarihi() != null && newVR.getHalkaArzTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVR.getHalkaArzTarihi(), newVR.getHalkaArzTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_HALKA_ARZ_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVR.getHalkaArzTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVR.getHalkaArzTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getHalkaArzTarihi() != null || newVR.getHalkaArzTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_HALKA_ARZ_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getHalkaArzTarihi() != null ? MKKDateTimeUtil.formatAsDateSlash(oldVR.getHalkaArzTarihi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getHalkaArzTarihi() != null ? MKKDateTimeUtil.formatAsDateSlash(newVR.getHalkaArzTarihi()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldVR.getKullanimFiyati() != null && newVR.getKullanimFiyati() != null) {
					if (oldVR.getKullanimFiyati().compareTo(newVR.getKullanimFiyati()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KULLANIM_FIYATI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getKullanimFiyati().toString());
						tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getKullanimFiyati().toString());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getKullanimFiyati() != null || newVR.getKullanimFiyati() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KULLANIM_FIYATI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getKullanimFiyati() != null ? oldVR.getKullanimFiyati().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getKullanimFiyati() != null ? newVR.getKullanimFiyati().toString() : "");
					ServiceExecuter.execute(tempSP);
				}

				if (oldVR.getBariyer() != null && newVR.getBariyer() != null) {
					if (oldVR.getBariyer().compareTo(newVR.getBariyer()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_BARIYER);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getBariyer().toString());
						tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getBariyer().toString());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getBariyer() != null || newVR.getBariyer() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_BARIYER);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getBariyer() != null ? oldVR.getBariyer().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getBariyer() != null ? newVR.getBariyer().toString() : "");
					ServiceExecuter.execute(tempSP);
				}

				if (oldVR.getUstLimit() != null && newVR.getUstLimit() != null) {
					if (oldVR.getUstLimit().compareTo(newVR.getUstLimit()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_UST_LIMIT);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getUstLimit().toString());
						tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getUstLimit().toString());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getUstLimit() != null || newVR.getUstLimit() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_UST_LIMIT);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getUstLimit() != null ? oldVR.getUstLimit().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getUstLimit() != null ? newVR.getUstLimit().toString() : "");
					ServiceExecuter.execute(tempSP);
				}

				if (!StringUtils.equals(oldVR.getDayanakVarlik(), newVR.getDayanakVarlik())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_DAYANAK_VARLIK);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getDayanakVarlik());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getDayanakVarlik());
					ServiceExecuter.execute(tempSP);
				}
				if (oldVR.getYatArcKiymDegOrani() != null && newVR.getYatArcKiymDegOrani() != null) {
					if (oldVR.getYatArcKiymDegOrani().compareTo(newVR.getYatArcKiymDegOrani()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_YATARC_KIYM_DEG_ORANI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getYatArcKiymDegOrani().toString());
						tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getYatArcKiymDegOrani().toString());
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getYatArcKiymDegOrani() != null || newVR.getYatArcKiymDegOrani() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_YATARC_KIYM_DEG_ORANI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getYatArcKiymDegOrani() != null ? oldVR.getYatArcKiymDegOrani().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getYatArcKiymDegOrani() != null ? newVR.getYatArcKiymDegOrani().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVR.getItfaYontemCesidi(), newVR.getItfaYontemCesidi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ITFA_YONT_CESIT);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getItfaYontemCesidi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getItfaYontemCesidi());
					ServiceExecuter.execute(tempSP);
				}
				if (oldVR.getKurulKytGecSuresi() != null && newVR.getKurulKytGecSuresi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVR.getKurulKytGecSuresi(), newVR.getKurulKytGecSuresi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KURUL_KAYGEC_SURESI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVR.getKurulKytGecSuresi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVR.getKurulKytGecSuresi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getKurulKytGecSuresi() != null || newVR.getKurulKytGecSuresi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_KURUL_KAYGEC_SURESI);
					tempSP.put(PARAM_KEY_OLD_VALUE,
							oldVR.getKurulKytGecSuresi() != null ? MKKDateTimeUtil.formatAsDateSlash(oldVR.getKurulKytGecSuresi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE,
							newVR.getKurulKytGecSuresi() != null ? MKKDateTimeUtil.formatAsDateSlash(newVR.getKurulKytGecSuresi()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVR.getDegFiyatMatrisi(), newVR.getDegFiyatMatrisi())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_DEG_FIYAT_MATRIS);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getDegFiyatMatrisi());
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getDegFiyatMatrisi());
					ServiceExecuter.execute(tempSP);
				}
				if (oldVR.getItfaVadeTarihi() != null && newVR.getItfaVadeTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVR.getItfaVadeTarihi(), newVR.getItfaVadeTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ITFA_VADE_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVR.getItfaVadeTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVR.getItfaVadeTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getItfaVadeTarihi() != null || newVR.getItfaVadeTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_ITFA_VADE_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getItfaVadeTarihi() != null ? MKKDateTimeUtil.formatAsDateSlash(oldVR.getItfaVadeTarihi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getItfaVadeTarihi() != null ? MKKDateTimeUtil.formatAsDateSlash(newVR.getItfaVadeTarihi()) : "");
					ServiceExecuter.execute(tempSP);
				}
				if (oldVR.getSonIslemTarihi() != null && newVR.getSonIslemTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVR.getSonIslemTarihi(), newVR.getSonIslemTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_SON_ISLEM_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVR.getSonIslemTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVR.getSonIslemTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getSonIslemTarihi() != null || newVR.getSonIslemTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_SON_ISLEM_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getSonIslemTarihi() != null ? MKKDateTimeUtil.formatAsDateSlash(oldVR.getSonIslemTarihi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getSonIslemTarihi() != null ? MKKDateTimeUtil.formatAsDateSlash(newVR.getSonIslemTarihi()) : "");
					ServiceExecuter.execute(tempSP);
				}

				if (oldVR.getNakavtTarihi() != null && newVR.getNakavtTarihi() != null) {
					if (!MKKDateTimeUtil.compareTwoDatesWithoutTime(oldVR.getNakavtTarihi(), newVR.getNakavtTarihi())) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_NAKAVT_TARIHI);
						tempSP.put(PARAM_KEY_OLD_VALUE, MKKDateTimeUtil.formatAsDateSlash(oldVR.getNakavtTarihi()));
						tempSP.put(PARAM_KEY_NEW_VALUE, MKKDateTimeUtil.formatAsDateSlash(newVR.getNakavtTarihi()));
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getNakavtTarihi() != null || newVR.getNakavtTarihi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_NAKAVT_TARIHI);
					tempSP.put(PARAM_KEY_OLD_VALUE,
							oldVR.getNakavtTarihi() != null ? MKKDateTimeUtil.formatAsDateSlash(oldVR.getNakavtTarihi()) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE,
							newVR.getNakavtTarihi() != null ? MKKDateTimeUtil.formatAsDateSlash(newVR.getNakavtTarihi()) : "");
					ServiceExecuter.execute(tempSP);
				}

				if (oldVR.getVarantTipi() != null && newVR.getVarantTipi() != null) {
					if (oldVR.getVarantTipi().compareTo(newVR.getVarantTipi()) != 0) {
						tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_VARANT_TIPI);
						tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getVarantTipi() != null ? oldVR.getVarantTipi().toString() : "");
						tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getVarantTipi() != null ? newVR.getVarantTipi().toString() : "");
						ServiceExecuter.execute(tempSP);
					}
				}
				else if (oldVR.getVarantTipi() != null || newVR.getVarantTipi() != null) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_VARANT_TIPI);
					tempSP.put(PARAM_KEY_OLD_VALUE, oldVR.getVarantTipi() != null ? oldVR.getVarantTipi().toString() : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, newVR.getVarantTipi() != null ? newVR.getVarantTipi().toString() : "");
					ServiceExecuter.execute(tempSP);
				}
				if (!StringUtils.equals(oldVR.getPiyasaYapici(), newVR.getPiyasaYapici())) {
					tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_PIYASA_YAPICI);
					tempSP.put(PARAM_KEY_OLD_VALUE, StringUtils.isNotBlank(oldVR.getPiyasaYapici())
							? SecuritiesUtil.getMember(oldVR.getPiyasaYapici(), "").getAsString(PARAM_KEY_MBR_ID) : "");
					tempSP.put(PARAM_KEY_NEW_VALUE, StringUtils.isNotBlank(newVR.getPiyasaYapici())
							? SecuritiesUtil.getMember(newVR.getPiyasaYapici(), "").getAsString(PARAM_KEY_MBR_ID) : "");
					ServiceExecuter.execute(tempSP);
				}
			}
			else {
				tempSP.put(PARAM_KEY_LOG_FIELD_NAME, IsinParamMappingUtil.FIELD_RECORD_STATUS);
				tempSP.put(PARAM_KEY_OLD_VALUE, "");
				tempSP.put(PARAM_KEY_NEW_VALUE, "TANIMLANDI");
				ServiceExecuter.execute(tempSP);
			}

		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
	}

	/**
	 * Deleting Old VarantKiymetItfaDetay Records
	 * @param varantDescOid
	 * @throws KSPException
	 */
	private static void deleteOldRecords(String varantDescOid) throws KSPException {
		try {
			StringBuilder updateStmtBuilder = new StringBuilder();
			updateStmtBuilder.append("update VarantKiymetItfaDetay  ");
			updateStmtBuilder.append("   set recordStatus  = 'D'    ");
			updateStmtBuilder.append(" where varantDescOid = :objid ");
			
			Query<?> updateQuery = HibernateUtil.getSession().createQuery(updateStmtBuilder.toString());
			updateQuery.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OBJID, varantDescOid);
			int updatedRowCount = updateQuery.executeUpdate();
			
			MkkLogger.log(MkkLevel.INFO, "deleteOldRecords >> " + updatedRowCount + " record(s) updated ");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
}