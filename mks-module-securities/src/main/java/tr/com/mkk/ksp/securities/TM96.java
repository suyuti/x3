package tr.com.mkk.ksp.securities;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.SettlementCalendarUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.IsinParamMappingUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesUtil;
import tr.com.mkk.ksp.securities.orm.Isin;
import tr.com.mkk.ksp.securities.orm.IsinsMic;
import tr.com.mkk.ksp.securities.orm.SecType;

@Component(name = MksComponent.Securities)
public class TM96 {

	/**
	 * <b>Servis adi: </b>TM96_YATIRIM_FONU_VADE_TARIHI_KONTROL_BATCH <br>
	 * <b>Amac: </b> <br>
	 * <b>Spect:https://confluence.mkk.com.tr/pages/viewpage.action?pageId= 11698934 </b> <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>-
	 * 
	 * @param
	 * @return
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.TM96_YATIRIM_FONU_VADE_TARIHI_KONTROL_BATCH)
	public SP process(SP spIn) throws KSPException {
		SP notifSp = new SP();
		
		String oldSecStat = "";
		String vadeTarihi4Once = "";
		String vadeTarihi5Once = "";
		StringBuilder queryBuilder = new StringBuilder();
		queryBuilder.append("    select                                                       ");
		queryBuilder.append("             im, st                                              ");
		queryBuilder.append("      from                                                       ");
		queryBuilder.append("             SecType st,                                         ");
		queryBuilder.append("             SecClasses sc,                                      ");
		queryBuilder.append("             IsinsMic im                                         ");
		queryBuilder.append("     where                                                       ");
		queryBuilder.append("             im.isin.detClassCode = st.secTypeCode               ");
		queryBuilder.append("       and   sc.objid = st.secClassCodeOid                       ");
		queryBuilder.append("       and   sc.secClassCode = 'Fon'                             ");
		queryBuilder.append("       and   im.secStat = 'Y'                                    ");
		queryBuilder.append("       and   im.isin.vadesi > to_Date(:vadeTarihi1,'yyyyMMdd')   ");
		queryBuilder.append("       and   im.isin.vadesi <= to_Date(:vadeTarihi2,'yyyyMMdd')  ");
		
		try {

			String today = new MKKDateTime(true).toDateString();

			vadeTarihi4Once = SettlementCalendarUtil.getSettlementDateNdayBeforeAfter(today, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI, KSPConstants.NDAY_BEFORE, 4);
			vadeTarihi5Once = SettlementCalendarUtil.getSettlementDateNdayBeforeAfter(today, KSPConstants.MICS_XIST, KSPConstants.HISSE_SENEDI_PIYASASI, KSPConstants.NDAY_BEFORE, 5);

			Session session = HibernateUtil.getSession();
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("vadeTarihi1", vadeTarihi5Once);
			query.setParameter("vadeTarihi2", vadeTarihi4Once);
			List<Object[]> list1 = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, list1.size());

			for (int i = 0; i < list1.size(); i++) {

				Object[] objs = list1.get(i);

				SecType st = (SecType) objs[1];

				IsinsMic isinmic = (IsinsMic) objs[0];
				oldSecStat = isinmic.getSecStat();
				isinmic.setSecStat(KSPConstants.PASIF);
				EntityUtil.saveOrUpdateEntity(isinmic);

				SP tempSP = new SP();
				tempSP.put("ISIN_MIC_OID", isinmic.getObjid());
				tempSP.put("MSG_ID_OID", spIn.getAsString("MESSAGE_OID"));
				tempSP.put("LOG_FIELD_NAME", IsinParamMappingUtil.FIELD_SEC_STAT);
				tempSP.put("OLD_VALUE", oldSecStat);
				tempSP.put("NEW_VALUE", KSPConstants.PASIF);
				tempSP.setServiceName(MksServiceEnum.CREATE_ISINS_IMICS_OP_LOG);
				ServiceExecuter.execute(tempSP);

				notifSp.putAll(spIn);
				Isin isin = (isinmic.getIsin());

				notifSp.put("ISIN", isin.getIsin());
				notifSp.put("DET_CLASS_CODE", isin.getDetClassCode());
				notifSp.put("SEC_TYPE_DESC", st.getSecTypeDesc());
				if (isin.getExportDate() != null)
					notifSp.put("EXP_DATE", isin.getExportDate().toString());
				
				notifSp.put("VADESI", isin.getVadesi());
				SecuritiesUtil.call_NOTIFICATION(notifSp, "1", ErrorConstants._0000_errorCode, "İşlem başarılı olarak gerçekleştirilmiştir.");
			}
			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return null;
	}
}