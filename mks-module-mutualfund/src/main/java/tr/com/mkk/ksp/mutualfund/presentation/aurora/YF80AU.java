package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FOUNDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SECENEK;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;

/**
 * @author merden
 */
public class YF80AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * Alım-Satıma yetkilendirilmiş üyenin fon kurucusu tarafından sisteme aktarılan alım satım son zaman parametrelerini için giriş işlemi.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF80_SAVE)
 public static CSBag save(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		
		try {
			spin.putAll(createMessage(inBag, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_NEW_YF80_REQUEST));
			spin.put(PARAM_KEY_FOUNDER, inBag.get(PARAM_KEY_FOUNDER).toString());
			spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN_CODE).toString());
			int index = 0;
			boolean secili = false;
			for (int i = 0; i < inBag.getSize(MutualFundConstants.LBL_TABLE); i++) {
				if (inBag.get(MutualFundConstants.LBL_TABLE, i, PARAM_KEY_SECENEK).toString().equals("1")) {
					secili = true;
					break;
				}
			}
			if (!secili)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			for (int i = 0; i < inBag.getSize(MutualFundConstants.LBL_TABLE); i++) {
				if (inBag.get(MutualFundConstants.LBL_TABLE, i, PARAM_KEY_SECENEK).toString().equals("1")) {
					spin.put(MutualFundConstants.LBL_MEMBERS_LC, index, MutualFundConstants.LBL_MEMBERCODE_LC, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_PERM_MEMBER).toString());
					spin.put(MutualFundConstants.LBL_MEMBERS_LC, index, PARAM_KEY_FOUNDER, inBag.get(MutualFundConstants.LBL_TABLE, i, PARAM_KEY_FOUNDER).toString());
					spin.put(MutualFundConstants.LBL_MEMBERS_LC, index, MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_ISIN).toString());
					spin.put(MutualFundConstants.LBL_MEMBERS_LC, index, MutualFundConstants.LBL_OBJID, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_OBJID).toString());
					index++;
				}
			}

			spin.setServiceName(MksServiceEnum.YF80_OPEN_MUT_FUND);
			ServiceExecuter.execute(spin);
			createScreenMessage(outBag, " Mesaj No : " + spin.getAsString(MutualFundConstants.LBL_MESSAGE_ID) + " -- Kaydınız sisteme kaydedilmiştir.");
		}
		catch (KSPException e) {
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, e.getCode());
			spin.put(MutualFundConstants.LBL_ERROR_DETAILS, e.getMessage());
			try {
				ServiceExecuter.executeInNewTx(spin);
			}
			catch (KSPException e1) {
				ExceptionHandler.throwCSException(e1);
			}
			handleException(e);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Alım-Satıma yetkilendirilmiş üyenin fon kurucusu tarafından sisteme aktarılan alım satım son zaman parametrelerini için silme giriş işlemi.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF80_DELETE)
 public static CSBag delete(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		int orderIndex = 1;
		try {
			spin.putAll(createMessage(inBag, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_DELETE_YF80_REQUEST));
			boolean secili = false;
			for (int i = 0; i < inBag.getSize(MutualFundConstants.LBL_TABLE); i++) {
				if (inBag.get(MutualFundConstants.LBL_TABLE, i, PARAM_KEY_SECENEK).toString().equals("1")) {
					secili = true;
					break;
				}
			}
			if (!secili)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			for (int i = 0; i < inBag.getSize(MutualFundConstants.LBL_TABLE); i++) {
				if (inBag.get(MutualFundConstants.LBL_TABLE, i, PARAM_KEY_SECENEK).toString().equals("1")) {
					spin.put(MutualFundConstants.LBL_ORDER_INDEX, orderIndex);
					spin.put(PARAM_KEY_FOUNDER, inBag.get(MutualFundConstants.LBL_TABLE, i, PARAM_KEY_FOUNDER).toString());
					spin.put(MutualFundConstants.LBL_MEMBERCODE_LC, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_PERM_MEMBER).toString());
					spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_ISIN).toString());
					spin.put(MutualFundConstants.LBL_OBJID, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_OBJID).toString());
					spin.setServiceName(MksServiceEnum.YF80_DELETE_MUT_FUND);
					ServiceExecuter.execute(spin);
					orderIndex++;
				}
			}
			createScreenMessage(outBag, " Mesaj No : " + spin.getAsString(MutualFundConstants.LBL_MESSAGE_ID) + " -- Silme işleminiz sisteme kaydedilmiştir.");
		}
		catch (KSPException e) {
			spin.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			spin.put(MutualFundConstants.LBL_ORDER_INDEX, 1);
			spin.put(MutualFundConstants.LBL_ERROR_CODE, e.getCode());
			spin.put(MutualFundConstants.LBL_ERROR_DETAILS, e.getMessage());
			try {
				ServiceExecuter.executeInNewTx(spin);
			}
			catch (KSPException e1) {
				ExceptionHandler.throwCSException(e1);
			}
			handleException(e);
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * YF80 ekranı için kayıt listeleme aurora servisi MKK_YF80_LIST_MFUNDSMBRPARAMS
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF80_LIST_MFUNDSMBRPARAMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF80_LIST_MFUNDSMBRPARAMS)
 public static CSBag listMfundMbrParams(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tmpSP = new SP();
		try {
								
			tmpSP.put(MutualFundConstants.LBL_MEMBER_ID, CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString());
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
			SP member = ServiceExecuter.execute(tmpSP);
			tmpSP.clear();
			
			Session session = HibernateUtil.getSession();	
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select                              ");
			queryBuilder.append("          mf.objid,                   ");
			queryBuilder.append("          mbr.mbrId,                  ");
			queryBuilder.append("          mf.mbrIdOid,                ");
			queryBuilder.append("          im.isin.isin                ");
			queryBuilder.append("    from                              ");
			queryBuilder.append("          MfundMbrParams as mf,       ");
			queryBuilder.append("          IsinsMic as im,             ");
			queryBuilder.append("          Member as mbr               ");
			queryBuilder.append("   where                              ");
			queryBuilder.append("          mf.isinMicOid=im.objid      ");
			queryBuilder.append("     and  im.isin.isin=:isin          ");
			queryBuilder.append("     and  im.isin.mbrIdOid=mbr.objid  ");
			queryBuilder.append("     and  mbr.mbrId=:mbrId            ");
			queryBuilder.append("     and  mf.mbrIdOid=:sessionMbrOid  ");
			queryBuilder.append("     and  mf.opStat=:opStat           ");
			
			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			query.setParameter("isin", inBag.get("ISIN_CODE").toString());
			query.setParameter("mbrId", inBag.get(PARAM_KEY_FOUNDER).toString());
			query.setParameter("sessionMbrOid", member.getAsString("MBR_OID"));
			query.setParameter("opStat", inBag.get("OP_STAT").toString());		

			member.clear();
			
			List<Object[]> list = query.list();
			int index = 0;
			for(Object[] objectItem : list) {
				outBag.put(MutualFundConstants.LBL_TABLE, index, PARAM_KEY_FOUNDER, objectItem[1].toString());
				tmpSP.put(MutualFundConstants.LBL_OID, objectItem[2].toString());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				member = ServiceExecuter.execute(tmpSP);
				outBag.put(MutualFundConstants.LBL_TABLE, index, MutualFundConstants.LBL_PERM_MEMBER, member.get(MutualFundConstants.LBL_MBR_ID).toString());
				outBag.put(MutualFundConstants.LBL_TABLE, index, MutualFundConstants.LBL_OBJID, objectItem[0].toString());
				outBag.put(MutualFundConstants.LBL_TABLE, index, MutualFundConstants.LBL_ISIN, objectItem[3].toString());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}