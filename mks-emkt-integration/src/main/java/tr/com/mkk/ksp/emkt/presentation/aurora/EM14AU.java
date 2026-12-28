/*
 * Created on 13.Ara.2006
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.emkt.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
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

/**
 * @author osari
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class EM14AU extends AuroraScreenUI implements EmktConstants {

	/**
	 * Giriş durumundaki giden depo devir listesini ekrana gonderir. DIBS_EM_EM14_GET_CREDIT_LIST
	 * 
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EM_EM14_GET_CREDIT_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_EM_EM14_GET_CREDIT_LIST)
 public static CSBag getCreditList(CSBag inBag) throws Exception, CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			Query<Object[]> query;
			StringBuilder queryBuilder = new StringBuilder();

			if (StringUtils.isNotEmpty(inBag.get("CREDIT_OBJID").toString())) {
				queryBuilder.append("select ds.objid, im.isin.isin, ds.amount, ds.description, mbr.mbrId ");
				queryBuilder.append("  from EmktDirectSecurityOps as ds, IsinsMic as im, Member as mbr ");
				queryBuilder.append(" where ds.isinMicOid = im.objid");
				queryBuilder.append("   and ds.mbrIdOid = mbr.objid");
				queryBuilder.append("   and ds.debitCreditFlag = 'C'");
				queryBuilder.append("   and ds.opCode='DZ' ");
				queryBuilder.append("   and ds.objid= :creditObjid ");

				query = session.createQuery(queryBuilder.toString());
				query.setParameter("creditObjid", inBag.get("CREDIT_OBJID").toString());
			}
			else {
				queryBuilder.append("select ds.objid, im.isin.isin , ds.amount, ds.description ");
				queryBuilder.append("  from EmktDirectSecurityOps as ds, IsinsMic as im ");
				queryBuilder.append(" where ds.isinMicOid = im.objid");
				queryBuilder.append("   and ds.debitCreditFlag = 'C'");
				queryBuilder.append("   and ds.opCode='IG'");

				query = session.createQuery(queryBuilder.toString());
			}

			Object[] row;
			List<Object[]> list = query.list();

			for (int i = 0; i < list.size(); i++) {
				row = list.get(i);
				outBag.put("OTABLE", i, "OBJ_ID", row[0] == null ? "" : row[0].toString());
				outBag.put("OTABLE", i, "ISIN", row[1] == null ? "" : row[1].toString());
				outBag.put("OTABLE", i, "AMOUNT", row[2] == null ? "" : row[2].toString());
				outBag.put("OTABLE", i, "DESCRIPTION", row[3] == null ? "" : row[3].toString());

				if (!inBag.get("CREDIT_OBJID").toString().equals("")) {
					outBag.put("OTABLE", i, "MBR_ID", row[4] == null ? "" : row[4].toString());
				}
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
	 *
	 * @author osari
	 * @param inBag
	 * @return CSBag
	 * @throws CSException
	 */

	@AuroraService(serviceName = AuroraServiceEnum.DIBS_EM_EM14_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			boolean kayit_var_mi = false;
			for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
				if (inBag.get("OTABLE", i, "IS_SELECTED").toString().equals("1")) {
					kayit_var_mi = true;
					i = inBag.getSize("OTABLE");
				}
			}

			// tabloda emirler geliyorsa;
			if (!kayit_var_mi) {
				ExceptionHandler.throwCSException("İşlemi gerçekleştirebilmek için tablodan satırbaşındaki kutucuk işaretlenerek kayıt seçilmelidir.");
			}

			// Mesaj kayıt işlemi..
			String purpose = "";
			if (inBag.get("PROCESS_TYPE").toString().equals("EKLE"))
				purpose = "NEW_EMKT_DKAB_ENTRY";
			else if (inBag.get("PROCESS_TYPE").toString().equals("DUZELT"))
				purpose = "UPDATE_EMKT_DKAB_ENTRY";

			SP messageSP = createMessage(inBag, KSPConstants.EMKT, purpose);

			SP spin = new SP();
			spin.putAll(messageSP);

			// emir numarası vermek için
			int orderIndex = 1;

			for (int i = 0; i < inBag.getSize("OTABLE"); i++) {
				if (inBag.get("OTABLE", i, "IS_SELECTED").toString().equals("1")) {

					spin.setServiceName(MksServiceEnum.DIBS_EMKT_PROCESS_EMKT_DKAB_ENTRY);
					spin.put("PURPOSE", purpose);
					spin.put("MESSAGE_ID", inBag.get("MESSAGE_ID").toString());
					spin.put("MSG_SEQ_NO", inBag.get("MSG_SEQ_NO").toString());
					spin.put("OBJID", inBag.get("OTABLE", i, "OBJ_ID").toString());
					spin.put("ORDER_INDEX", orderIndex);
					spin.put("ISIN", inBag.get("OTABLE", i, "ISIN").toString());
					spin.put("AMOUNT", inBag.get("OTABLE", i, "AMOUNT").toString());
					spin.put("DESCRIPTION", inBag.get("OTABLE", i, "DESCRIPTION").toString());
					spin.put("MBR_ID", inBag.get("OTABLE", i, "MBR_ID").toString());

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