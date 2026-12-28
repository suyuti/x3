package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;
import tr.com.mkk.ksp.securities.orm.ExemptInvestor;

public class TM75AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM75_NEW_INVESTOR_EXEMPT)
 public static CSBag newInvestorExempt(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP outSp = null;
		try {
			String purpose = SecuritiesConstants.PURPOSE_NEW_INVESTOR_EXEMPT;
			inBag.put("PURPOSE", purpose);
			validateBag(inBag);

			outSp = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
			SPUtil.copyCSBagIntoSP(inBag, outSp);

			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.SECURITIES_NEW_INVESTOR_EXEMPT);
			spIn.putAll(outSp);
			ServiceExecuter.execute(spIn);

			createScreenMessage(outBag, "Mesajınız " + outSp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static CSBag validateBag(CSBag inBag) throws CSException {
		if (inBag.existsBagKey("PURPOSE") && StringUtils.equals(SecuritiesConstants.PURPOSE_NEW_INVESTOR_EXEMPT, inBag.get("PURPOSE").toString())) {
			if (!inBag.existsBagKey("REG_NO") || StringUtils.isBlank(inBag.get("REG_NO").toString()))
				ExceptionHandler.throwCSException("Sicil No bilgisi dolu olmalıdır!");
			if (!inBag.existsBagKey("AMOUNT") || StringUtils.isBlank(inBag.get("AMOUNT").toString()))
				ExceptionHandler.throwCSException("Adet bilgisi dolu olmalıdır!");
			boolean anyChecked = false;
			if (inBag.existsBagKey("TABLE")) {
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "CHECK").toString().equals("1")) {
						if (StringUtils.isNotBlank(inBag.get("TABLE", i, "ISIN").toString())) {
							anyChecked = true;
							break;
						}
					}
				}
			}
			if (!anyChecked)
				ExceptionHandler.throwCSException("Lütfen tablodan geçerli bir satır seçiniz!");
		}
		else {
			boolean anyChecked = false;
			if (inBag.existsBagKey("TABLE")) {
				for (int i = 0; i < inBag.getSize("TABLE"); i++) {
					if (inBag.get("TABLE", i, "CHECK").toString().equals("1")) {
						if (StringUtils.isNotBlank(inBag.get("TABLE", i, "OBJID").toString())) {
							anyChecked = true;
							break;
						}
					}
				}
			}
			if (!anyChecked)
				ExceptionHandler.throwCSException("Lütfen tablodan geçerli bir satır seçiniz!");
		}
		return new CSBag();
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM75_APP_CAN_INVESTOR_EXEMPT)
 public static CSBag approveCancelInvestorExempt(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP outSp = null;
		SP spIn = new SP();
		try {
			String purpose = "";
			if (StringUtils.equals(SecuritiesConstants.PROCESS_TYPE_APPROVE, inBag.get("PROCESS_TYPE").toString())) {
				purpose = SecuritiesConstants.PURPOSE_APPROVE_INVESTOR_EXEMPT;
				spIn.setServiceName(MksServiceEnum.SECURITIES_APPROVE_INVESTOR_EXEMPT);
			}
			else {
				purpose = SecuritiesConstants.PURPOSE_CANCEL_INVESTOR_EXEMPT;
				spIn.setServiceName(MksServiceEnum.SECURITIES_CANCEL_INVESTOR_EXEMPT);
			}
			inBag.put("PURPOSE", purpose);
			validateBag(inBag);
			outSp = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
			spIn.putAll(outSp);
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "CHECK").toString().equals("1")) {
					spIn.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
					spIn.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
					spIn.put("AMOUNT", inBag.get("TABLE", i, "AMOUNT").toString());
					spIn.put("END_DATE", inBag.get("TABLE", i, "END_DATE").toString());
					spIn.put("REG_NO", inBag.get("TABLE", i, "REG_NO").toString());
					ServiceExecuter.execute(spIn);
				}
			}

			createSuccessScreenMessage(outBag, outSp.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM75_LIST_EXEMPT_INVESTORS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM75_LIST_EXEMPT_INVESTORS)
 public static CSBag listExemptInvestors(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		List list = null;
		try {

			session = HibernateUtil.getSession();

			String qryStr = "select exInv, isinmic.isin.isin, inv.registryNo, inv.firstName, inv.lastName, inv.title, exSec.opStat " +
					"from ExemptInvestor as exInv, IsinsMic isinmic, Investor inv, ExemptSecTransfer exSec " +
					"where exInv.isinMicOid = isinmic.objid " +
					"and isinmic.mic.mic = :mic " +
					"and exInv.regNoOid = inv.objid " +
					"and exInv.isinMicOid = exSec.isinMicOid " +
					"and exInv.endDate = exSec.endDate ";

			if (!StringUtils.isBlank(inBag.get("ISIN").toString()) || !StringUtils.isBlank(inBag.get("END_DATE").toString())
					|| !StringUtils.isBlank(inBag.get("REG_NO").toString()) || !StringUtils.equals("T", inBag.get("OP_STAT").toString())) {
				if (!StringUtils.equals("T", inBag.get("OP_STAT").toString()))
					qryStr += "and exSec.opStat =:opStat ";
				if (StringUtils.isNotBlank(inBag.get("ISIN").toString()))
					qryStr += "and isinmic.isin.isin = :isin ";
				if (StringUtils.isNotBlank(inBag.get("REG_NO").toString()))
					qryStr += "and inv.registryNo = :regNo ";
				if (StringUtils.isNotBlank(inBag.get("END_DATE").toString()))
					qryStr += "and exInv.endDate = to_date(:endDate, 'YYYYMMDD') ";

			}
			qryStr += "order by exInv.endDate desc ";

			Query<?> query = session.createQuery(qryStr);

			query.setParameter("mic", KSPConstants.MICS_XIST);

			if (!StringUtils.isBlank(inBag.get("ISIN").toString()) || !StringUtils.isBlank(inBag.get("END_DATE").toString())
					|| !StringUtils.isBlank(inBag.get("REG_NO").toString()) || !StringUtils.equals("T", inBag.get("OP_STAT").toString())) {
				if (!StringUtils.equals("T", inBag.get("OP_STAT").toString()))
					query.setParameter("opStat", inBag.get("OP_STAT").toString());
				if (StringUtils.isNotBlank(inBag.get("ISIN").toString()))
					query.setParameter("isin", inBag.get("ISIN").toString());
				if (StringUtils.isNotBlank(inBag.get("REG_NO").toString()))
					query.setParameter("regNo", inBag.get("REG_NO").toInteger());
				if (StringUtils.isNotBlank(inBag.get("END_DATE").toString()))
					query.setParameter("endDate", inBag.get("END_DATE").toString());
			}
			list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object row[] = (Object[]) list.get(i);
				ExemptInvestor exInv = (ExemptInvestor) row[0];
				outBag.put("TABLE", i, "OBJID", exInv.getObjid());
				outBag.put("TABLE", i, "OP_STAT", exInv.getOpStat());
				outBag.put("TABLE", i, "AMOUNT", exInv.getAmount().toString());
				outBag.put("TABLE", i, "REMAINDER", exInv.getRemainder().toString());
				outBag.put("TABLE", i, "OP_STAT", exInv.getOpStat());
				outBag.put("TABLE", i, "END_DATE", MKKDateTimeUtil.formatAsMKKDate(exInv.getEndDate()));
				outBag.put("TABLE", i, "ISIN", row[1].toString());
				outBag.put("TABLE", i, "REG_NO", row[2].toString());
				outBag.put("TABLE", i, "ISIN_DURUM_KOD", row[6].toString());
				String row3 = null != row[3] ? row[3].toString() : "";
				String row4 = null != row[4] ? row[4].toString() : "";
				String row5 = null != row[5] ? row[5].toString() : "";
				outBag.put("TABLE", i, "NAME_SURNAME_TITLE", (row3 + " " + row4 + " " + row5).trim());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}
}
