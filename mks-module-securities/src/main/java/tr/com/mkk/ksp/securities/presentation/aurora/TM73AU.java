/*
 * Created on 28.Mar.2007
 *
 * Window - Preferences - Java - Code Style - Code Templates
 */
package tr.com.mkk.ksp.securities.presentation.aurora;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECKED;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEVI_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;

import java.util.Date;
import java.util.List;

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
import tr.com.mkk.ksp.securities.internal.SecuritiesConstants;

/**
 * @author meroglu
 *
 */
public class TM73AU extends AuroraScreenUI {

	/**
	 * MKK_TM73_LIST
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM73_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TM73_LIST)
	public static CSBag listNevi(CSBag inbag) throws CSException {
		CSBag bagout = new CSBag();

		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select isinmic.isin.isin, isinmic.mic.mic, snbe.nomBearer, snbe.mixDate, snbe.objid ");
			queryBuilder.append("  from SecNomBearerEntry as snbe, IsinsMic as isinmic                               ");
			queryBuilder.append(" where snbe.isinMicOid = isinmic.objid                                              ");
			queryBuilder.append("   and isinmic.isin.isin like :isin                                                 ");
			queryBuilder.append("   and isinmic.mic.mic = :mic                                                       ");
			queryBuilder.append("   and snbe.opStat = :statu                                                         ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("isin" , inbag.get(PARAM_KEY_ISIN_CODE).toString() + "%");
			query.setParameter("mic"  , inbag.get(PARAM_KEY_MIC_CODE).toString());
			query.setParameter("statu", SecuritiesConstants.NEVI_OP_STAT_ENTRY);
			List<Object[]> list = query.list();
			
			Object[] obj = null;
			for (int i = 0; i < list.size(); i++) {
				obj = list.get(i);

				bagout.put(PARAM_KEY_NEVI_TABLE, i, PARAM_KEY_ISIN, obj[0].toString());
				bagout.put(PARAM_KEY_NEVI_TABLE, i, PARAM_KEY_MIC , obj[1].toString());

				switch (obj[2].toString().charAt(0)) {
				case 'N':
					bagout.put(PARAM_KEY_NEVI_TABLE, i, "NEVI", "Nama");
					break;
				case 'H':
					bagout.put(PARAM_KEY_NEVI_TABLE, i, "NEVI", "Hamiline");
					break;
				case 'K':
					bagout.put(PARAM_KEY_NEVI_TABLE, i, "NEVI", "Karışık");
					break;
				default:
					break;
				}
				
				if (obj[3] != null)
					bagout.put(PARAM_KEY_NEVI_TABLE, i, "MIX_DATE", MKKDateTimeUtil.formatAsMKKDate((Date) obj[3]));
				else
					bagout.put(PARAM_KEY_NEVI_TABLE, i, "MIX_DATE", "");

				bagout.put(PARAM_KEY_NEVI_TABLE, i, PARAM_KEY_OBJID, obj[4].toString());

			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return bagout;
	}

	/**
	 * MKK_TM73_APPROVE
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM73_APPROVE)
	public static CSBag processApproveNevi(CSBag inBag) throws CSException {
		CSBag bagout = new CSBag();

		try {
			SP messageSP = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_APPROVE_SEC_NOMINEE_BEARER);

			SP serviceSP = new SP(messageSP); 
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM73_APPROVE);
			
			boolean selected = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_NEVI_TABLE); i++) {
				if (inBag.get(PARAM_KEY_NEVI_TABLE, i, PARAM_KEY_CHECKED).toBoolean()) {
					selected = true;
					serviceSP.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_NEVI_TABLE, i, PARAM_KEY_OBJID).toString());
					ServiceExecuter.execute(serviceSP);
				}
			}
			
			if (selected)
				createSuccessScreenMessage(bagout, messageSP.getAsString(PARAM_KEY_MESSAGE_ID));
			else
				createScreenMessage(bagout, "İşlem yapılması için en az bir kayıt seçilmelidir. \nMesaj Id : " + messageSP.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return bagout;
	}

	/**
	 * MKK_TM73_CANCEL
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_TM73_CANCEL)
	public static CSBag processCancelNevi(CSBag inBag) throws CSException {
		CSBag bagout = new CSBag();

		try {
			SP messageSP = createMessage(inBag, KSPConstants.KIYMET_TANIMLAMA, SecuritiesConstants.PURPOSE_CANCEL_SEC_NOMINEE_BEARER);
			
			SP serviceSP = new SP(messageSP); 
			serviceSP.setServiceName(MksServiceEnum.SECURITIES_TM73_CANCEL);
			
			boolean selected = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_NEVI_TABLE); i++) {
				if (inBag.get(PARAM_KEY_NEVI_TABLE, i, PARAM_KEY_CHECKED).toBoolean()) {
					selected = true;
					serviceSP.put(PARAM_KEY_OBJID, inBag.get(PARAM_KEY_NEVI_TABLE, i, PARAM_KEY_OBJID).toString());
					ServiceExecuter.execute(serviceSP);
				}
			}
			
			if (selected)
				createSuccessScreenMessage(bagout, messageSP.getAsString(PARAM_KEY_MESSAGE_ID));
			else
				createScreenMessage(bagout, "İşlem yapılması için en az bir kayıt seçilmelidir. \nMesaj Id : " + messageSP.getAsString(PARAM_KEY_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return bagout;
	}
}