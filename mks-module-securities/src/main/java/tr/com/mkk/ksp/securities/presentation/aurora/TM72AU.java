/*
 * Created on 28.Mar.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.securities.presentation.aurora;

import java.util.Date;
import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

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
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.securities.TM72;
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

/**
 * @author meroglu
 *
 *         Window - Preferences - Java - Code Style - Code Templates
 */
public class TM72AU extends AuroraScreenUI {

	/**
	 * MKK_TM72_LIST
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM72_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM72_LIST)
 public static CSBag listNevi(CSBag inbag) throws CSException {

		Session session = null;
		CSBag bagout = new CSBag();

		try {
			session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select isinmic.isin.isin, isinmic.mic.mic, snbs.nomBearer, snbs.mixDate " +
					"from  SecNomBearerState as snbs, IsinsMic as isinmic " +
					"where snbs.isinMicOid = isinmic.objid " +
					"and isinmic.isin.isin like :isin " +
					"and isinmic.mic.mic = :mic " +
					"and snbs.opStat = :statu ");

			query.setParameter("isin", inbag.get("ISIN_CODE").toString() + "%");
			query.setParameter("mic", inbag.get("MIC_CODE").toString());
			query.setParameter("statu", SecuritiesConstants.NEVI_OP_STAT_ACTIVE);
			List list = query.list();
			Object[] obj = null;
			for (int i = 0; i < list.size(); i++) {
				obj = (Object[]) list.get(i);

				bagout.put("NEVI_TABLE", i, "ISIN", obj[0].toString());
				bagout.put("NEVI_TABLE", i, "MIC", obj[1].toString());

				switch (obj[2].toString().charAt(0)) {
				case 'N':
					bagout.put("NEVI_TABLE", i, "NEVI", "Nama");
					break;
				case 'H':
					bagout.put("NEVI_TABLE", i, "NEVI", "Hamiline");
					break;
				case 'K':
					bagout.put("NEVI_TABLE", i, "NEVI", "Karışık");
					break;
				default:
					break;
				}
				if (obj[3] != null)
					bagout.put("NEVI_TABLE", i, "MIX_DATE", MKKDateTimeUtil.formatAsMKKDate((Date) obj[3]));
				else
					bagout.put("NEVI_TABLE", i, "MIX_DATE", "");

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {

		}
		return bagout;
	}

	/**
	 * MKK_TM72_ADD
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM72_ADD)
 public static CSBag processNewNevi(CSBag inBag) throws CSException {
		CSBag bagout = new CSBag();
		SP spout = null;
		try {
			String purpose = SecuritiesConstants.PURPOSE_NEW_SEC_NOMINEE_BEARER;

			spout = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, purpose);
			SPUtil.copyCSBagIntoSP(inBag, spout);
			TM72.newNevi(spout);

			createSuccessScreenMessage(bagout, spout.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return bagout;
	}
}
