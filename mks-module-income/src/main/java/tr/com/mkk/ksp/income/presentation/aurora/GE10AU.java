/*
 * Created on Jul 27, 2004
 *
 */
package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.Iterator;
import java.util.List;
import java.util.Objects;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.income.GE10;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDef;
import tr.com.mkk.ksp.income.orm.IncomeSegment;
import tr.com.mkk.ksp.income.orm.IncomeType;
import tr.com.mkk.ksp.income.orm.StockService;

/**
 * Gelir Tanımlanması ekranı
 */
public class GE10AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_LIST_INCOME_SEGMENTS_AS_COMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_LIST_INCOME_SEGMENTS_AS_COMBO)
	public static CSBag listIncomeSegments(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query segmentQuery = session.createQuery("select incseg from IncomeSegment incseg ");
			List segmentList = segmentQuery.list();
			for (int i = 0; i < segmentList.size(); i++) {
				IncomeSegment incomeSegment = (IncomeSegment) segmentList.get(i);
				outBag.put("LIST", i, 0, incomeSegment.getObjid());
				outBag.put("LIST", i, 1, incomeSegment.getSegmentCode());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_INCOME_TYPE_ASCOMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_INCOME_TYPE_ASCOMBO)
	public static CSBag listIncomeType(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query typeQuery = session.createQuery("select it from IncomeType it order by it.incomeTypeCode ");
			List typeList = typeQuery.list();
			for (int i = 0; i < typeList.size(); i++) {
				IncomeType incomeType = (IncomeType) typeList.get(i);
				outBag.put("LIST", i, 0, incomeType.getIncomeType());
				outBag.put("LIST", i, 1, incomeType.getIncomeType() + "-" + incomeType.getIncomeTypeDesc());
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_INCOME_DEF, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_INCOME_DEF)
	public static CSBag bringIncomeDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		String incomeOid = inBag.get("INCOME_OID").toString();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			IncomeDef incomeDef = session.get(IncomeDef.class, incomeOid);

			outBag.put("INCOME_CODE", incomeDef.getIncomeCode());
			outBag.put("INCOME_EXP", incomeDef.getIncomeDesc());
			outBag.put("INCOME_TYPE", incomeDef.getIncomeTypeOid());
			outBag.put("MBR_CLASS", IncomeUtil.getMbrClassCode(incomeDef.getMbrClassOid()));
			outBag.put("MBR_TYPE", IncomeUtil.getMbrTypeCode(incomeDef.getMbrTypeOid()));
			outBag.put("SEC_TYPE", incomeDef.getSecClassCode());
			outBag.put("ID_TYPE", incomeDef.getGercekTuzel());
			outBag.put("ACC_PERIOD", incomeDef.getCalcPeriod());
			outBag.put("ACC_DATE", incomeDef.getCalcDate());
			outBag.put("INCOME_SEGMENT", incomeDef.getIncomeSegOid());
			outBag.put("BSMV", incomeDef.getBsmv());
			outBag.put("SEC_KIND", incomeDef.getSecKind());		
			outBag.put("STOCK_SERVICE_OID",Objects.nonNull(incomeDef.getStockService()) ? incomeDef.getStockService().getObjid() : "");
			
			if (incomeDef.getBsmv().equals("1"))
				outBag.put("BSMV_NO", "0");
			else
				outBag.put("BSMV_NO", "1");

			outBag.put("STOPAJ", incomeDef.getStopaj());
			if (incomeDef.getStopaj().equals("1"))
				outBag.put("STOPAJ_NO", "0");
			else
				outBag.put("STOPAJ_NO", "1");

			outBag.put("DAMGA_VERGISI", incomeDef.getDamgaVergisi());
			if (incomeDef.getDamgaVergisi().equals("1")) {
				outBag.put("DAMGA_VERGISI_NO", "0");
			}
			else {
				outBag.put("DAMGA_VERGISI_NO", "1");
			}
			outBag.put("TALI_ACC_NO", incomeDef.getTaliAccNo());
			outBag.put("DETAIL_ACC_NO", incomeDef.getDetailAccNo());
			outBag.put("PERS_ACC_NO", incomeDef.getPersAccNo());
			outBag.put("INC_ACC_DESC", incomeDef.getIncAccDesc());
			outBag.put("INC_SUB_TYPE", incomeDef.getIncSubType());
			outBag.put("OPEN_CLOSE_FLAG", incomeDef.getOpenCloseFlag());

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_INCOME_DEF_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_INCOME_DEF_LIST)
	public static CSBag bringIncomeDefList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef as id order by id.incomeDesc");
			Iterator it = query.iterate();

			int index = 0;
			while (it.hasNext()) {
				IncomeDef incomeDef = (IncomeDef) it.next();
				outBag.put("INCOME_TABLE", index, "OID", incomeDef.getObjid());
				outBag.put("INCOME_TABLE", index, "INCOME_CODE", incomeDef.getIncomeCode());
				outBag.put("INCOME_TABLE", index, "INCOME_EXP", incomeDef.getIncomeDesc());
				outBag.put("INCOME_TABLE", index, "INCOME_TYPE", incomeDef.getIncomeTypeOid());
				outBag.put("INCOME_TABLE", index, "INCOME_SEGMENT", IncomeUtil.getIncomeSegment(incomeDef.getIncomeSegOid()));

				String accPeriod = incomeDef.getCalcPeriod();
				if (accPeriod.equals(KSPConstants.GUNLUK))
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Günlük");
				else if (accPeriod.equals(KSPConstants.AYLIK))
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Aylık");
				else if (accPeriod.equals(KSPConstants.UC_AYLIK))
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Üç Aylık");
				else if (accPeriod.equals(KSPConstants.YILLIK))
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Yıllık");
				else if (accPeriod.equals(KSPConstants.BIR_DEFALIK))
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Bir Defalık");

				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_INCOME_DEFLIST_ASCOMBO, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_INCOME_DEFLIST_ASCOMBO)
	public static CSBag bringIncomeDefListAsCombo(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select id from IncomeDef as id order by id.incomeCode");
			Iterator it = query.iterate();

			int index = 0;

			outBag.put("INCOME_COMBO", index, 0, "0");
			outBag.put("INCOME_COMBO", index, 1, "Hepsi");
			index++;
			while (it.hasNext()) {
				IncomeDef incomeDef = (IncomeDef) it.next();
				outBag.put("INCOME_COMBO", index, 0, incomeDef.getObjid());
				outBag.put("INCOME_COMBO", index, 1, incomeDef.getIncomeCode() + "-" + incomeDef.getIncomeDesc());

				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_SAVE_INCOME_DEF)
	public static CSBag saveIncomeDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			SP spMessage = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.PURPOSE_NEW);
			spIn.putAll(spMessage);
			GE10.saveIncomeDef(spIn);
			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {

			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_UPDATE_INCOME_DEF)
	public static CSBag updateIncomeDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			SP spMessage = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.PURPOSE_UPDATE);
			spIn.putAll(spMessage);
			GE10.updateIncomeDef(spIn);
			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_DELETE_INCOME_DEF)
	public static CSBag deleteIncomeDef(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		spIn.impose(inBag.expose());
		try {
			SP spMessage = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, IncomeConstants.PURPOSE_DELETE);
			spIn.putAll(spMessage);
			GE10.deleteIncomeDef(spIn);
			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {
			handleException(e);
		}
		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_GET_STOCK_SERVICE_LIST)
	public static CSBag getStockServiceList(CSBag inBag) throws CSException {
			CSBag outBag = new CSBag();

			Session session = null;
			try {
				session = HibernateUtil.getSession();
				Query<StockService> stockServiceQuery = session.createQuery("select ss from StockService ss ");
				List<StockService> stockServiceList = stockServiceQuery.list();
				for (int i = 0; i < stockServiceList.size(); i++) {
					StockService stockService = stockServiceList.get(i);
					outBag.put("LIST", i, 0, stockService.getObjid());
					outBag.put("LIST", i, 1, stockService.getStockServiceCode() + "-" + stockService.getStockServiceDesc());
					
				}
			}
			catch (Exception e) {
				handleException(e);
			}
			
			return outBag;
		}
}
