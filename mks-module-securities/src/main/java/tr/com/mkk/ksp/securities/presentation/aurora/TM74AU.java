package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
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
import tr.com.mkk.ksp.securities.orm.ExemptSecTransfer;

public class TM74AU extends AuroraScreenUI {

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM74_LIST_EXEMPT_SECURITY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM74_LIST_EXEMPT_SECURITY)
 public static CSBag listSecTransExempt(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		Session session = null;
		List list = null;

		validateBag(inBag);

		try {

			session = HibernateUtil.getSession();

			String qryStr = "select exSec, isinmic.isin.isin from ExemptSecTransfer as exSec, IsinsMic isinmic " +
					"where exSec.isinMicOid = isinmic.objid " +
					"and isinmic.mic.mic = :mic ";
			if (inBag.existsBagKey("ISIN") && !inBag.get("ISIN").toString().equals(""))
				qryStr += "and isinmic.isin.isin = :isin ";
			if (inBag.existsBagKey("OP_STAT") && !inBag.get("OP_STAT").toString().equals(""))
				qryStr += "and exSec.opStat = :opStat ";
			if (inBag.existsBagKey("END_DATE") && !inBag.get("END_DATE").toString().equals("")) {
				if (inBag.existsBagKey("FROM") && StringUtils.equals("TM75", inBag.get("FROM").toString())) {
					MKKDateTime endDate = new MKKDateTime(inBag.get("END_DATE").toString());
					if (MKKDateTimeUtil.isEqualsDate(endDate, new MKKDateTime(true)))
						qryStr += "and exSec.endDate >= to_date(:endDate, 'YYYYMMDD') ";
					else
						qryStr += "and exSec.endDate = to_date(:endDate, 'YYYYMMDD') ";
				}
				else {
					qryStr += "and exSec.endDate = to_date(:endDate, 'YYYYMMDD') ";
				}
			}

			qryStr += "order by exSec.endDate desc ";

			Query<?> query = session.createQuery(qryStr);

			query.setParameter("mic", KSPConstants.MICS_XIST);
			if (inBag.existsBagKey("ISIN") && !inBag.get("ISIN").toString().equals(""))
				query.setParameter("isin", inBag.get("ISIN").toString());
			if (inBag.existsBagKey("OP_STAT") && !inBag.get("OP_STAT").toString().equals(""))
				query.setParameter("opStat", inBag.get("OP_STAT").toString());
			if (inBag.existsBagKey("END_DATE") && !inBag.get("END_DATE").toString().equals(""))
				query.setParameter("endDate", inBag.get("END_DATE").toString());

			list = query.list();

			for (int i = 0; i < list.size(); i++) {
				Object row[] = (Object[]) list.get(i);
				ExemptSecTransfer exSec = (ExemptSecTransfer) row[0];
				outBag.put("TABLE", i, "OBJID", exSec.getObjid());
				outBag.put("TABLE", i, "OP_STAT", exSec.getOpStat());
				outBag.put("TABLE", i, "DESCRIPTION", exSec.getDescription());
				outBag.put("TABLE", i, "END_DATE", MKKDateTimeUtil.formatAsMKKDate(exSec.getEndDate()));
				outBag.put("TABLE", i, "ISIN", row[1].toString());
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM74_NEW_EXEMPT_SECURITY)
 public static CSBag newSecTransExempt(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();
		SP outSp = null;

		inBag.put("ADD", "ADD"); // validationda kullanilacak
		validateBag(inBag);

		try {
			String purpose = SecuritiesConstants.PURPOSE_NEW_SEC_TRANSFER_EXEMPT;
			outSp = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);

			SPUtil.copyCSBagIntoSP(inBag, outSp);

			SP newSp = new SP();
			newSp.setServiceName(MksServiceEnum.SECURITIES_ADD_SEC_TRANSFER_EXEMPT);
			newSp.put("SP", outSp);
			ServiceExecuter.execute(newSp);

			createScreenMessage(outBag, "Mesajınız " + outSp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM74_APPROVE_EXEMPT_SECURITY)
 public static CSBag approveSecTransExempt(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		inBag.put("APPROVE_CANCEL", "APPROVE"); // validationda kullanilacak

		validateBag(inBag);

		try {

			String purpose = SecuritiesConstants.PURPOSE_APPROVE_SEC_TRANSFER_EXEMPT;
			SP outSp = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "CHECKED").toString().equals("1")) {
					outSp.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());
					SP newSp = new SP();
					newSp.setServiceName(MksServiceEnum.SECURITIES_APPROVE_SEC_TRANSFER_EXEMPT);
					newSp.put("SP", outSp);
					ServiceExecuter.execute(newSp);
				}
			}

			createScreenMessage(outBag, "Mesajınız " + outSp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;

	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM74_CANCEL_EXEMPT_SECURITY)
 public static CSBag cancelSecTransExempt(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		inBag.put("APPROVE_CANCEL", "CANCEL"); // validationda kullanilacak

		validateBag(inBag);

		try {

			String purpose = SecuritiesConstants.PURPOSE_CANCEL_SEC_TRANSFER_EXEMPT;
			SP outSp = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "CHECKED").toString().equals("1")) {
					outSp.put("OBJID", inBag.get("TABLE", i, "OBJID").toString());

					SP newSp = new SP();
					newSp.setServiceName(MksServiceEnum.SECURITIES_CANCEL_SEC_TRANSFER_EXEMPT);
					newSp.put("SP", outSp);
					ServiceExecuter.execute(newSp);
				}
			}

			createScreenMessage(outBag, "Mesajınız " + outSp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	public static CSBag validateBag(CSBag inBag) throws CSException {

		if (inBag.existsBagKey("ADD")) {
			if (inBag.existsBagKey("ISIN") && inBag.get("ISIN").toString().equals(""))
				ExceptionHandler.throwCSException("ISIN Bilgisi Dolu Olmalıdır");
			if (inBag.existsBagKey("END_DATE") && inBag.get("END_DATE").toString().equals(""))
				ExceptionHandler.throwCSException("Son Tarih Bilgisi Dolu Olmalıdır");
			if (inBag.existsBagKey("DESCRIPTION") && inBag.get("DESCRIPTION").toString().equals(""))
				ExceptionHandler.throwCSException("Açıklama Bilgisi Dolu Olmalıdır");
		}
		else if (inBag.existsBagKey("APPROVE_CANCEL")) {
			boolean anyChecked = false;
			if (!inBag.existsBagKey("LIST"))
				for (int i = 0; i < inBag.getSize("TABLE"); i++)
					if (inBag.get("TABLE", i, "CHECKED").toString().equals("1")) {
						anyChecked = true;
						break;
					}

			if (!anyChecked)
				ExceptionHandler.throwCSException("Tabloda Seçili Satır Olmalıdır.");
		}
		return new CSBag();
	}
}
