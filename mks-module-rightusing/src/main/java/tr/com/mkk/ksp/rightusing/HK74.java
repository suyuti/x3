package tr.com.mkk.ksp.rightusing;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.EngineIsinsMic;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author yyilmaz
 * @see
 */

@Component(name = MksComponent.RightUsing)
public class HK74 {
	/**
	 * <b>Servis adi: </b>HK74_PROCESS <br>
	 * <b>Amac: </b> HK74 Sermaye Azaltım Kontrolü <br>
	 * <b>Spect: </b>
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=18940159 <br>
	 * <b>Input: </b>- <br>
	 * <b>Output: </b>-
	 * 
	 * @param spin girdi parametrelerini tutan SP nesnesi
	 * @return spout Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.HK74_PROCESS)
	public SP process(SP spin) throws KSPException {

		SP spout = new SP();

		Session session = null;
		List list = null;
		Query<?> query = null;
		int orderSum = 0;
		try {
			session = HibernateUtil.getSession();


			String today = new MKKDateTime(true).toDateString();

			// Sermaye azaltım kayıtlarına ait ISIN lar bulunur.

			query = session.createQuery(
					"select im,eim,secRuInfo from RightUsingInfo secRuInfo,RuInfoCapDecrease secRuCap,IsinsMic im,EngineIsinsMic eim  " +
							"where " +
							"( (secRuInfo.capIncDate=to_date(:date1, 'yyyymmdd') " +
							"and secRuInfo.opStat='ON' " +
							"and secRuInfo.objid=secRuCap.ruRefOid) " +
							"or " +
							"(secRuInfo.transDate=to_date(:date2, 'yyyymmdd') " +
							"and secRuInfo.opStat='OL' " +
							"and secRuInfo.objid=secRuCap.ruRefOid) ) " +
							"and secRuInfo.isinMicOid =im.objid " +
							"and eim.isinsMicsObjid = im.objid ");

			query.setParameter("date1", today);
			query.setParameter("date2", today);

			list = query.list();
			orderSum += list.size();
			isinsToPassive(list, session, spin);


			// ortaklıktan çıkarmaya ait ISIN lar bulunur.

			query = session.createQuery(
					"select im,eim,secRuInfo "
							+ "from RightUsingInfo secRuInfo,SecRuSqueezeOut secRuSquee,IsinsMic im,EngineIsinsMic eim  " +
							"where " +
							"secRuInfo.capIncDate=to_date(:date, 'yyyymmdd') " +
							"and secRuInfo.opStat='ON' " +
							"and secRuInfo.objid=secRuSquee.ruRefOid " +
							"and secRuInfo.isinMicOid =im.objid " +
							"and eim.isinsMicsObjid = im.objid ");

			query.setParameter("date", today);
			query.setParameter("date", today);

			list = query.list();
			orderSum += list.size();
			isinsToPassive(list, session, spin);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spout;
	}// end of method

	public static void isinsToPassive(List list, Session session, SP spin) throws KSPException {

		for (int i = 0; i < list.size(); i++) {
			Object[] rowList = (Object[]) list.get(i);

			// isins_mics tablosundaki kıymet durumu Pasif olarak güncellenir.
			IsinsMic im = (IsinsMic) rowList[0];
			im.setSecStat(KSPConstants.PASIF);

			/* ISIN_IMICS_OP_LOGS tablosuna kayıt atılır. */
			SP tempSP = new SP();
			tempSP.put("ISIN_MIC_OID", im.getObjid());
			tempSP.put("MSG_ID_OID", spin.getAsString("MESSAGE_OID"));
			tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
			tempSP.put("LOG_FIELD_NAME", "SEC_STAT");
			tempSP.put("OLD_VALUE", KSPConstants.AKTIF);
			tempSP.put("NEW_VALUE", KSPConstants.PASIF);
			ServiceExecuter.execute(tempSP);

			// engine_isins_mics tablosundaki kıymet durumu Pasif olarak
			// güncellenir.
			EngineIsinsMic eim = (EngineIsinsMic) rowList[1];
			eim.setSecStat(KSPConstants.PASIF);

			RightUsingInfo secRuInfo = (RightUsingInfo) rowList[2];

			session.update(im);
			session.update(eim);
			session.flush();

			// bildirim sistemine Hak Kullanım Ref. No (sec_ru_infos.ru_refno)
			// ve
			// ISIN (sec_ru_infos.isin_mic_oid ye ait ISIN bilgisi)
			// parametreleri ile kayıt atılır.

			spin.put("REF_NO", secRuInfo.getRefNo());
			spin.put("ISIN", im.getIsin().getIsin());

			RightUsingUtil.makeNotification(spin,
					ErrorConstants._0000_errorCode,
					"1", spin.getAsString("MESSAGE_OID"),
					spin.getAsString("SENDER_MEMBER"),
					spin.getAsString("PURPOSE"),
					KSPConstants.HAK_KULLANIM, "", true);
		}
	}
}