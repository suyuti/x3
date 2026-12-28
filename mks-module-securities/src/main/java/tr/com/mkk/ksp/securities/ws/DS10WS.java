package tr.com.mkk.ksp.securities.ws;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_API_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_XML_RESULT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VALUE;

import java.util.Date;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.orm.City;
import tr.com.mkk.ksp.account.orm.Country;
import tr.com.mkk.ksp.account.orm.County;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeFormat;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPParameterConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.common.intface.KspServiceParamConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.OnlineService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.BaseConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.securities.internal.DarphaneConstants;
import tr.com.mkk.ksp.securities.orm.EmtiaTransform;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Securities)
public class DS10WS {
	
	private static final String SERVICE_PARAM_RESPONSE = "response";
	private static final String SERVICE_PARAM_REQUEST_INFORMATION_LIST = "requestInformationList";
	private static final String SERVICE_PARAM_REQUEST_INFORMATION = "requestInformation";
	
	DS10WS() {}
	
	@OnlineService
	@MksService(serviceName = MksServiceEnum.OI_SECURITIES_GET_PYSCL_DEL_REQUEST_RETURN)
	public static SP pysclDelRequestReturn(SP spIn) throws KSPException {
		SP resultSP = getPysclDelRequestReturn(spIn);
		
		if( spIn.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
			return resultSP;
		}
		
		String serviceXmlResult = resultSP.convert2ServiceXml(SERVICE_PARAM_RESPONSE, "ds");
		return new SP().put(PARAM_KEY_XML_RESULT, serviceXmlResult);
		
	}
	
	
	public static SP getPysclDelRequestReturn(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			String requestStat = spIn.getAsString(KSPParameterConstants.PARAM_KEY_REQUEST_STAT);
			String requestDateStr = spIn.getAsString(KSPParameterConstants.PARAM_KEY_REQUEST_DATE);
			
			Date requestDate = MKKDateTimeUtil.parseAsDate(requestDateStr, MKKDateTimeFormat.MKKDate);
			
			MKKDateTime sysdate = new MKKDateTime();
			
			int paramHour = Integer.parseInt(CacheUtil.getGeneralParamValue(DarphaneConstants.GP_PYSCL_DEL_REQ_FIRST_HOUR, "0"));
			
			if( sysdate.getTime().compareTo(requestDate) == 0 && sysdate.getHour()<paramHour) {
				throw new KSPException(ErrorConstants.DS015_errorCode,"DS015: Güncel tarih için sorgu yapılıyorsa {0} saatten önce sorgulama yapılamaz.",new String[] {String.valueOf(paramHour)});
			}

			Session session = HibernateUtil.getSession();
			
			String opStatCondition;
			
			if(StringUtils.equals(requestStat, KSPConstants.OP_STAT_ONAY))
				opStatCondition = "(ef.opStat = :opStatIG or ef.opStat = :opStatON) ";
			else
				opStatCondition = "ef.opStat = :opStat";
			
			@SuppressWarnings("unchecked")
			Query<EmtiaTransform> query = session.createQuery("select ef from  EmtiaTransform ef where trunc(ef.requestDate) = to_date(:requestDate,'YYYYMMDD') and " + opStatCondition);
			if(StringUtils.equals(requestStat, KSPConstants.OP_STAT_ONAY)) {
				query.setParameter("opStatIG", KSPConstants.OP_STAT_ILK_GIRIS);
				query.setParameter("opStatON", requestStat);
			}else
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_OP_STAT, requestStat);
			query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_REQUEST_DATE, requestDateStr);

			List<EmtiaTransform> resultList = query.list();
			
			if(resultList.isEmpty())
				throw new KSPException(ErrorConstants.RP007_errorCode,"RP007 Sorgu sonucu kayıt yoktur");

			SP infoSP = new SP();
			SP contentSP = new SP();
			Isin isin = null;
			int index = 0;
			String opStat;
			for(EmtiaTransform emtiaTransform : resultList) {
				infoSP.clear();
				opStat = Tools.defaultEmptyIfNull(emtiaTransform.getOpStat());
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ORDER_ID, Tools.defaultEmptyIfNull(emtiaTransform.getOrderId()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_REQUEST_STAT, StringUtils.equals(opStat, KSPConstants.OP_STAT_ILK_GIRIS) ? KSPConstants.OP_STAT_ONAY : opStat);
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ID_NO, Tools.defaultEmptyIfNull(emtiaTransform.getIdNo()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_FIRST_NAME, Tools.defaultEmptyIfNull(emtiaTransform.getFirstName()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_LAST_NAME, Tools.defaultEmptyIfNull(emtiaTransform.getLastName()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_TITLE, Tools.defaultEmptyIfNull(emtiaTransform.getTitle()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_DELIVERY_METHOD, Tools.defaultEmptyIfNull(emtiaTransform.getDeliveryMethod()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ADDRESS, Tools.defaultEmptyIfNull(emtiaTransform.getAddress()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_COUNTY, emtiaTransform.getCountyCodeOid()!=null ? CacheHelper.getCacheByOid(emtiaTransform.getCountyCodeOid(), County.class).getCountyCode():"");
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_CITY,  emtiaTransform.getCityCodeOid()!=null ? CacheHelper.getCacheByOid(emtiaTransform.getCityCodeOid(), City.class).getCityCode():"");
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_COUNTRY,  emtiaTransform.getCountryCodeOid()!=null ? CacheHelper.getCacheByOid(emtiaTransform.getCountryCodeOid(), Country.class).getCountryCode():"");
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_MOBILE, Tools.defaultEmptyIfNull(emtiaTransform.getMobile()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_EMAIL, Tools.defaultEmptyIfNull(emtiaTransform.getEmail()));
				isin = session.get(IsinsMic.class,emtiaTransform.getIsinMicOid()).getIsin();
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ISIN, isin.getIsin());
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_ISIN_DESC, Tools.defaultEmptyIfNull(isin.getIsinDesc()));
				infoSP.put(KspServiceParamConstants.SERVICE_KEY_REQUEST_AMOUNT, emtiaTransform.getRequestAmount());

				if (spIn.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
					contentSP.put(SERVICE_PARAM_REQUEST_INFORMATION, index, PARAM_KEY_VALUE, infoSP);
				} else {
					contentSP.putTableCell(SERVICE_PARAM_REQUEST_INFORMATION, index,SERVICE_PARAM_REQUEST_INFORMATION,infoSP);
				}
				
				index++;
			}

			if (spIn.getAsStringNotFound(PARAM_KEY_API_TYPE).equals(BaseConstants.REST_API_TYPE)) {
				spOut.put(SERVICE_PARAM_REQUEST_INFORMATION_LIST, contentSP);
			} else {
				spOut.putTableCell(SERVICE_PARAM_REQUEST_INFORMATION_LIST, 0, SERVICE_PARAM_REQUEST_INFORMATION_LIST, contentSP);
			}
			spOut.put(KspServiceParamConstants.SERVICE_KEY_REQUEST_DATE, requestDateStr);
			spOut.put(KspServiceParamConstants.SERVICE_KEY_REQUEST_COUNT, index);
			spOut.put(KspServiceParamConstants.SERVICE_KEY_RESPONSE_CODE, ErrorConstants._0000_errorCode);
			spOut.put(KspServiceParamConstants.SERVICE_KEY_RESPONSE_DESC, "Başarılı");			

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.ERROR, "DS10WS >> getPysclDelRequstReturn error occured: ", e);
			ExceptionHandler.throwException(e);			
		}
		return spOut;
	}

}