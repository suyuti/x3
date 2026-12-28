package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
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
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParamEntry;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author merden
 */
public class YF71AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * Fon kurucusu üye tarafından fon alım satıma yetkili üyelerini ve alım satım son zaman parametreleri girişini onaylar.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF71_CONFIRM)
 public static CSBag confirm(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		boolean secili = false;
		try {
			spin.putAll(createMessage(inBag, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_CONFIRM_YF71_REQUEST));
			spin.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC_CODE).toString());
			spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN_CODE).toString());
			spin.put("OP_STAT", inBag.get("OP_STAT").toString());

			for (int i = 0; i < inBag.getSize(MutualFundConstants.LBL_TABLE); i++) {
				if (inBag.get(MutualFundConstants.LBL_TABLE, i, "SECENEK").toString().equals("1")
						&& StringUtils.isNotEmpty(inBag.get(MutualFundConstants.LBL_TABLE, i, "OBJID").toString())) {
					secili = true;
					break;
				}
				else
					continue;
			}
			if (!secili)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");
			int index = 0;

			for (int i = 0; i < inBag.getSize(MutualFundConstants.LBL_TABLE); i++) {
				if (inBag.get(MutualFundConstants.LBL_TABLE, i, "SECENEK").toString().equals("1")) {
					spin.put(MutualFundConstants.LBL_MEMBERS_LC, index, MutualFundConstants.LBL_MEMBERCODE_LC, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_PERM_MEMBER).toString());
					spin.put(MutualFundConstants.LBL_MEMBERS_LC, index, MutualFundConstants.LBL_REQ_LASTTIME, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_REQ_LASTTIME).toString());
					spin.put(MutualFundConstants.LBL_MEMBERS_LC, index, MutualFundConstants.LBL_DAY_FOR_NOTIFICATION,
							inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_DAY_FOR_NOTIFICATION).toString());
					spin.put(MutualFundConstants.LBL_MEMBERS_LC, index, MutualFundConstants.LBL_OBJID, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_OBJID).toString());
					index++;
				}
			}
			spin.setServiceName(MksServiceEnum.PARAMETER_CONFIRM_MUT_FUND);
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
	 * Fon kurucusu üye tarafından fon alım satıma yetkili üyelerini ve alım satım son zaman parametreleri kayıtları için iptal girişi.
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF71_CANCEL, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF71_CANCEL)
 public static CSBag cancel(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spin = new SP();
		int orderIndex = 1;
		try {
			spin.putAll(createMessage(inBag, KSPConstants.YATIRIM_FONU, MutualFundConstants.PURPOSE_CANCEL_YF71_REQUEST));
			boolean secili = false;
			for (int i = 0; i < inBag.getSize(MutualFundConstants.LBL_TABLE); i++) {
				if (inBag.get(MutualFundConstants.LBL_TABLE, i, "SECENEK").toString().equals("1")
						&& StringUtils.isNotEmpty(inBag.get(MutualFundConstants.LBL_TABLE, i, "OBJID").toString())) {
					secili = true;
					break;
				}
			}
			if (!secili)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			spin.put("OP_STAT", inBag.get("OP_STAT").toString());
			spin.setServiceName(MksServiceEnum.PARAMETER_CANCEL_MUT_FUND);

			for (int i = 0; i < inBag.getSize(MutualFundConstants.LBL_TABLE); i++) {
				if (inBag.get(MutualFundConstants.LBL_TABLE, i, "SECENEK").toString().equals("1")) {
					spin.put(MutualFundConstants.LBL_ORDER_INDEX, orderIndex);
					spin.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC_CODE).toString());
					spin.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN_CODE).toString());
					spin.put(MutualFundConstants.LBL_MEMBERCODE_LC, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_PERM_MEMBER).toString());
					spin.put(MutualFundConstants.LBL_REQ_LASTTIME, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_REQ_LASTTIME).toString());
					spin.put("DAY_FOR_NOTIFICATION", inBag.get(MutualFundConstants.LBL_TABLE, i, "DAY_FOR_NOTIFICATION").toString());
					spin.put(MutualFundConstants.LBL_OBJID, inBag.get(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_OBJID).toString());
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
	 * YF71 ekranı için kayıt listeleme aurora servisi
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF71_LIST_MFUNDSMBRPARAMS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF71_LIST_MFUNDSMBRPARAMS)
 public static CSBag listMfundMbrParamEntry(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP tmpSP = new SP();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
					"select mf from MfundMbrParamEntry as mf where mf.isinMicOid=:isinMicOid and mf.opStat =:opStat and mf.opType=:opType ");
			tmpSP.put(MutualFundConstants.LBL_ISIN, inBag.get(MutualFundConstants.LBL_ISIN_CODE).toString());
			tmpSP.put(MutualFundConstants.LBL_MIC, inBag.get(MutualFundConstants.LBL_MIC_CODE).toString());
			tmpSP.setServiceName(MksServiceEnum.SECURITIES_GET_DEFINED_ISIN_MIC);
			tmpSP = ServiceExecuter.execute(tmpSP);
			query.setParameter("isinMicOid", (tmpSP.existsKey(MutualFundConstants.LBL_ISIN_MIC_OID)) ? tmpSP.get(MutualFundConstants.LBL_ISIN_MIC_OID).toString() : "");
			if (inBag.get("OP_STAT").toString().equals(MutualFundConstants.OP_STAT_GIRIS))
				query.setParameter("opStat", MutualFundConstants.OP_STAT_GIRIS);
			else
				query.setParameter("opStat", MutualFundConstants.OP_STAT_SILME);
			query.setParameter("opType", MutualFundConstants.OP_TYPE_AKTIF);

			Iterator it = query.iterate();
			for (int i = 0; it.hasNext(); ++i) {
				MfundMbrParamEntry mfundMbrParamEntry = (MfundMbrParamEntry) it.next();
				tmpSP.put(MutualFundConstants.LBL_OID, mfundMbrParamEntry.getMbrIdOid());
				tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
				SP member = ServiceExecuter.execute(tmpSP);
				outBag.put(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_PERM_MEMBER, member.get(MutualFundConstants.LBL_MBR_ID).toString());
				outBag.put(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_PERM_MEMBER_DESC, member.get(MutualFundConstants.LBL_MBR_TITLE).toString());
				outBag.put(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_REQ_LASTTIME, mfundMbrParamEntry.getLatestNotTime());
				outBag.put(MutualFundConstants.LBL_TABLE, i, "DAY_FOR_NOTIFICATION", mfundMbrParamEntry.getDaysForNotification().toString());
				outBag.put(MutualFundConstants.LBL_TABLE, i, MutualFundConstants.LBL_OBJID, mfundMbrParamEntry.getObjid());
			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);

		}
		finally {

		}
		return outBag;
	}

}