/*
 * Created on 11.May.2004
 *
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.HashMap;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.orm.Currency;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.securities.internal.OpposeConstants;
import tr.com.mkk.ksp.securities.orm.OpposeEntry;

/**
 * Oppose ekran sınıfı
 * 
 * @author toner
 * @author Özlem Ataş
 *
 */
public class OP11AU extends AuroraScreenUI {

	/**
	 * Oppose Onaylama servisi
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_OP11_APPROVE_OPPOSE)
 public static CSBag approveOppose(CSBag inBag) throws CSException {

		CSBag outBag = new CSBag();

		SP spin = new SP();

		try {
			StringBuilder errMsg = new StringBuilder();
			String outMessage = "";
			boolean isSelected = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "CHECK").toString().equals("1") && !"".equals(inBag.get("TABLE", i, "OP_ENT_OBJID").toString())) {
					isSelected = true;
					break;
				}
				else
					continue;
			}
			if (!isSelected)
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçilmiş olmalıdır.");

			SP spout = createMessage(inBag, KSPConstants.OPPOSE, OpposeConstants.OPPOSE_PURPOSE_APPROVE_OPPOSE);

			spin.putAll(spout);

			askForPrivilage(inBag, KSPConstants.OPPOSE, OpposeConstants.OPPOSE_PURPOSE_APPROVE_OPPOSE, inBag.get("MBR_ID").toString(), inBag.get("USER_CODE").toString(), true);

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toString().equals("1")) {
					spin.put("OP_ENT_OBJID", inBag.get("TABLE", i, "OP_ENT_OBJID").toString());
					spin.put("ISIN", inBag.get("TABLE", i, "ISIN").toString());
					spin.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spin.put("INV_ACC_NO", inBag.get("TABLE", i, "INV_ACC_NO").toString());
					spin.put("CURR_CODE", inBag.get("TABLE", i, "CURR_CODE").toString());
					spin.put("ADD_DEF_CODE", inBag.get("TABLE", i, "ADD_DEF_CODE").toString());
					if (inBag.get("OP_TYPE").toString().equals("GR"))
						spin.setServiceName(MksServiceEnum.OPPOSE_APPROVE_OPPOSE);
					else if (inBag.get("OP_TYPE").toString().equals("GN"))
						spin.setServiceName(MksServiceEnum.OPPOSE_APPROVE_UPDATE);
					try {
						ServiceExecuter.executeInNewTx(spin);
						outMessage = "İşleminiz başarılı bir şekilde gerçekleşmiştir. ";
					}
					catch (KSPException e) {
						errMsg.append(e.getMessage() + "\n");
					}

					if (errMsg.length() > 0) {
						ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
					}
				}
			}

			createScreenMessage(outBag, outMessage);
		}
		catch (Exception e) {
			createScreenMessage(outBag, e.getMessage());
			handleException(e);
		}

		outBag.put("HATA_VAR", "N");
		return outBag;
	}

	/**
	 * Oppose İptal servisi
	 * 
	 * @param spin
	 * @return
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OP11_CANCEL_OPPOSE)
 public static CSBag cancelOppose(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		try {
			StringBuilder errMsg = new StringBuilder();
			String outMessage = "";
			boolean isSelected = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "CHECK").toString().equals("1") && !"".equals(inBag.get("TABLE", i, "OP_ENT_OBJID").toString())) {
					isSelected = true;
					break;
				}
				else
					continue;
			}
			if (!isSelected)
				ExceptionHandler.throwCSException("Geçerli bir kayıt seçilmiş olmalıdır.");

			SP spout = createMessage(inBag, KSPConstants.OPPOSE, OpposeConstants.OPPOSE_PURPOSE_APPROVE_OPPOSE);
			spin.putAll(spout);

			askForPrivilage(inBag, KSPConstants.OPPOSE, OpposeConstants.OPPOSE_PURPOSE_APPROVE_OPPOSE, inBag.get("MBR_ID").toString(), inBag.get("USER_CODE").toString(), true);

			for (int i = 0; i < inBag.getSize("TABLE"); ++i) {
				if (inBag.get("TABLE", i, "CHECK").toString().equals("1")) {// eğer secim işaretlenmişse

					spin.put("OP_ENT_OBJID", inBag.get("TABLE", i, "OP_ENT_OBJID").toString());
					spin.setServiceName(MksServiceEnum.OPPOSE_CANCEL_OPPOSE);
					try {
						ServiceExecuter.executeInNewTx(spin);
						outMessage = "İşleminiz başarılı bir şekilde gerçekleşmiştir. ";
					}
					catch (KSPException e) {
						errMsg.append(e.getMessage() + "\n");
					}

					if (errMsg.length() > 0) {
						ExceptionHandler.throwCSException(new CSException(0, errMsg.toString()));
					}
				}
			}

			createScreenMessage(outBag, outMessage);
		}
		catch (Exception e) {
			createScreenMessage(outBag, e.getMessage());
			handleException(e);
		}

		outBag.put("HATA_VAR", "N");
		return outBag;
	}

	/**
	 * Seçilen işlem tipine göre Oppose Giriş kayıtlarını listeleyen servistir.
	 * 
	 * @author toner
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_OP11_GET_OPPOSE_ENTRIES)
 public static CSBag getOpposeEntries(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		SP tmpSP = new SP();
		HashMap<String, String> opStats = new HashMap<String, String>();
		opStats.put(OpposeConstants.IPTAL, "İptal");
		opStats.put(OpposeConstants.NORMAL, "Normal");
		opStats.put(OpposeConstants.OPPPOSE, "Opoze");
		try {
			session = HibernateUtil.getSession();
			String opType1 = inBag.get("OP_TYPE1").toString();
			String opType2 = inBag.get("OP_TYPE2").toString();
			Query<?> query = session.createQuery("select opEnt, i.isin, sad.addDefCode " +
					"from OpposeEntry opEnt, Isin i, SecAdditionalDef sad  " +
					"where opEnt.opStat = 'GR' " +
					"and opEnt.isinOid = i.objid " +
					"and opEnt.addDefOid = sad.objid " +
					"and (opEnt.opType=:opType1 or opEnt.opType=:opType2) ");
			query.setParameter("opType1", opType1);
			query.setParameter("opType2", opType2);
			List list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object row[] = (Object[]) list.get(i);
				OpposeEntry opEnt = (OpposeEntry) row[0];
				outBag.put("TABLE", i, "OPP_REF_NO", opEnt.getOpposeRefNo().toString());
				outBag.put("TABLE", i, "OP_STAT", opEnt.getOpType());
				outBag.put("TABLE", i, "ISIN", row[1].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", row[2].toString());
				outBag.put("TABLE", i, "NOTIF_DATE", opEnt.getNotifDate());
				outBag.put("TABLE", i, "COURT_NAME", opEnt.getCourtName());
				outBag.put("TABLE", i, "FILE_NO", opEnt.getFileNo());
				if (opEnt.getMbrIdOid() == null)
					outBag.put("TABLE", i, "MBR_ID", "");
				else {
					tmpSP.clear();
					tmpSP.put("OID", opEnt.getMbrIdOid());
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					SP spMbr = ServiceExecuter.execute(tmpSP);
					outBag.put("TABLE", i, "MBR_ID", spMbr.getAsString("MBR_ID"));
				}
				if (opEnt.getInvAccIdOid() == null)
					outBag.put("TABLE", i, "INV_ACCOUNT", "");
				else {
					tmpSP.clear();
					tmpSP.put("OID", opEnt.getInvAccIdOid());
					tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					SP spMbr = ServiceExecuter.execute(tmpSP);
					outBag.put("TABLE", i, "INV_ACCOUNT", spMbr.getAsString("ACC_NO"));
				}
				outBag.put("TABLE", i, "SEC_STAT", opStats.get(opEnt.getSecStat()).toString());
				outBag.put("TABLE", i, "FIRST_SERIAL_NO", opEnt.getDenStartSerialNo().toString());
				outBag.put("TABLE", i, "LAST_SERIAL_NO", opEnt.getDenEndSerialNo().toString());
				outBag.put("TABLE", i, "SERIES", opEnt.getDenSeries());
				outBag.put("TABLE", i, "SERIES_GROUP", opEnt.getDenSeriesGroup());
				outBag.put("TABLE", i, "HAMILNAMIL", opEnt.getDenNomineeBearer());
				outBag.put("TABLE", i, "KUPUR", opEnt.getDenKupur().toString());
				outBag.put("TABLE", i, "KUPURADET", opEnt.getDenAmount().toString());
				outBag.put("TABLE", i, "TOPLAMADET", opEnt.getTotalAmount().toString());
				outBag.put("TABLE", i, "OP_ENT_OBJID", opEnt.getObjid());

				Currency curr = CacheHelper.getCacheByOid(opEnt.getDenCurrCodeOid(), Currency.class);

				if (curr == null)
					throw (new KSPException(ErrorConstants.TM223_errorCode, "Currency tanımlı değil"));

				outBag.put("TABLE", i, "CURR_CODE", curr.getCurrencyCode());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}