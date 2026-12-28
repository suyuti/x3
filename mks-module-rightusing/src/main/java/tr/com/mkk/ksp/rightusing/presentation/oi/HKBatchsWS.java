package tr.com.mkk.ksp.rightusing.presentation.oi;

import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_DURUM;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_DURUM_KODU;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_EK_TANIM;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_GELIS_ZAMANI;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_GERCEKLESEN_TALIMAT;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_HK_QUERY_RESULTS;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_ISLEM_ADI;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_ISLENMEYEN_KAYIT_SAYISI;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_KALAN_BAKIYE_SAYISI;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_KALAN_KAYIT_SAYISI;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_KALAN_KIYMET_SAYISI;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_KALAN_TALIMAT;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_KAYIT_SAYISI;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_MESAJ_KODU;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_SQL_REF;
import static tr.com.mkk.ksp.rightusing.internal.RightUsingConstants.JSON_PARAM_KEY_TOPLAM_TALIMAT;

import java.util.Arrays;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.exception.DaoException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.RestService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.Tools;
import tr.com.mkk.ksp.management.orm.QueryDef;

@Component(name = MksComponent.RightUsing)
public class HKBatchsWS {

	private static final List<String> GROUP_1 = Arrays.asList("HK_BATCH_01", "HK_023", "HK44_HKIPT", "HK44_HKIPH");
	private static final List<String> GROUP_2 = Arrays.asList("HK_18", "HK_20", "HK_22", "HK_26", "HK_44");
	private static final String GROUP_3 = "HK_TOPLU_SORGU";
	private static final String GROUP_4 = "EMKT_GUNSONU";
	private static final String GROUP_5 = "IK_18";
	private static final String GROUP_6 = "HK118_SORGU";
	
	@RestService(allowedChannelNames = KSPConstants.MSG_CHANNEL_STR_ZABBIX)
	@MksService(serviceName = MksServiceEnum.HK_QUERIES_BATCH_RESULTS)
	public SP hkQueriesBatchResults(SP spIn) throws KSPException {
		try {
			String sqlRef = spIn.get(JSON_PARAM_KEY_SQL_REF).toString();

			if (!(GROUP_1.contains(sqlRef) || GROUP_2.contains(sqlRef) || GROUP_3.equals(sqlRef) || GROUP_4.equals(sqlRef)
			        || GROUP_5.equals(sqlRef) || GROUP_6.equals(sqlRef)))
				throw new KSPException(ErrorConstants.HK203_errorCode, "Girilen sqlRef bu sürece dahil değildir.");

			return getHKQueryResult(sqlRef);
		}
		catch (Exception ex) {
			ExceptionHandler.throwException(ex);
		}
		
		return null;
	}

	@SuppressWarnings("unchecked")
	private static SP getHKQueryResult(String sqlRef) throws KSPException, DaoException {
		SP returnSP = new SP();
		
		Session session = HibernateUtil.getSession();

		List<?> responseList = session.createNativeQuery(getHKQuery(sqlRef)).list();
		
		int index = 0;
		for (Object[] response : (List<Object[]>) responseList) {

			if (GROUP_1.contains(sqlRef)) {
				
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_ISIN,                Tools.defaultIfEmpty(response[0], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_EK_TANIM,            Tools.defaultIfEmpty(response[1], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_TOPLAM_TALIMAT,      Tools.defaultIfEmpty(response[2], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_GERCEKLESEN_TALIMAT, Tools.defaultIfEmpty(response[3], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_KALAN_TALIMAT,       Tools.defaultIfEmpty(response[4], ""));
				
			}
			else if (GROUP_2.contains(sqlRef)) {
				
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_KALAN_KIYMET_SAYISI, Tools.defaultIfEmpty(response[0], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_KALAN_KAYIT_SAYISI,  Tools.defaultIfEmpty(response[1], ""));
				
			}
			else if (GROUP_3.equals(sqlRef)) {
				
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_ISLEM_ADI,               Tools.defaultIfEmpty(response[0], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_KALAN_KIYMET_SAYISI,     Tools.defaultIfEmpty(response[1], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_ISLENMEYEN_KAYIT_SAYISI, Tools.defaultIfEmpty(response[2], ""));
				
			}
			else if (GROUP_4.equals(sqlRef)) {
				
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_MESAJ_KODU,   Tools.defaultIfEmpty(response[0], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_GELIS_ZAMANI, Tools.defaultIfEmpty(response[1], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_DURUM,        Tools.defaultIfEmpty(response[2], ""));
				
			}
			else if (GROUP_5.equals(sqlRef)) {
				
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_ISIN,                Tools.defaultIfEmpty(response[0], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_KALAN_BAKIYE_SAYISI, Tools.defaultIfEmpty(response[1], ""));
	
			}
			else if (GROUP_6.equals(sqlRef)) {
				
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_DURUM_KODU,   Tools.defaultIfEmpty(response[0], ""));
				returnSP.putTableCell(JSON_PARAM_KEY_HK_QUERY_RESULTS, index, JSON_PARAM_KEY_KAYIT_SAYISI, Tools.defaultIfEmpty(response[1], ""));

			}

			index++;
		}
		
		return returnSP;
	}
	

	@SuppressWarnings("unchecked")
	private static String getHKQuery(String sqlRef) throws KSPException, DaoException {
		Session session = HibernateUtil.getSession();
		
		Query<QueryDef> hcQueryDef = session.createQuery("select qf from QueryDef qf where opStat = 'ON' and sqlStat = 'A' and sqlRef = :sqlRef");
		hcQueryDef.setParameter("sqlRef", sqlRef);

		List<QueryDef> hcQueryDefList = hcQueryDef.list();

		if (hcQueryDefList.isEmpty())
			throw new KSPException(ErrorConstants.HK204_errorCode, "Girilen sqlRef tanımlı değildir.");

		return HibernateUtil.clobToString(hcQueryDefList.get(0).getSqlQuery());
	}
	
}