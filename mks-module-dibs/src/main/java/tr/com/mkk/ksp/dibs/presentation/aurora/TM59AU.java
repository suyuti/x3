/*
 * Created on 08.Mar.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.dibs.presentation.aurora;

import java.util.List;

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
import tr.com.mkk.ksp.dibs.TM59;

public class TM59AU extends AuroraScreenUI {

	private static final String TM59_MSG_TYPE = "TM";
	private static final String TM59_PURPOSE_DTT = "TM59_DIBS_TURU_TANIMLAMA";
	private static final String TM59_PURPOSE_DTKTT = "TM59_DIBS_TURU_KIYMET_TURU_BAGL_TANIMI";

	/**
	 * DIBS_MENKULKIYMET_DIBS_TURU_PROCESS
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.DIBS_MENKULKIYMET_DIBS_TURU_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_DIBS_MENKULKIYMET_DIBS_TURU_PROCESS)
 public static CSBag processDT(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session;
		SP spOut = new SP();
		String processType = inBag.get("PROCESS_TYPE").toString();

		try {
			session = HibernateUtil.getSession();

			Object[] obj;
			List<Object[]> list;

			if (processType.equals("LOAD")) {
				Query<Object[]> query = session.createQuery("select dt.dibsTuruCode, dt.dibsTuruDesc, dt.dovizeEndeksli, dt.objid from DIBSTuru dt order by dt.dibsTuruCode ");

				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					obj = list.get(i);
					outBag.put("DT_TABLE", i, "DT_CODE", obj[0].toString());
					outBag.put("DT_TABLE", i, "DT_DESC", obj[1].toString());
					outBag.put("DT_TABLE", i, "DT_DOVIZ_END", obj[2].toString());
					outBag.put("DT_TABLE", i, "DT_OBJID", obj[3].toString());

					outBag.put("DT_COMBO", i, 0, obj[3].toString());
					outBag.put("DT_COMBO", i, 1, obj[1].toString());
				}

				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append("select st.secTypeCode, st.secTypeDesc, dt.dibsTuruCode, dt.dibsTuruDesc, dt.objid, st.objid, dstdtr.objid");
				queryBuilder.append("  from DIBSSecTypeDibsTuruRels dstdtr, SecType st, DIBSTuru dt ");
				queryBuilder.append(" where dstdtr.secTypeOid = st.objid ");
				queryBuilder.append("   and dstdtr.dibsTuruOid = dt.objid ");
				queryBuilder.append(" order by st.secTypeCode, dt.dibsTuruCode ");

				query = session.createQuery(queryBuilder.toString());

				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					obj = list.get(i);
					outBag.put("REL_TABLE", i, "SEC_TYPE", obj[0].toString() + " - " + obj[1].toString());
					outBag.put("REL_TABLE", i, "DIBS_TURU", obj[3].toString());
					outBag.put("REL_TABLE", i, "DT_OBJID", obj[4].toString());
					outBag.put("REL_TABLE", i, "ST_OBJID", obj[5].toString());
					outBag.put("REL_TABLE", i, "DSTDTR_OBJID", obj[6].toString());
				}

				// ST_COMBO_FILL
				query = session.createQuery("select st.objid, st.secTypeCode, st.secTypeDesc from SecType st order by st.secTypeCode ");

				list = query.list();
				for (int i = 0; i < list.size(); i++) {
					obj = list.get(i);
					outBag.put("ST_COMBO", i, 0, obj[0].toString());
					outBag.put("ST_COMBO", i, 1, obj[1].toString() + " - " + obj[2].toString());
				}
			}
			else if (processType.equals("DIBS_TURU")) {
				String purpose = "";
				if (inBag.existsBagKey("PURPOSE") && !inBag.get("PURPOSE").toString().equals(""))
					purpose = inBag.get("PURPOSE").toString();

				spOut.putAll(createMessage(inBag, TM59_MSG_TYPE, TM59_PURPOSE_DTT));

				if (purpose.equals("ADD")) {
					spOut.put("DT_CODE", inBag.get("DT_CODE").toString());
					spOut.put("DT_DESC", inBag.get("DT_DESC").toString());
					spOut.put("DT_DOVIZ_END", inBag.get("DT_DOVIZ_END").toString());
					TM59.process_ADD_DIBS_TURU(spOut);
				}
				else if (purpose.equals("DELETE")) {
					spOut.put("DT_OBJID", inBag.get("DT_OBJID").toString());
					TM59.process_DELETE_DIBS_TURU(spOut);
				}
				else if (purpose.equals("UPDATE")) {
					spOut.put("DT_CODE", inBag.get("DT_CODE").toString());
					spOut.put("DT_DESC", inBag.get("DT_DESC").toString());
					spOut.put("DT_DOVIZ_END", inBag.get("DT_DOVIZ_END").toString());
					spOut.put("DT_OBJID", inBag.get("DT_OBJID").toString());
					TM59.process_UPDATE_DIBS_TURU(spOut);
				}

				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
			else if (processType.equals("STDT_REL")) {
				String purpose = "";
				if (inBag.existsBagKey("PURPOSE") && !inBag.get("PURPOSE").toString().equals(""))
					purpose = inBag.get("PURPOSE").toString();

				spOut.putAll(createMessage(inBag, TM59_MSG_TYPE, TM59_PURPOSE_DTKTT));

				if (purpose.equals("ADD")) {
					spOut.put("DT_OBJID", inBag.get("DT_OBJID").toString());
					spOut.put("ST_OBJID", inBag.get("ST_OBJID").toString());
					TM59.process_ADD_DIBS_TURU_KIYMET_TURU_RELS(spOut);
				}
				else if (purpose.equals("DELETE")) {
					spOut.put("DSTDTR_OBJID", inBag.get("DSTDTR_OBJID").toString());
					TM59.process_DELETE_DIBS_TURU_KIYMET_TURU_RELS(spOut);
				}
				else if (purpose.equals("UPDATE")) {
					spOut.put("DT_OBJID", inBag.get("DT_OBJID").toString());
					spOut.put("ST_OBJID", inBag.get("ST_OBJID").toString());
					spOut.put("DSTDTR_OBJID", inBag.get("DSTDTR_OBJID").toString());
					TM59.process_UPDATE_DIBS_TURU_KIYMET_TURU_RELS(spOut);
				}

				createSuccessScreenMessage(outBag, spOut.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}