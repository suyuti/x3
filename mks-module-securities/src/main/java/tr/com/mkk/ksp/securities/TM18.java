/*
 * Created on Jan 2, 2004
 *
 */
package tr.com.mkk.ksp.securities;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CSV_ROW;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_CODE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ENDEKS_VALUE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_EXCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_KOD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_CHANNEL;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ORDER_INDEX;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SERI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TAKAS_GRUP_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_TYPE;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.IsinEndeks;

/**
 * ISIN-ENDEKS bilgilerinin iletilmesi
 */
@Component(name = MksComponent.Securities)
public class TM18 {

	private static final String ERROR_CODE_INDEX_CANNOT_SMALLER_THAN_ZERO = "Endeks Kodu değeri 0'dan küçük olamaz.";
	
	/**
	 * <b>Servis adi: </b>SECURITIES_UPDATE_ISIN_ENDEKS <br>
	 * <b>Amac: </b>Kıymet isin endex bilgilerinin güncellenmesi işlemini
	 * gerçekleştirir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MIC, ENDEKS_CODE, ISIN_MIC_OID, ENDEKS_OID <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_UPDATE_ISIN_ENDEKS)
	public SP updateIsinEndeks(SP spin) throws KSPException {

		Session session = null;

		try {
			session = HibernateUtil.getSession();

			SP micEndeksSP = new SP();
			micEndeksSP.setServiceName(MksServiceEnum.SECURITIES_GET_MIC_ENDEKS);
			micEndeksSP.put(PARAM_KEY_MIC, spin.getAsString(PARAM_KEY_MIC));
			micEndeksSP.put(PARAM_KEY_ENDEKS_CODE, spin.getAsString(PARAM_KEY_ENDEKS_CODE));

			micEndeksSP = ServiceExecuter.execute(micEndeksSP);
			if (micEndeksSP.isEmpty())
				throw new KSPException(ErrorConstants.H069_errorCode, "Endeks kodu, MIC kodu için tanmlı olmalıdır. Hata kodu= “H069”");

			SP isinEndeksSP = new SP();
			isinEndeksSP.put(PARAM_KEY_ENDEKS_CODE, spin.getAsString(PARAM_KEY_ENDEKS_CODE));
			isinEndeksSP.put(PARAM_KEY_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));

			IsinEndeks isinEndeks = SecuritiesUtil.getIsinEndeksDefinedSP(isinEndeksSP);

			if (isinEndeks == null)
				throw new KSPException(ErrorConstants.H070_errorCode, "ISIN+MIC+Endeks koduna ait ISIN-ENDEKS listesinde kayıt olmalıdır");

			EntityUtil.lockObjectWithNoWaitByServiceCall(isinEndeks);
			isinEndeks.setIsinMicOid(spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			isinEndeks.setEndeksOid(spin.getAsString(PARAM_KEY_ENDEKS_OID));

			session.update(isinEndeks);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_DELETE_ISIN_ENDEKS <br>
	 * <b>Amac: </b>Kıymet isin endex bilgilerinin silinmesi işlemini
	 * gerçekleştirir. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>ENDEKS_CODE, ISIN_MIC_OID <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_DELETE_ISIN_ENDEKS)
	public SP deleteIsinEndeks(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			SP isinEndeksSP = new SP();
			isinEndeksSP.put(PARAM_KEY_ENDEKS_CODE, spin.getAsString(PARAM_KEY_ENDEKS_CODE));
			isinEndeksSP.put(PARAM_KEY_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));

			IsinEndeks isinEndeks = SecuritiesUtil.getIsinEndeksDefinedSP(isinEndeksSP);

			if (isinEndeks == null)
				throw new KSPException(ErrorConstants.H070_errorCode, "ISIN+MIC+Endeks koduna ait ISIN-ENDEKS listesinde kayıt olmalıdır");

			EntityUtil.lockObjectWithNoWaitByServiceCall(isinEndeks);
			isinEndeks.setOpStat(SecuritiesConstants.STAT_IPTAL);
			isinEndeks.setCancelMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
			isinEndeks.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.update(isinEndeks);
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * işlemler yapılmadan önce gelen değerlerin kontrolü yapılır
	 * 
	 * @param spin
	 * @throws KSPException
	 */
	public static void validator(SP spin) throws KSPException {

		if (spin.get(PARAM_KEY_ISIN) == null) {
			throw new KSPException(ErrorConstants.TM415_errorCode, "ISIN bilgisi girilmelidir.");
		}
		else if (spin.get(PARAM_KEY_ISIN_MIC_OID) == null) {
			throw new KSPException(ErrorConstants.TM450_errorCode, "Döviz Kodu girilmelidir.");
		}
		else if (spin.get(PARAM_KEY_MIC) == null) {
			throw new KSPException(ErrorConstants.TM451_errorCode, "Borsa bilgisi girilmelidir.");
		}
		else if (spin.get(PARAM_KEY_ENDEKS_CODE) == null) {
			throw new KSPException(ErrorConstants.TM424_errorCode, "Takas Kodu girilmelidir.");
		}
	}

	/**
	 * <b>Servis adi: </b>SECURITIES_SAVE_ISIN_ENDEKS <br>
	 * <b>Amac: </b>Kıymet isin endeks ekleme işlemini gerçekleştiren servistir.
	 * <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MIC, ENDEKS_CODE,ISIN_MIC_OID, ENDEKS_OID <br>
	 * <b>Output:</b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.SECURITIES_SAVE_ISIN_ENDEKS)
	public SP saveIsinEndeks(SP spin) throws KSPException {


		try {
			Session session = HibernateUtil.getSession();

			SP micEndeksSP = new SP();
			micEndeksSP.setServiceName(MksServiceEnum.SECURITIES_GET_MIC_ENDEKS);
			micEndeksSP.put(PARAM_KEY_MIC, spin.getAsString(PARAM_KEY_MIC));
			micEndeksSP.put(PARAM_KEY_ENDEKS_CODE, spin.getAsString(PARAM_KEY_ENDEKS_CODE));
			micEndeksSP = ServiceExecuter.execute(micEndeksSP);

			if (!(micEndeksSP.existsKey(PARAM_KEY_ENDEKS_OID)))
				throw new KSPException(ErrorConstants.H069_errorCode, "Endeks kodu, MIC kodu için tanmlı olmalıdır. Hata kodu= “H069”");

			SP isinEndeksSP = new SP();
			isinEndeksSP.put(PARAM_KEY_ENDEKS_CODE, spin.getAsString(PARAM_KEY_ENDEKS_CODE));
			isinEndeksSP.put(PARAM_KEY_ISIN_MIC_OID, spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			isinEndeksSP.put(PARAM_KEY_OP_STAT, SecuritiesConstants.STAT_GIRIS);
			isinEndeksSP = SecuritiesUtil.getIsinEndeksDefined(isinEndeksSP);

			if (isinEndeksSP.existsKey(PARAM_KEY_ENDEKS_OID))
				throw new KSPException(ErrorConstants.H081_errorCode, "ISIN+MIC+Endeks koduna ait ISIN-ENDEKS listesinde kayıt olmamalıdır");

			IsinEndeks isinEndeks = new IsinEndeks();

			isinEndeks.setIsinMicOid(spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
			isinEndeks.setEndeksOid(micEndeksSP.getAsString(PARAM_KEY_ENDEKS_OID));
			isinEndeks.setOpStat(SecuritiesConstants.STAT_GIRIS);
			isinEndeks.setImkbDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("TARIH")));
			isinEndeks.setMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
			isinEndeks.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(isinEndeks);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.SECURITIES_TM18_PROCESS_CSV, queueName = "SECURITIES_QUEUE")
	public SP processCSV(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			SP isinmic = new SP();
			isinmic.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			isinmic.put(PARAM_KEY_EXCH_CODE, spin.getAsString(PARAM_KEY_KOD));
			isinmic.put(PARAM_KEY_TAKAS_GRUP_CODE, spin.getAsString(PARAM_KEY_SERI));
			isinmic = ServiceExecuter.execute(isinmic);
			if (!isinmic.existsKey(PARAM_KEY_ISIN_MIC_OID))
				throw new KSPException(ErrorConstants.H001_errorCode, "MIC Kodu + ISIN kodu tanımlı olmalıdır.");

			SP validateIsinMic = new SP();
			validateIsinMic.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			validateIsinMic.put(PARAM_KEY_ISIN_MIC_OID, isinmic.getAsString(PARAM_KEY_ISIN_MIC_OID));
			validateIsinMic.put(PARAM_KEY_USER_TYPE, spin.getAsString(PARAM_KEY_SENDER_TYPE));
			validateIsinMic.put(PARAM_KEY_MSG_TYPE, spin.getAsString(PARAM_KEY_TYPE));
			validateIsinMic.put(PARAM_KEY_MSG_FUNCTION, spin.getAsString(PARAM_KEY_PURPOSE));
			ServiceExecuter.execute(validateIsinMic);

			String endeksOid = "";
			String endeksCode = "";
			String endeksValue = "";
			ArrayList<String> endeksOidList = new ArrayList<>();
			for (int k = 0; k < spin.getSize(PARAM_KEY_ENDEKS_TABLE); k++) {
				endeksOid = spin.getAsString(PARAM_KEY_ENDEKS_TABLE, k, PARAM_KEY_ENDEKS_CODE_OID);
				endeksCode = spin.getAsString(PARAM_KEY_ENDEKS_TABLE, k, PARAM_KEY_ENDEKS_CODE);
				endeksValue = spin.getAsString(PARAM_KEY_ENDEKS_TABLE, k, PARAM_KEY_ENDEKS_VALUE);
				endeksOidList.add(endeksOid);
				BigDecimal endeksV = null;
				
				try {
					if (endeksValue.equals(""))
						throw new KSPException(ErrorConstants.TM681_errorCode, ERROR_CODE_INDEX_CANNOT_SMALLER_THAN_ZERO);
					endeksV = new BigDecimal(endeksValue);
				}
				catch (Exception e) {
					throw new KSPException(ErrorConstants.TM681_errorCode, ERROR_CODE_INDEX_CANNOT_SMALLER_THAN_ZERO);
				}
				
				if (endeksV.compareTo(new BigDecimal(0)) < 0)
					throw new KSPException(ErrorConstants.TM681_errorCode, ERROR_CODE_INDEX_CANNOT_SMALLER_THAN_ZERO);
				else if (endeksV.compareTo(new BigDecimal(0)) == 0) {
					SP isinEndeks = new SP();
					isinEndeks.put(PARAM_KEY_ENDEKS_CODE, endeksCode);
					isinEndeks.put(PARAM_KEY_ISIN_MIC_OID, isinmic.getAsString(PARAM_KEY_ISIN_MIC_OID));

					IsinEndeks isnEndks = SecuritiesUtil.getIsinEndeksDefinedSP(isinEndeks);
					if (isnEndks != null) {

						EntityUtil.lockObjectWithNoWaitByServiceCall(isnEndks);
						isnEndks.setOpStat(SecuritiesConstants.STAT_IPTAL);
						isnEndks.setCancelMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
						isnEndks.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						EntityUtil.saveOrUpdateEntity(isnEndks);
					}
				}
				else if (endeksV.compareTo(new BigDecimal(0)) > 0) {
					SP isinEndeks = new SP();
					isinEndeks.put(PARAM_KEY_ENDEKS_CODE, endeksCode);
					isinEndeks.put(PARAM_KEY_ISIN_MIC_OID, isinmic.getAsString(PARAM_KEY_ISIN_MIC_OID));
					isinEndeks.put("OP_STAT", SecuritiesConstants.STAT_GIRIS);
					isinEndeks = SecuritiesUtil.getIsinEndeksDefined(isinEndeks);
					if (!isinEndeks.existsKey(PARAM_KEY_ENDEKS_OID)) {
						IsinEndeks isnEndks = new IsinEndeks();
						isnEndks.setIsinMicOid(isinmic.getAsString(PARAM_KEY_ISIN_MIC_OID));
						isnEndks.setEndeksOid(endeksOid);
						isnEndks.setOpStat(SecuritiesConstants.STAT_GIRIS);
						isnEndks.setImkbDate(MKKDateTimeUtil.parseMKKDateFormattedString(spin.getAsString("TARIH")));
						isnEndks.setMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
						isnEndks.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						EntityUtil.saveOrUpdateEntity(isnEndks);
					}
				}
			}
			session.flush();

			if (spin.getAsString("ENDEKS_CLEAN").equals("Y")) {
				String queryStr = "";
				queryStr += "select isen from IsinEndeks isen where isen.opStat = :opStat ";
				if (!endeksOidList.isEmpty())
					queryStr += "and isen.endeksOid not in ( :endeksOidList ) ";
				
				Query<IsinEndeks> query = session.createQuery(queryStr);
				query.setParameter("opStat", SecuritiesConstants.STAT_GIRIS);
				query.setParameter("endeksOidList", endeksOidList);
				List<IsinEndeks> list = query.list();
				for (int m = 0; m < list.size(); m++) {
					IsinEndeks isnEndks =  list.get(m);
					EntityUtil.lockObjectWithNoWaitByServiceCall(isnEndks);
					
					isnEndks.setOpStat(SecuritiesConstants.STAT_IPTAL);
					isnEndks.setCancelMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
					isnEndks.setRecordStatus(KSPConstants.STATUS_ACTIVE);
					EntityUtil.saveOrUpdateEntity(isnEndks);
				}
				session.flush();

				if (StringUtils.isNotBlank(spin.getAsString(PARAM_KEY_ISIN_MIC_OID))) {
					queryStr = "select isen from IsinEndeks isen where isen.opStat = :opStat and isen.isinMicOid != :isinMicOid ";
					Query<IsinEndeks> queryIsin = session.createQuery(queryStr);
					queryIsin.setParameter("opStat", SecuritiesConstants.STAT_GIRIS);
					queryIsin.setParameter("isinMicOid", spin.getAsString(PARAM_KEY_ISIN_MIC_OID));
					List<IsinEndeks> listIsin = queryIsin.list();
					for (int m = 0; m < listIsin.size(); m++) {
						IsinEndeks isnEndks =  listIsin.get(m);
						EntityUtil.lockObjectWithNoWaitByServiceCall(isnEndks);
						
						isnEndks.setOpStat(SecuritiesConstants.STAT_IPTAL);
						isnEndks.setCancelMsgIdOid(spin.getAsString(PARAM_KEY_MESSAGE_OID));
						isnEndks.setRecordStatus(KSPConstants.STATUS_ACTIVE);
						EntityUtil.saveOrUpdateEntity(isnEndks);
					}
					session.flush();
				}

			}
			SecuritiesUtil.call_NOTIFICATIONInNewTx(spin, spin.getAsString(PARAM_KEY_ORDER_INDEX), ErrorConstants._0000_errorCode,
					"İşlem başarılı olarak gerçekleştirilmiştir.");

			if (spin.existsKey(PARAM_KEY_MSG_CHANNEL))
				if (spin.getAsString(PARAM_KEY_MSG_CHANNEL).equals(SecuritiesConstants.MSG_CHANNEL_CSV)) {
					String csvRow = spin.getAsString(PARAM_KEY_CSV_ROW);
					SecuritiesUtil.createCSVLog(spin.getAsString(PARAM_KEY_MESSAGE_OID), spin.getAsString(PARAM_KEY_ORDER_INDEX), csvRow,
							ErrorConstants._0000_errorCode, true);
				}
		}
		catch (Exception e) {
			SecuritiesUtil.call_NOTIFICATIONInNewTx(spin, spin.getAsString(PARAM_KEY_ORDER_INDEX), new KSPException(e).getCode(), new KSPException(e).getMessage());
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
}