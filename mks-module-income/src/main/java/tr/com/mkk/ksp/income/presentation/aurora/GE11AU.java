package tr.com.mkk.ksp.income.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.income.GE11;
import tr.com.mkk.ksp.income.internal.IncomeConstants;
import tr.com.mkk.ksp.income.internal.IncomeUtil;
import tr.com.mkk.ksp.income.orm.IncomeDefEntry;

/**
 * Gelir Tanımlanması Onay/İptal
 * 
 * @author scelik
 */
public class GE11AU extends AuroraScreenUI {

	/**
	 * serviceName: MKK_INCOME_BRING_INCOME_DEF_ENTRY_LIST
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_BRING_INCOME_DEF_ENTRY_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_INCOME_BRING_INCOME_DEF_ENTRY_LIST)
 public static CSBag bringIncomeDefEntryList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<IncomeDefEntry> query = session.createQuery("select ide from IncomeDefEntry ide " +
					"where ide.entryMsgIdOid is not null " +
					"and ide.opStat =:opStat " +
					"order by ide.incomeDesc");
			query.setParameter("opStat", inBag.get("OP_STAT").toString());
			
			int index = 0;
			List<IncomeDefEntry> incomeDefEntryList = query.list();
			 for (IncomeDefEntry incomeDefEntry : incomeDefEntryList )  {
				outBag.put("INCOME_TABLE", index, "OID", incomeDefEntry.getObjid());
				outBag.put("INCOME_TABLE", index, "INCOME_CODE", incomeDefEntry.getIncomeCode());
				outBag.put("INCOME_TABLE", index, "INCOME_EXP", incomeDefEntry.getIncomeDesc());
				outBag.put("INCOME_TABLE", index, "INCOME_TYPE", incomeDefEntry.getIncomeTypeOid());
				outBag.put("INCOME_TABLE", index, "INCOME_DEF_OID", incomeDefEntry.getIncomeDefOid());
				outBag.put("INCOME_TABLE", index, "INCOME_SEGMENT", IncomeUtil.getIncomeSegment(incomeDefEntry.getIncomeSegOid()));

				String accPeriod = incomeDefEntry.getCalcPeriod();
				if (accPeriod.equals(KSPConstants.GUNLUK)) {
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Günlük");
					outBag.put("INCOME_DETAIL_TABLE", index, "ACC_PERIOD", "Günlük");
				}
				else if (accPeriod.equals(KSPConstants.AYLIK)) {
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Aylık");
					outBag.put("INCOME_DETAIL_TABLE", index, "ACC_PERIOD", "Günlük");
				}
				else if (accPeriod.equals(KSPConstants.UC_AYLIK)) {
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Üç Aylık");
					outBag.put("INCOME_DETAIL_TABLE", index, "ACC_PERIOD", "Günlük");
				}
				else if (accPeriod.equals(KSPConstants.YILLIK)) {
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Yıllık");
					outBag.put("INCOME_DETAIL_TABLE", index, "ACC_PERIOD", "Günlük");
				}
				else if (accPeriod.equals(KSPConstants.BIR_DEFALIK)) {
					outBag.put("INCOME_TABLE", index, "ACC_PERIOD", "Bir Defalık");
					outBag.put("INCOME_DETAIL_TABLE", index, "ACC_PERIOD", "Günlük");
				}

				outBag.put("INCOME_DETAIL_TABLE", index, "OID", incomeDefEntry.getObjid());
				outBag.put("INCOME_DETAIL_TABLE", index, "INCOME_CODE", incomeDefEntry.getIncomeCode());
				outBag.put("INCOME_DETAIL_TABLE", index, "INCOME_EXP", incomeDefEntry.getIncomeDesc());
				outBag.put("INCOME_DETAIL_TABLE", index, "INCOME_TYPE", incomeDefEntry.getIncomeTypeOid());
				outBag.put("INCOME_DETAIL_TABLE", index, "INC_SUB_TYPE", incomeDefEntry.getIncSubType());
				outBag.put("INCOME_DETAIL_TABLE", index, "MBR_CLASS", IncomeUtil.getMbrClassCode(incomeDefEntry.getMbrClassOid()));
				outBag.put("INCOME_DETAIL_TABLE", index, "MBR_TYPE", IncomeUtil.getMbrTypeCode(incomeDefEntry.getMbrTypeOid()));
				outBag.put("INCOME_DETAIL_TABLE", index, "SEC_TYPE", incomeDefEntry.getSecClassCode());
				outBag.put("INCOME_DETAIL_TABLE", index, "ID_TYPE", incomeDefEntry.getGercekTuzel());
				outBag.put("INCOME_DETAIL_TABLE", index, "INCOME_SEGMENT", IncomeUtil.getIncomeSegment(incomeDefEntry.getIncomeSegOid()));
				outBag.put("INCOME_DETAIL_TABLE", index, "TALI_ACC_NO", incomeDefEntry.getTaliAccNo());
				outBag.put("INCOME_DETAIL_TABLE", index, "DETAIL_ACC_NO", incomeDefEntry.getDetailAccNo());
				outBag.put("INCOME_DETAIL_TABLE", index, "PERS_ACC_NO", incomeDefEntry.getPersAccNo());
				outBag.put("INCOME_DETAIL_TABLE", index, "SEC_KIND", incomeDefEntry.getSecKind());
				outBag.put("INCOME_DETAIL_TABLE", index, "INC_ACC_DESC", incomeDefEntry.getIncAccDesc());
				outBag.put("INCOME_DETAIL_TABLE", index, "OPEN_CLOSE_FLAG", incomeDefEntry.getOpenCloseFlag());
				outBag.put("INCOME_DETAIL_TABLE", index, "STOCK_SERVICE_OID", incomeDefEntry.getStockService().getObjid());

				String bsmv = incomeDefEntry.getBsmv();
				if (bsmv.equals("1"))
					outBag.put("INCOME_DETAIL_TABLE", index, "BSMV", "Hariç");
				else
					outBag.put("INCOME_DETAIL_TABLE", index, "BSMV", "Dahil");

				String stopaj = incomeDefEntry.getStopaj();
				if (stopaj.equals("1"))
					outBag.put("INCOME_DETAIL_TABLE", index, "STOPAJ", "Var");
				else
					outBag.put("INCOME_DETAIL_TABLE", index, "STOPAJ", "Yok");

				String damgaVergisi = incomeDefEntry.getDamgaVergisi();
				if (damgaVergisi.equals("1"))
					outBag.put("INCOME_DETAIL_TABLE", index, "DAMGA_VERGISI", "Var");
				else
					outBag.put("INCOME_DETAIL_TABLE", index, "DAMGA_VERGISI", "Yok");

				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}

	/**
	 * serviceName: MKK_INCOME_PROCESS_INCOME_DEF
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_INCOME_PROCESS_INCOME_DEF)
 public static CSBag processIncomeDef(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		SP spIn = new SP();
		String purpose = "";
		try {
			String islem = inBag.get("ISLEM").toString();
			if (StringUtils.equals(islem, "UPDATE"))
				purpose = IncomeConstants.PURPOSE_APPROVE;
			else
				purpose = IncomeConstants.PURPOSE_CANCEL;

			SP spMessage = createMessage(inBag, KSPConstants.GELIR_ISLEMLERI, purpose);
			spIn.putAll(spMessage);
			spIn.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			spIn.put("SENDER_MEMBER", "MKK");
			spIn.put("TYPE", KSPConstants.GELIR_ISLEMLERI);
			spIn.put("PURPOSE", purpose);
			int index = 1;
			boolean recordSelected = false;
			for (int i = 0; i < inBag.getSize("INCOME_TABLE"); i++) {
				if (inBag.get("INCOME_TABLE", i, "SECIM").toString().equals("1")
						&& StringUtils.isNotEmpty(inBag.get("INCOME_TABLE", i, "OID").toString())) {
					recordSelected = true;
					spIn.put("ORDER_INDEX", index);
					spIn.put("INCOME_DEF_ENTRY_OID", inBag.get("INCOME_TABLE", i, "OID").toString());
					spIn.put("INCOME_CODE", inBag.get("INCOME_TABLE", i, "INCOME_CODE").toString());
					spIn.put("INCOME_EXP", inBag.get("INCOME_TABLE", i, "INCOME_EXP").toString());
					spIn.put("INCOME_TYPE", inBag.get("INCOME_TABLE", i, "INCOME_TYPE").toString());
					spIn.put("ACC_PERIOD", inBag.get("INCOME_TABLE", i, "ACC_PERIOD").toString());
					spIn.put("INCOME_SEGMENT", inBag.get("INCOME_TABLE", i, "INCOME_SEGMENT").toString());
					spIn.put("INCOME_DEF_OID", inBag.get("INCOME_TABLE", i, "INCOME_DEF_OID").toString());
					spIn.put("OP_STAT", inBag.get("OP_STAT").toString());
					index++;

					if (StringUtils.equals(islem, "UPDATE"))
						GE11.approveIncomeDef(spIn);
					else
						GE11.cancelIncomeDef(spIn);
				}
			}
			if (!recordSelected)
				ExceptionHandler.throwCSException("Onay ve Iptal işlemi için kayıt seçiniz.");

			createSuccessScreenMessage(outBag, spMessage.getAsString("MESSAGE_ID"));
		}
		catch (KSPException e) {

			handleException(e);
		}
		return outBag;
	}
}
