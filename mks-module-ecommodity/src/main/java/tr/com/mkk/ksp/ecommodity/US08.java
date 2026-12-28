package tr.com.mkk.ksp.ecommodity;

import static tr.com.mkk.ksp.common.intface.KSPConstants.SEQ_EC_ISIN_DETAIL_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_GRUP;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ALT_GRUP_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GRUP_CIRCIRLAMA_BOY;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_GRUP_CIRCIRLAMA_BOY_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HASAT_DONEMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_KATSAYISI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_TIPI_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_SUBE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LD_UYE_KODU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIN_TESLIM_MIKTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLCU_BIRIMI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORIGIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_TYPE_DESC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KIYMET_DURUMU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SINIF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SINIF_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SON_DEPOLAMA_TARIHI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TIP_CESIT_BOLGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TIP_CESIT_BOLGE_ACIKLAMA;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_URETIM_TARIHI;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import com.google.gson.internal.LinkedTreeMap;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.ecommodity.internal.TuribServiceParamConstants;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetail;
import tr.com.mkk.ksp.ecommodity.orm.ECIsinDetailLog;
import tr.com.mkk.ksp.ecommodity.orm.ElusIsinEntry;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


@Component(name = MksComponent.Ecommodity)
public class US08 {
	
	@MksService(serviceName = MksServiceEnum.ELUS_ISIN_ENTRY_APPROVE)
	public SP approve(SP orderSP) throws KSPException {
		SP resultSP = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			ElusIsinEntry elusIsinEntry = session.get(ElusIsinEntry.class, orderSP.getAsString(USConstants.US_OBJID));
			
			if(!(StringUtils.equals(elusIsinEntry.getOpStat(), orderSP.getAsString(USConstants.US_OP_STAT)) && StringUtils.equals(elusIsinEntry.getReference(), orderSP.getAsString(USConstants.US_REFERENCE))))
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");

			try {
				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(elusIsinEntry);
				session.refresh(elusIsinEntry);
			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			String opStat = getApproveNextStat(elusIsinEntry.getOpStat());
			if(StringUtils.equals(CacheUtil.getGeneralParamValue(USConstants.GP_ELUS_ISIN_WEB_SERVICE_ACTIVE, KSPConstants.HAYIR), KSPConstants.EVET)) {
				if(StringUtils.equals(opStat, USConstants.ONAY)) {
					
					String logOrefix = "ELUS_ISIN_ENTRY_APPROVE >> "; 
					
					MkkLogger.log(MkkLevel.INFO, logOrefix + "reference: " + elusIsinEntry.getReference() + " isin operations started. ");
					
					resultSP = elusIsinOperations(orderSP, elusIsinEntry);
					resultSP.put(USConstants.US_OBJID, elusIsinEntry.getObjid());
					
					if(StringUtils.equals((resultSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_HATA_KOD)),USConstants.TVS_RESPONSE_ISIN_SUCCEED) || 
							(StringUtils.isBlank(elusIsinEntry.getIsin()) && StringUtils.equals((resultSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_HATA_KOD)),USConstants.TVS_MULTI_ISIN_ERROR_CODE))  ) {
						elusIsinEntry.setIsin(resultSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ISIN_KOD));
						elusIsinEntry.setTvsCode(resultSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_TAKAS_IHRACCI_KOD));
						elusIsinEntry.setBistCode(resultSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_MENKUL_KOD));
						makeIsin(orderSP, elusIsinEntry);
						
						// Update Branch's TVSCode
						elusIsinEntry.getBranch().setTvsCode(elusIsinEntry.getTvsCode());
					}else {
						throw new KSPException(ErrorConstants.US205_errorCode, "Takasbank elüs isin oluşturma hatası: {0}",new String[] {resultSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_HATA_KOD) + " : " + resultSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_HATA_ACIKLAMA)});
					}
					
					MkkLogger.log(MkkLevel.INFO, logOrefix + "reference: " + elusIsinEntry.getReference() + " isin operations ended. ");
				}
			}
			
			elusIsinEntry.setApproveMsgIdOid(orderSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			elusIsinEntry.setOpDate(new MKKDateTime().getDateTime());			
			
			elusIsinEntry.setOpStat(opStat);

			session.update(elusIsinEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}finally {
			if (!resultSP.isEmpty()){
				resultSP.setServiceName(MksServiceEnum.ELUS_ISIN_ENTRY_WS_UPDATER);
				ServiceExecuter.executeInQueueNewTx(resultSP,JMSConstants.WEBLOGIC_JMS_ECOMMODITY_QUEUE);
			}
		}
		return orderSP;
	}
	
	
	@MksService(serviceName = MksServiceEnum.ELUS_ISIN_ENTRY_WS_UPDATER)
	public SP wsUpdater(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			ElusIsinEntry elusIsinEntry = session.get(ElusIsinEntry.class, spIn.getAsString(USConstants.US_OBJID));
			elusIsinEntry.setErrorCode(spIn.getAsString(TuribServiceParamConstants.SERVICE_PARAM_HATA_KOD));
			elusIsinEntry.setErrorDesc(spIn.getAsString(TuribServiceParamConstants.SERVICE_PARAM_HATA_ACIKLAMA));
			elusIsinEntry.setRequest(spIn.getAsString(KSPParameterConstants.PARAM_KEY_LOG_REQUEST));
			elusIsinEntry.setResponse(spIn.getAsString(KSPParameterConstants.PARAM_KEY_LOG_RESPONSE));

			session.update(elusIsinEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	@MksService(serviceName = MksServiceEnum.ELUS_ISIN_ENTRY_CANCEL)
	public SP cancel(SP orderSP) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			ElusIsinEntry elusIsinEntry = session.get(ElusIsinEntry.class, orderSP.getAsString(USConstants.US_OBJID));

			elusIsinEntry.setCancelMsgIdOid(orderSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			elusIsinEntry.setOpDate(new MKKDateTime().getDateTime());
			elusIsinEntry.setRefuseReason(orderSP.getAsString(USConstants.US_REFUSE_REASON));
			elusIsinEntry.setOpStat(getCancelNextStat(elusIsinEntry.getOpStat()));
			session.update(elusIsinEntry);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return orderSP;
	}

	public static String getApproveNextStat(String opStat) {
		String nextOpStat = null;
		switch (opStat) {
			case USConstants.ILK_GIRIS:
				nextOpStat = USConstants.ILK_ONAY;
				break;
			case USConstants.ILK_ONAY:
				nextOpStat = USConstants.MKK_ILK_GIRIS;
				break;				
			case USConstants.MKK_ILK_GIRIS:
				nextOpStat = USConstants.MKK_ILK_ONAY;
				break;
			case USConstants.MKK_ILK_ONAY:
				nextOpStat = USConstants.ONAY;
				break;
			default:
				break;
		}
		return nextOpStat;
	}
	
	public static String getCancelNextStat(String opStat) {
		String nextOpStat = null;
		switch (opStat) {
			case USConstants.ILK_GIRIS:
				nextOpStat = USConstants.IPTAL;
				break;
			case USConstants.ILK_ONAY:
				nextOpStat = USConstants.ILK_GIRIS;
				break;
			case USConstants.MKK_ILK_GIRIS:
				nextOpStat = USConstants.ILK_GIRIS;
				break;
			case USConstants.MKK_ILK_ONAY:
				nextOpStat = USConstants.IPTAL;
				break;
			default:
				break;
		}
		return nextOpStat;
	}
	
	
	
	public static SP elusIsinOperations(SP orderSP, ElusIsinEntry elusIsinEntry) throws KSPException, DaoException {
		
		SP processSP = new SP();
		
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_GRUP, elusIsinEntry.getCommGroup()!=null?elusIsinEntry.getCommGroup().getGroupCode():"");
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_KIYMET, elusIsinEntry.getDetClassCode());
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_SINIF, elusIsinEntry.getCommClass() !=null?elusIsinEntry.getCommClass().getClassCode():"");
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_TIP, elusIsinEntry.getCommType()!=null?elusIsinEntry.getCommType().getCommCode():"");
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_HASAT_YIL, Tools.defaultEmptyIfNull(elusIsinEntry.getHarvestDate()));
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_ISIN_KOD, elusIsinEntry.getOpType().equals(USConstants.OP_TYPE_UPDATE) ? Tools.defaultEmptyIfNull(elusIsinEntry.getIsin()):"");
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_ISLEM_TIP,StringUtils.isNotBlank(elusIsinEntry.getIsinMicOid()) ?USConstants.ELUS_ISIN_GUNCELLEME:USConstants.ELUS_ISIN_YENI);
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_IHRACCI_KOD, CacheHelper.getCacheByOid(elusIsinEntry.getMbrIdOid(), Member.class).getMbrId());
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_SUBE_KOD, elusIsinEntry.getBranch().getBranchCode());
		orderSP.put(TuribServiceParamConstants.SERVICE_PARAM_TALEP_NO, HibernateUtil.sequenceGenerator(USConstants.SEQ_ELUS_ISIN_ENTRY_REF_NO));

		processSP.putObject(KSPParameterConstants.PARAM_KEY_REQUEST, generateRequestMap(orderSP));
		
		processSP.setServiceName(MksServiceEnum.OI_TVS_ELUS_ISIN_OPERATIONS);
		SP resultSP =  ServiceExecuter.execute(processSP);
		@SuppressWarnings("unchecked")
		LinkedTreeMap<String, Object> resultMap = (LinkedTreeMap<String, Object>)resultSP.getAsObject(KSPParameterConstants.PARAM_KEY_RESPONSE);
		resultSP.remove(KSPParameterConstants.PARAM_KEY_RESPONSE);
		resultSP.put(TuribServiceParamConstants.SERVICE_PARAM_TALEP_NO, Tools.defaultEmptyIfNull(resultMap.get(TuribServiceParamConstants.SERVICE_PARAM_TALEP_NO)));
		resultSP.put(TuribServiceParamConstants.SERVICE_PARAM_ISIN_KOD, Tools.defaultEmptyIfNull(resultMap.get(TuribServiceParamConstants.SERVICE_PARAM_ISIN_KOD)));
		resultSP.put(TuribServiceParamConstants.SERVICE_PARAM_MENKUL_KOD, Tools.defaultEmptyIfNull(resultMap.get(TuribServiceParamConstants.SERVICE_PARAM_MENKUL_KOD)));
		resultSP.put(TuribServiceParamConstants.SERVICE_PARAM_TAKAS_IHRACCI_KOD, Tools.defaultEmptyIfNull(resultMap.get(TuribServiceParamConstants.SERVICE_PARAM_TAKAS_IHRACCI_KOD)));
		resultSP.put(TuribServiceParamConstants.SERVICE_PARAM_HATA_KOD, Tools.defaultEmptyIfNull(resultMap.get(TuribServiceParamConstants.SERVICE_PARAM_HATA_KOD)));
		resultSP.put(TuribServiceParamConstants.SERVICE_PARAM_HATA_ACIKLAMA, Tools.defaultEmptyIfNull(resultMap.get(TuribServiceParamConstants.SERVICE_PARAM_HATA_ACIKLAMA)));
		return resultSP;
	}
	
	
	public static Map<String, Object> generateRequestMap(SP spin) throws KSPException{
		HashMap<String, Object> requestMap = new HashMap<>();
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_GRUP, spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ELUS_GRUP));
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_KIYMET, spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ELUS_KIYMET));
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_SINIF, spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ELUS_SINIF));
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_TIP, spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ELUS_TIP));
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_ELUS_HASAT_YIL,StringUtils.isNotBlank(spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ELUS_HASAT_YIL))?Integer.parseInt(spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ELUS_HASAT_YIL)):KSPConstants.EMPTY);
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_ISIN_KOD, spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ISIN_KOD));
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_ISLEM_TIP, spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ISLEM_TIP));
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_IHRACCI_KOD, spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_IHRACCI_KOD));
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_SUBE_KOD, spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_SUBE_KOD));
		requestMap.put(TuribServiceParamConstants.SERVICE_PARAM_TALEP_NO, Integer.parseInt(CacheUtil.getGeneralParamValue(USConstants.GP_ELUS_ISIN_ENTRY_REQUEST_MIN_NO, "1000")) + Integer.parseInt(spin.getAsString(TuribServiceParamConstants.SERVICE_PARAM_TALEP_NO)));
		return requestMap;
	}
	
	public static String getElusIhracciKod(String isinMicOid) throws KSPException {
		String ihracciKod = "";
		try {
			if(isinMicOid!=null) {
				String memberOid = HibernateUtil.getSession().get(IsinsMic.class, isinMicOid).getIsin().getMbrIdOid();
				ihracciKod = CacheHelper.getCacheByOid(memberOid, Member.class).getMbrId();
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return ihracciKod;
	}
	
	public static void makeIsin(SP orderSP, ElusIsinEntry elusIsinEntry) throws KSPException {
		try {
			ECIsinDetail ecIsinDetail = null;
			ECIsinDetailLog ecIsinDetailLog = new ECIsinDetailLog();
			
			IsinsMic isinMic;
			String isinMicOid; 
			
			Session session = HibernateUtil.getSession();
			
			String isinDesc = Tools.defaultEmptyIfNull(elusIsinEntry.getIsinDesc());
			String bistCode = Tools.defaultEmptyIfNull(elusIsinEntry.getBistCode());
			isinDesc = StringUtils.replace(isinDesc, USConstants.TVS_CODE_PLACE, bistCode);
			if(StringUtils.length(isinDesc) > USConstants.MAX_ISIN_DESC_LENGTH)
				throw new KSPException(ErrorConstants.US206_errorCode, "Ürün Kriter bilgileri 200 karekteri geçemez.");
			
			elusIsinEntry.setIsinDesc(isinDesc);
			
			if(orderSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ISLEM_TIP).equals(USConstants.ELUS_ISIN_GUNCELLEME)) {
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select eid ");
				queryBuilder.append("  from ECIsinDetail eid ");
				queryBuilder.append(" where eid.isinMic.isin.isin = :isin ");
				queryBuilder.append("  and eid.isinMic.mic.mic = :mic ");

				@SuppressWarnings("unchecked")
				Query<ECIsinDetail> query = session.createQuery(queryBuilder.toString());
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_ISIN, elusIsinEntry.getIsin());
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MIC, KSPConstants.MICS_ELUS);

				ecIsinDetail = query.list().get(0);
				
				isinMic = ecIsinDetail.getIsinMic();
				
				ecIsinDetailLog.setOpType(USConstants.OP_TYPE_UPDATE);
				
				Isin currentIsin = isinMic.getIsin();
				
				if (!currentIsin.getIsinDesc().equals(isinDesc))
					createOrUpdateIsin(orderSP, elusIsinEntry, isinDesc, true);
				
			}else {
				ecIsinDetail = new ECIsinDetail();
				
				ecIsinDetail.setEcIsinDetailId(HibernateUtil.getSequenceValue(SEQ_EC_ISIN_DETAIL_ID));
				
				ecIsinDetail.setIsinCreationDate(new MKKDateTime().getDateTime());
				
				ecIsinDetailLog.setOpType(USConstants.OP_TYPE_DEFINITION);

				isinMicOid = createOrUpdateIsin(orderSP, elusIsinEntry, isinDesc, false);
				
				isinMic  = session.get(IsinsMic.class, isinMicOid);
				
				elusIsinEntry.setIsinMicOid(isinMic.getObjid());
				session.update(elusIsinEntry);
			}
			ecIsinDetail.setBranch(elusIsinEntry.getBranch());
			ecIsinDetail.setCommClass(elusIsinEntry.getCommClass());
			ecIsinDetail.setCommGroup(elusIsinEntry.getCommGroup());
			ecIsinDetail.setCommSubGroup(elusIsinEntry.getCommSubGroup());
			ecIsinDetail.setCommType(elusIsinEntry.getCommType());
			ecIsinDetail.setHarvestDate(elusIsinEntry.getHarvestDate());
			ecIsinDetail.setIsinMic(isinMic);
			ecIsinDetail.setLastDepositDate(elusIsinEntry.getLastDepositDate());
			ecIsinDetail.setNetStockAmount(BigDecimal.ZERO);
			ecIsinDetail.setOrigin(elusIsinEntry.getOrigin());
			ecIsinDetail.setProductionDate(elusIsinEntry.getProductionDate());
			
			session.saveOrUpdate(ecIsinDetail);
			
			ecIsinDetailLog.setAppCancMsgIdOid(orderSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			ecIsinDetailLog.setBranchOid(ecIsinDetail.getBranch()!=null?ecIsinDetail.getBranch().getObjid():null);
			ecIsinDetailLog.setCommClassOid(ecIsinDetail.getCommClass()!=null?ecIsinDetail.getCommClass().getObjid():null);
			ecIsinDetailLog.setCommGroupOid(ecIsinDetail.getCommGroup()!=null?ecIsinDetail.getCommGroup().getObjid():null);
			ecIsinDetailLog.setCommSubGroupOid(ecIsinDetail.getCommSubGroup()!=null?ecIsinDetail.getCommSubGroup().getObjid():null);
			ecIsinDetailLog.setCommTypeOid(ecIsinDetail.getCommType().getObjid());
			ecIsinDetailLog.setEcIsinDetail(ecIsinDetail);
			ecIsinDetailLog.setEntryMsgIdOid(orderSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_OID));
			ecIsinDetailLog.setHarvestDate(ecIsinDetail.getHarvestDate());
			ecIsinDetailLog.setIsinMicOid(isinMic.getObjid());
			ecIsinDetailLog.setLastDepositDate(ecIsinDetail.getLastDepositDate());
			ecIsinDetailLog.setOpDate(new MKKDateTime().getDateTime());
			ecIsinDetailLog.setProductionDate(ecIsinDetail.getProductionDate());
			ecIsinDetailLog.setOpStat(USConstants.ONAY);
			
			session.save(ecIsinDetailLog);			

			session.flush();
			
			SP secSp = new SP();
			secSp.put(PARAM_KEY_ISIN, elusIsinEntry.getIsin());
			secSp.setServiceName(MksServiceEnum.SEC_GET_SEC_CLASS);
			secSp = ServiceExecuter.execute(secSp);

			SP isinSP = new SP();
			isinSP.setServiceName(MksServiceEnum.SECURITIES_GET_ISIN);
			isinSP.put(PARAM_KEY_ISIN, elusIsinEntry.getIsin());
			isinSP = ServiceExecuter.execute(isinSP);
			
			orderSP.remove(KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID);
		
			orderSP.put(PARAM_KEY_ISLEM_TIPI					, orderSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ISLEM_TIP).equals(USConstants.ELUS_ISIN_GUNCELLEME) ? "GUNCELLEME" : "TANIMLAMA");
			orderSP.put(PARAM_KEY_ISIN							, elusIsinEntry.getIsin());
			orderSP.put(PARAM_KEY_ISIN_DESC                     , elusIsinEntry.getIsinDesc());
			orderSP.put(PARAM_KEY_LD_UYE_KODU					, session.get(Member.class,elusIsinEntry.getMbrIdOid()).getMbrId());
			orderSP.put(PARAM_KEY_LD_SUBE_KODU					, ecIsinDetail.getBranch().getBranchCode());
			orderSP.put(PARAM_KEY_SINIF                  		, null != ecIsinDetail.getCommClass() ? ecIsinDetail.getCommClass().getClassCode():KSPConstants.EMPTY);
			orderSP.put(PARAM_KEY_SINIF_ACIKLAMA         		, null != ecIsinDetail.getCommClass() ? ecIsinDetail.getCommClass().getClassDesc():KSPConstants.EMPTY);
			orderSP.put(PARAM_KEY_GRUP_CIRCIRLAMA_BOY    		, null != ecIsinDetail.getCommGroup() ? ecIsinDetail.getCommGroup().getGroupCode():KSPConstants.EMPTY);
			orderSP.put(PARAM_KEY_GRUP_CIRCIRLAMA_BOY_ACIKLAMA  , null != ecIsinDetail.getCommGroup() ? ecIsinDetail.getCommGroup().getGroupDesc():KSPConstants.EMPTY);
			orderSP.put(PARAM_KEY_TIP_CESIT_BOLGE        		, ecIsinDetail.getCommType().getCommCode());
			orderSP.put(PARAM_KEY_TIP_CESIT_BOLGE_ACIKLAMA      , ecIsinDetail.getCommType().getCommDesc());			
			orderSP.put(PARAM_KEY_MIN_TESLIM_MIKTARI     		, ecIsinDetail.getCommType().getMinimumAmount());
			orderSP.put(PARAM_KEY_ISLEM_KATSAYISI        		, ecIsinDetail.getCommType().getCommOpCoefficient());
			orderSP.put(PARAM_KEY_ALT_GRUP      		 		, null != ecIsinDetail.getCommSubGroup() ? ecIsinDetail.getCommSubGroup().getSubGroupCode():KSPConstants.EMPTY);
			orderSP.put(PARAM_KEY_ALT_GRUP_ACIKLAMA      		, null != ecIsinDetail.getCommSubGroup() ? ecIsinDetail.getCommSubGroup().getSubGroupDesc():KSPConstants.EMPTY);
			orderSP.put(PARAM_KEY_OLCU_BIRIMI            		, ecIsinDetail.getCommType().getCommUnit());
			orderSP.put(PARAM_KEY_SON_DEPOLAMA_TARIHI    		, MKKDateTimeUtil.formatAsMKKDate(elusIsinEntry.getLastDepositDate()));
			orderSP.put(PARAM_KEY_HASAT_DONEMI           		, elusIsinEntry.getHarvestDate());
			orderSP.put(PARAM_KEY_KIYMET_SINIFI          		, secSp.getAsString(PARAM_KEY_SEC_CLASS_CODE));
			orderSP.put(PARAM_KEY_KIYMET_SINIFI_ACIKLAMA 		, secSp.getAsString(PARAM_KEY_SEC_CLASS_DESC));
			orderSP.put(PARAM_KEY_KIYMET_TIPI            		, isinSP.getAsString(PARAM_KEY_DET_CLASS_CODE));
			orderSP.put(PARAM_KEY_ORIGIN            		    , ecIsinDetail.getOrigin());
			orderSP.put(PARAM_KEY_KIYMET_TIPI_ACIKLAMA   		, USUtil.getSecTypeByCode(isinSP.getAsString(PARAM_KEY_DET_CLASS_CODE)).getAsString(PARAM_KEY_SEC_TYPE_DESC));
			orderSP.put(PARAM_KEY_URETIM_TARIHI    	        	, MKKDateTimeUtil.formatAsMKKDate(elusIsinEntry.getProductionDate()));
			orderSP.put(KSPConstants.MESSAGE_PARAM_PURPOSE  	, USConstants.PURPOSE_EC_ISIN_DETAIL_NOTIF);
			orderSP.put(PARAM_KEY_KIYMET_DURUMU					, ecIsinDetail.getIsinMic().getSecStat());
			

			USUtil.makeNotification(orderSP, orderSP.getAsString(USConstants.US_ORDER_INDEX), ErrorConstants._0000_errorCode, "İşlem başarılı şekilde gerçekleşmiştir.", false);	
			
		}catch(Exception e) {
			ExceptionHandler.throwException(e);
		}
	}
	
	private static String createOrUpdateIsin(SP orderSP, ElusIsinEntry elusIsinEntry, String isinDesc, boolean isUpdate) throws KSPException {
		String bistCode = Tools.defaultEmptyIfNull(elusIsinEntry.getBistCode());
		
		String oneRowCSV = String.format("%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", 
				BigDecimal.ONE,
				elusIsinEntry.getIsin(),
				elusIsinEntry.getCfi(),
				orderSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ELUS_KIYMET),
				orderSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_IHRACCI_KOD),
				KSPConstants.EMPTY,
				KSPConstants.EMPTY,
				isinDesc,
				BigDecimal.ONE,
				KSPConstants.EMPTY,
				isinDesc,
				KSPConstants.EMPTY,
				KSPConstants.EMPTY,
				KSPConstants.EMPTY,
				KSPConstants.EMPTY,
				KSPConstants.MICS_ELUS,
				KSPConstants.NORMAL_YASAKSIZ,
				bistCode,
				bistCode,
				KSPConstants.TAKAS_GRUP_KODU_ELUS,
				KSPConstants.EVET,
				KSPConstants.CURR_CODE_TRY,
				KSPConstants.ELUS_PIYASASI,
				BigDecimal.ONE,
				KSPConstants.HAYIR,
				KSPConstants.EMPTY,
				KSPConstants.EMPTY,
				KSPConstants.EMPTY
				);
		
		orderSP.put(KSPParameterConstants.PARAM_KEY_CSV_FROM_US08, true);
		orderSP.put(KSPParameterConstants.PARAM_KEY_CSV, oneRowCSV);
		if(isUpdate)
			orderSP.put(KSPParameterConstants.PARAM_KEY_UPDATE, true);
		
		orderSP.setServiceName(MksServiceEnum.SECURITIES_PROCESS_TM107_CSV);

		SP isinSP = ServiceExecuter.execute(orderSP);
		isinSP.putAll(orderSP);
		isinSP.put(KSPParameterConstants.PARAM_KEY_OBJID, orderSP.getAsString(KSPParameterConstants.PARAM_KEY_SEC_ENTRY_OID));
		isinSP.put(KSPParameterConstants.PARAM_KEY_ISIN, elusIsinEntry.getIsin());
		isinSP.put(KSPParameterConstants.PARAM_KEY_IHRACCI_UYE_KODU, orderSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_IHRACCI_KOD));
		isinSP.put(KSPParameterConstants.PARAM_KEY_ISLEM, isUpdate ? KSPConstants.OP_STAT_GUNCELLEME : KSPConstants.OP_STAT_GIRIS);
		isinSP.put(KSPParameterConstants.PARAM_KEY_KIYMET_TURU, orderSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_ELUS_KIYMET));
		isinSP.put(KSPParameterConstants.PARAM_KEY_VADE_TARIHI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_SERMAYE_TAVANI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_KIYMET_SINIFI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_MIC, KSPConstants.MICS_ELUS);
		isinSP.put(KSPParameterConstants.PARAM_KEY_CFI, elusIsinEntry.getCfi());
		isinSP.put(KSPParameterConstants.PARAM_KEY_LEI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_DET_CLASS_CODE, elusIsinEntry.getDetClassCode());
		isinSP.put(KSPParameterConstants.PARAM_KEY_MBR_ID, orderSP.getAsString(TuribServiceParamConstants.SERVICE_PARAM_MKK_ELUS_IHRACCI_KOD));
		isinSP.put(KSPParameterConstants.PARAM_KEY_IHRAC_TARIHI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_VADESI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_ALOMKK, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_IVR_CODE, isinDesc);
		isinSP.put(KSPParameterConstants.PARAM_KEY_KIYMET_YONETICISI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_REG_VALUE, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_BAGLI_GRUP_DESC, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_PRIV_PLACEMENT_FLAG, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_ISIN_DESC, isinDesc);
		isinSP.put(KSPParameterConstants.PARAM_KEY_SERIES_GROUP, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_SERMAYE_TURU, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_REG_CAPITAL_CEILING, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_CAPITAL, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_TTSG_DATE, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_TTSG_NO, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_SEC_BAN_STAT, KSPConstants.STAT_HAYIR);
		isinSP.put(KSPParameterConstants.PARAM_KEY_EXCH_CODE, bistCode);
		isinSP.put(KSPParameterConstants.PARAM_KEY_CH_SEC_CODE, bistCode);
		isinSP.put(KSPParameterConstants.PARAM_KEY_GROUP_CODE, KSPConstants.TAKAS_GRUP_KODU_ELUS);
		isinSP.put(KSPParameterConstants.PARAM_KEY_ODEME_TURU, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_KUPON_SAYISI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_TAKSIT_SAYISI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_JOINT_DECLARATION_CODE, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_SEC_STAT, KSPConstants.ACTIVE);
		isinSP.put(KSPParameterConstants.PARAM_KEY_CURR_CODE, KSPConstants.CURR_CODE_TRY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_XMARKET_CODE, KSPConstants.ELUS_PIYASASI);
		isinSP.put(KSPParameterConstants.PARAM_KEY_MIN_OP_NUMBER, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_VALIDITY, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_COMMISSION_STATE, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_INVALIDITY, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_SEC_CLASS, KSPConstants.SECURITY_CLASS_CODE_EUS);
		isinSP.put(KSPParameterConstants.PARAM_KEY_MARKET_TYPE, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_VADE_BASLANGIC_TARIHI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_IHR_DOVIZ_KURU, KSPConstants.CURR_CODE_TRY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_SALE_PLACE, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_KAYDI_IHRAC, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_YABANCI_FON_KURUCUSU, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_KURUL_KAYIT_UCRETI, KSPConstants.EMPTY);
		isinSP.put(KSPParameterConstants.PARAM_KEY_ISIN_NEDEN, KSPConstants.EMPTY);
		isinSP.setServiceName(MksServiceEnum.SERVICE_SECURITIES_ISIN_MIC_APPROVE);
		
		ServiceExecuter.execute(isinSP);
		
		return isUpdate ? "" : isinSP.getAsString(KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID);
	}
}