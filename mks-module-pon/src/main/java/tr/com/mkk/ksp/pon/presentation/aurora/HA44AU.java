/**
 * 
 */
package tr.com.mkk.ksp.pon.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.pon.internal.PonConstants;
import tr.com.mkk.ksp.pon.internal.PonUtil;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author mcopur
 *
 */
public class HA44AU extends AuroraScreenUI {

	/**
	 * AURORA Servis : MKK_HA44AU_PROCESS
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HA44AU_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HA44AU_PROCESS)
 public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP orderResult = new SP();
		int orderIndex = 1;
		String purpose = "";
		MksServiceEnum serviceName = null;
		try {
			String process = inBag.get("PROCESS").toString();
			if (StringUtils.equals(process, "ONAY_GIRIS")) {
				purpose = PonConstants.PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_KG;
				serviceName = MksServiceEnum.HA44_KABUL_GIRIS;
			}
			else if (StringUtils.equals(process, "KABUL_ONAY")) {
				purpose = PonConstants.PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_KO;
				serviceName = MksServiceEnum.HA44_KABUL_ONAY;
			}
			else if (StringUtils.equals(process, "CANCEL_NEW")) {
				purpose = PonConstants.PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_IP;
				serviceName = MksServiceEnum.HA44_CANCEL;
			}
			else if (StringUtils.equals(process, "IPTAL_GIRIS")) {
				purpose = PonConstants.PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_IG;
				serviceName = MksServiceEnum.HA44_IPTAL_GIRIS;
			}
			else if (StringUtils.equals(process, "IPTAL_ONAY")) {
				purpose = PonConstants.PURPOSE_HA40_OVERSEAS_EXP_LIMITS_MKK_IO;
				serviceName = MksServiceEnum.HA44_IPTAL_ONAY;
			}
			SP spout = createMessage(inBag, KSPConstants.ILK_HALKA_ARZ, purpose);
			if (inBag.existsBagKey("UYE_KODU"))
				spout.put("UYE_KODU", inBag.get("UYE_KODU").toString());
			int tableSize = inBag.getSize(PonConstants.PROMO_AURORA_TABLE);
			boolean selected = false;
			for (int i = 0; i < tableSize; i++) {
				if (inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "Check").toString().equals("1")) {
					selected = true;
					break;
				}
				else
					continue;
			}
			if (!selected)
				ExceptionHandler.throwCSException("Herhangi bir kayıt seçilmiş olmalıdır.");

			for (int i = 0; i < tableSize; i++) {
				if (inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "Check").toString().equals("1")) {
					SP promoSP = new SP();

					try {
						spout.put("ISSUE_LIMIT_NO", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "ISSUE_LIMIT_NO").toString());
						spout.put("ISSUE_AMOUNT", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "ISSUE_AMOUNT").toString());
						spout.put("ISSUE_DATE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "ISSUE_DATE").toString());
						spout.put("OP_TYPE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "OP_TYPE").toString());
						spout.put("ISIN", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "ISIN").toString());
						spout.put("OP_DATE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "OP_DATE").toString());
						spout.put("CURR_DATE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "CURR_DATE").toString());
						spout.put("REFERENCE", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "REFERENCE").toString());
						spout.put("NOMINAL", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "NOMINAL").toString());
						spout.put("ITFA_NOMINAL", inBag.get(PonConstants.PROMO_AURORA_TABLE, i, "ITFA_NOMINAL").toString());

						promoSP.putAll(spout);
						promoSP.put("ORDER_INDEX", orderIndex);
						promoSP.put("PROCESS", process);
						promoSP.setServiceName(serviceName);
						ServiceExecuter.execute(promoSP);

						orderResult.put("LIST", orderIndex, "ERROR_CODE", ErrorConstants._0000_errorCode);
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", "Emriniz başarıyla kaydedilmiştir.");
					}
					catch (KSPException e) {
						MkkLogger.log(MkkLevel.WARN, e);
						orderResult.put("LIST", orderIndex, "ERROR_CODE", e.getCode());
						orderResult.put("LIST", orderIndex, "MESSAGE_ID", spout.getAsString("MESSAGE_ID"));
						orderResult.put("LIST", orderIndex, "ORDER_NO", orderIndex);
						orderResult.put("LIST", orderIndex, "ERROR_DETAILS", e.getMessage());
					}
				}
			}
			createScreenMessage(outBag, PonUtil.getResultMessage(orderResult, spout.getAsString("MESSAGE_ID"), true));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * 
	 * AURORA Servis : MKK_GET_HA44AU_REQUEST_LIST
	 * 
	 * @param CSBag
	 * @return CSBag
	 * @throws CSException
	 * 
	 */

	@AuroraService(serviceName = AuroraServiceEnum.MKK_GET_HA44AU_REQUEST_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_GET_HA44AU_REQUEST_LIST)
 public static CSBag getRequestList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			StringBuilder strBuffer = new StringBuilder();
			strBuffer.append(
					"select o.issueLimitNo, o.issueAmount, o.issueDate, o.opType, isin.isin, to_date(o.opDate), to_date(o.currDate), to_date(o.redemptionDate), o.reference, o.nominal, o.itfaNominal ");
			strBuffer.append("from OverseasExpOp o, Isin isin, IsinsMic mic, Member m ");
			strBuffer.append(" where m.objid = isin.mbrIdOid ");
			strBuffer.append(" and isin.objid = mic.isin ");
			strBuffer.append(" and mic.objid = o.isinMicOid ");
			strBuffer.append(" and o.opStat = :opStat ");
			strBuffer.append(" and (o.check is null or o.check= 'Y') ");
			if (inBag.get("OP_STAT").toString().equals("KO")) {
				strBuffer.append(" and o.opType = 'A' ");
			}
			else if (inBag.get("OP_STAT").toString().equals("IG")) {
				strBuffer.append(" and o.opType = 'I' ");
			}
			else {
				strBuffer.append(" and o.opType <> 'I' ");
			}
			if (inBag.existsBagKey("MBR_ID") && !"".equals(inBag.get("MBR_ID").toString())) {
				strBuffer.append("and m.mbrId = :mbrId ");
			}
			if (inBag.existsBagKey("ISIN") && !"".equals(inBag.get("ISIN").toString())) {
				strBuffer.append("and isin.isin = :isin ");
			}
			if (inBag.existsBagKey("REFERENCE") && !"".equals(inBag.get("REFERENCE").toString())) {
				strBuffer.append("and o.reference = :reference");
			}
			if (inBag.existsBagKey("LIMIT_NO") && !"".equals(inBag.get("LIMIT_NO").toString())) {
				strBuffer.append("and o.issueLimitNo = :issueLimitNo");
			}
			Query<?> query = session.createQuery(strBuffer.toString());
			query.setParameter("opStat", inBag.get("OP_STAT").toString());
			if (inBag.existsBagKey("MBR_ID") && !"".equals(inBag.get("MBR_ID").toString())) {
				query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			}
			if (inBag.existsBagKey("ISIN") && !"".equals(inBag.get("ISIN").toString())) {
				query.setParameter("isin", inBag.get("ISIN").toString());
			}
			if (inBag.existsBagKey("REFERENCE") && !"".equals(inBag.get("REFERENCE").toString())) {
				query.setParameter("reference", inBag.get("REFERENCE").toString());
			}
			if (inBag.existsBagKey("LIMIT_NO") && !"".equals(inBag.get("LIMIT_NO").toString())) {
				query.setParameter("issueLimitNo", inBag.get("LIMIT_NO").toString());
			}
			List<?> list = query.list();
			for (int i = 0; i < list.size(); i++) {
				Object[] prEntry = (Object[]) list.get(i);
				outBag.put("LIST", i, "ISSUE_LIMIT_NO", prEntry[0] != null ? prEntry[0].toString() : "");
				outBag.put("LIST", i, "ISSUE_AMOUNT", prEntry[1] != null ? prEntry[1].toString() : "");
				outBag.put("LIST", i, "ISSUE_DATE", prEntry[2] != null ? MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(prEntry[2].toString())) : "");
				outBag.put("LIST", i, "OP_TYPE", prEntry[3] != null ? prEntry[3].toString() : "");
				outBag.put("LIST", i, "ISIN", prEntry[4] != null ? prEntry[4].toString() : "");
				outBag.put("LIST", i, "OP_DATE", prEntry[5] != null ? MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(prEntry[5].toString())) : "");
				outBag.put("LIST", i, "CURR_DATE", prEntry[6] != null ? MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(prEntry[6].toString())) : "");
				outBag.put("LIST", i, "REDEMPTION_DATE", prEntry[7] != null ? MKKDateTimeUtil.formatAsMKKDate(MKKDateTimeUtil.parseOracleDateTimeFormattedString(prEntry[7].toString())) : "");
				outBag.put("LIST", i, "REFERENCE", prEntry[8] != null ? prEntry[8].toString() : "");
				outBag.put("LIST", i, "NOMINAL", prEntry[9] != null ? prEntry[9].toString() : "");
				outBag.put("LIST", i, "ITFA_NOMINAL", prEntry[10] != null ? prEntry[10].toString() : "");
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