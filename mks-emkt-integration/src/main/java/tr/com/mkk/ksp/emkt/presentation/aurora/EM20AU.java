/*
 * Created on 13.Ara.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.emkt.presentation.aurora;

import java.util.List;

import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.emkt.internal.EmktConstants;
import tr.com.mkk.ksp.emkt.internal.EmktUtil;

/**
 * @author osari
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class EM20AU extends AuroraScreenUI implements EmktConstants {

	/**
	 * Giriş durumundaki giden depo devir listesini ekrana gonderir.
	 * 
	 * DIBS_EM_EM14_GET_CREDIT_LIST
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EM_EM20_GET_DEBIT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_EM_EM20_GET_DEBIT_LIST)
 public static CSBag getDebitList(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			String memberCode = null;
			String isin = null;

			if (inBag.existsBagKey("MEMBER_CODE") && !inBag.get("MEMBER_CODE").toString().equals("")) {
				memberCode = inBag.get("MEMBER_CODE").toString();
				EmktUtil.call_ACCOUNT_GET_MEMBER_AND_CHECK_DEFINED(memberCode);
			}

			if (inBag.existsBagKey("ISIN") && !inBag.get("ISIN").toString().equals("")) {
				isin = inBag.get("ISIN").toString();
				EmktUtil.call_IS_ISIN_DEFINED(isin);
			}

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select ds.objid, mbr.mbrId, aim.mbrAccNo, im.mic.mic, im.isin.isin, sad.addDefCode, ds.amount ");
			queryBuilder.append("  from EmktDirectSecurityOps as ds, IsinsMic as im, Member as mbr, AccsInMbr as aim, SecAdditionalDef as sad ");
			queryBuilder.append("where ds.isinMicOid = im.objid");
			queryBuilder.append("  and ds.debitCreditFlag = 'D'");
			queryBuilder.append("  and ds.mbrIdOid = mbr.objid");
			queryBuilder.append("  and mbr.objid = aim.memberByMbrIdOid.objid");
			queryBuilder.append("  and aim.account.objid=ds.csdAccIdOid");
			queryBuilder.append("  and ds.addDefCodeOid = sad.objid");
			queryBuilder.append("  and ds.opCode='GR'");

			if (memberCode != null)
				queryBuilder.append(" and mbr.mbrId = :memberCode");

			if (isin != null)
				queryBuilder.append(" and i.isin = :isin");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			if (memberCode != null)
				query.setParameter("memberCode", memberCode);

			if (isin != null)
				query.setParameter("isin", isin);

			Object[] row;
			List<Object[]> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);

				outBag.put("TABLE", i, "OBJ_ID", row[0] == null ? "" : row[0].toString());
				outBag.put("TABLE", i, "MBR_ID", row[1] == null ? "" : row[1].toString());
				outBag.put("TABLE", i, "ACC_NO", row[2] == null ? "" : row[2].toString());
				outBag.put("TABLE", i, "MIC", row[3] == null ? "" : row[3].toString());
				outBag.put("TABLE", i, "ISIN", row[4] == null ? "" : row[4].toString());
				outBag.put("TABLE", i, "ADD_DEF_CODE", row[5] == null ? "" : row[5].toString());
				outBag.put("TABLE", i, "AMOUNT", row[6] == null ? "" : row[6].toString());
			}
		}
		catch (HibernateException e) {
			ExceptionHandler.throwCSException("Data yapısında Database ile yapısal farklılık var.." + e.getMessage());
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}

	/**
	 * Gelen DIBS Depo Devir mesajının onaylanmasını sağlar.
	 * 
	 * DIBS_DB12AU_CONFIRM_TRANS_INCOMING
	 * 
	 * @author osari
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EM_EM20_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			boolean kayit_var_mi = false;
			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {
					kayit_var_mi = true;
					i = inBag.getSize("TABLE");
				}
			}

			// tabloda emirler geliyorsa;
			if (!kayit_var_mi) {
				ExceptionHandler.throwCSException("'İşlemi gerçekleştirebilmek için tablodan satırbaşındaki kutucuk işaretlenerek kayıt seçilmelidir.");
			}

			// Mesaj kayıt işlemi..
			String purpose = "";
			if (inBag.get("PROCESS_TYPE").toString().equals("ONAY"))
				purpose = "CONFIRM_EMKT_DKBB_ENTRY";
			else if (inBag.get("PROCESS_TYPE").toString().equals("DUZELT"))
				purpose = "SEND_EMKT_DKBB_TO_UPDATE";
			else if (inBag.get("PROCESS_TYPE").toString().equals("IPTAL"))
				purpose = "CANCEL_EMKT_DKBB_ENTRY";

			SP messageSP = createMessage(inBag, KSPConstants.EMKT, purpose);

			SP spin = new SP();
			spin.putAll(messageSP);
			int orderIndex = 1;

			for (int i = 0; i < inBag.getSize("TABLE"); i++) {
				if (inBag.get("TABLE", i, "IS_SELECTED").toString().equals("1")) {

					spin.setServiceName(MksServiceEnum.DIBS_EMKT_PROCESS_CONFIRM_EMKT_DKBB_ENTRY);
					spin.put("PURPOSE", purpose);
					spin.put("OBJID", inBag.get("TABLE", i, "OBJ_ID").toString());
					spin.put("MBR_ID", inBag.get("TABLE", i, "MBR_ID").toString());
					spin.put("ORDER_INDEX", orderIndex);
					ServiceExecuter.execute(spin);
					orderIndex++;
				}
			}

			createSuccessScreenMessage(outBag, messageSP.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}