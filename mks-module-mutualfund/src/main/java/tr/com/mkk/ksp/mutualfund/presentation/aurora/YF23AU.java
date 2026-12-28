/*
 * Created on 31.May.2006
 *
 * To change the template for this generated file go to Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.mutualfund.presentation.aurora;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundCptIncreases;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class YF23AU extends AuroraScreenUI {
	/**
	 * MKK_YF23_ONAYIPTAL_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YF23_ONAYIPTAL_PROCESS, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YF23_ONAYIPTAL_PROCESS)
 public static CSBag yf23OnayIptalProcess(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();

		String type = inbag.get("PROCESS_TYPE").toString();

		try {
			session = HibernateUtil.getSession();
			if (type.equals("INC_LOAD")) {
				StringBuilder dataQuery = new StringBuilder();

				dataQuery.append("select mfcpti from MfundCptIncreases mfcpti " +
						"where mfcpti.opStat = :opStat " +
						"and mfcpti.bsFlag = :bsFlag ");
				if (!inbag.get("MBR_ID").toString().equals(KSPConstants.MKK_CODE)) {
					dataQuery.append("and mfcpti.mbrIdOid = :mbrIdOid ");
				}

				Query<?> query = session.createQuery(dataQuery.toString());

				query.setParameter("opStat", "GR");
				query.setParameter("bsFlag", "I");

				if (!inbag.get("MBR_ID").toString().equals(KSPConstants.MKK_CODE)) {
					query.setParameter("mbrIdOid", MutualFundUtil.getMemberById(inbag.get("MBR_ID").toString()).getAsString("MBR_OID"));
				}

				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					MfundCptIncreases mfcpti = (MfundCptIncreases) list.get(i);
					bagout.put("YF23_LIST", i, "OBJID", mfcpti.getObjid());
					SP addDefSp = MutualFundUtil.getSecAddDefByOid(mfcpti.getAddDefCodeOid());
					if (addDefSp != null && addDefSp.existsKey("ADD_DEF_CODE"))
						bagout.put("YF23_LIST", i, "ADD_DEF_CODE", addDefSp.getAsString("ADD_DEF_CODE"));
					SP isinMicSp = MutualFundUtil.getDefinedIsinMicByOid(mfcpti.getIsinMicOid());
					if (isinMicSp.existsKey("ISIN")) {
						bagout.put("YF23_LIST", i, "MEMBERID",
						        MutualFundUtil.getMemberByOid(isinMicSp.getAsString("ISSUER_MBR_OID")).getAsString(MutualFundConstants.LBL_MBR_ID));
						bagout.put("YF23_LIST", i, "ISIN", isinMicSp.getAsString("ISIN"));
						bagout.put("YF23_LIST", i, "MIC", isinMicSp.getAsString("MIC"));
					}
					bagout.put("YF23_LIST", i, "ISLEM_TARIHI", MKKDateTimeUtil.formatAsDateTimeDot(mfcpti.getIncDate()));
					bagout.put("YF23_LIST", i, "BS_FLAG", mfcpti.getBsFlag());
					SP messageSp = MutualFundUtil.getMessageByOId(mfcpti.getMsgIdOid());
					if (messageSp.existsKey("MESSAGE_ID"))
						bagout.put("YF23_LIST", i, "MESSAGE_ID", messageSp.getAsString("MESSAGE_ID"));
					bagout.put("YF23_LIST", i, "OP_STAT", mfcpti.getOpStat());
					bagout.put("YF23_LIST", i, "AMOUNT", mfcpti.getMfIncAmount().toString());
					bagout.put("YF23_LIST", i, "PREV_AMOUNT", mfcpti.getMfPrevAmount().toString());
					bagout.put("YF23_LIST", i, "ARTAZALNEDENI", mfcpti.getOpReason());
					bagout.put("YF23_LIST", i, "ACIKLAMA", mfcpti.getExplanation());
				}
			}
			else if (type.equals("DEC_LOAD")) {
				Query<?> query = session.createQuery("select mfcpti from MfundCptIncreases mfcpti " +
						"where mfcpti.opStat = :opStat " +
						"and mfcpti.bsFlag = :bsFlag " +
						(!inbag.get("MBR_ID").toString().equals(KSPConstants.MKK_CODE) ? "and mfcpti.mbrIdOid = :mbrIdOid " : "")

				);

				query.setParameter("opStat", "GR");
				query.setParameter("bsFlag", "D");

				if (!inbag.get("MBR_ID").toString().equals(KSPConstants.MKK_CODE)) {
					query.setParameter("mbrIdOid", MutualFundUtil.getMemberById(inbag.get("MBR_ID").toString()).getAsString("MBR_OID"));
				}

				List list = query.list();
				for (int i = 0; i < list.size(); i++) {
					MfundCptIncreases mfcpti = (MfundCptIncreases) list.get(i);
					bagout.put("YF23_LIST", i, "OBJID", mfcpti.getObjid());
					SP addDefSp = MutualFundUtil.getSecAddDefByOid(mfcpti.getAddDefCodeOid());
					if (addDefSp != null && addDefSp.existsKey("ADD_DEF_CODE"))
						bagout.put("YF23_LIST", i, "ADD_DEF_CODE", addDefSp.getAsString("ADD_DEF_CODE"));
					SP isinMicSp = MutualFundUtil.getDefinedIsinMicByOid(mfcpti.getIsinMicOid());
					if (isinMicSp.existsKey("ISIN")) {
						bagout.put("YF23_LIST", i, "MEMBERID",
								MutualFundUtil.getMemberByOid(isinMicSp.getAsString("ISSUER_MBR_OID")).getAsString(MutualFundConstants.LBL_MBR_ID));
						bagout.put("YF23_LIST", i, "ISIN", isinMicSp.getAsString("ISIN"));
						bagout.put("YF23_LIST", i, "MIC", isinMicSp.getAsString("MIC"));
					}
					bagout.put("YF23_LIST", i, "ISLEM_TARIHI", mfcpti.getIncDate().toString());
					bagout.put("YF23_LIST", i, "BS_FLAG", mfcpti.getBsFlag());
					SP messageSp = MutualFundUtil.getMessageByOId(mfcpti.getMsgIdOid());
					if (messageSp.existsKey("MESSAGE_ID"))
						bagout.put("YF23_LIST", i, "MESSAGE_ID", messageSp.getAsString("MESSAGE_ID"));
					bagout.put("YF23_LIST", i, "OP_STAT", mfcpti.getOpStat());
					bagout.put("YF23_LIST", i, "AMOUNT", mfcpti.getMfIncAmount().toString());
					bagout.put("YF23_LIST", i, "PREV_AMOUNT", mfcpti.getMfPrevAmount().toString());
					bagout.put("YF23_LIST", i, "ARTAZALNEDENI", mfcpti.getOpReason().toString());
					bagout.put("YF23_LIST", i, "ACIKLAMA", mfcpti.getExplanation());
				}
			}
			else {
				String purpose = "";
				if (type.equals("INC_APP")) {
					purpose = MutualFundConstants.PURPOSE_INCREASE_SHARE;
				}
				else if (type.equals("DEC_APP")) {
					purpose = MutualFundConstants.PURPOSE_DECREASE_SHARE;
				}
				else if (type.equals("CANCEL")) {
					purpose = MutualFundConstants.PURPOSE_CANCEL_SHARE_AMOUNT_CHANGE;
				}
				else
					ExceptionHandler.throwCSException("Onay veya İptal dışında işlem yapılamaz.");

				SP spout = createMessage(inbag, KSPConstants.YATIRIM_FONU, purpose);
				boolean selected = false;
				for (int i = 0; i < inbag.getSize("YF23_LIST"); i++) {
					if (inbag.get("YF23_LIST", i, "SELECTION").toString().equals("1")) {
						selected = true;
						spout.put("MF_CPT_OBJID", inbag.get("YF23_LIST", i, "OBJID").toString());
						if (type.equals("INC_APP"))
							spout.setServiceName(MksServiceEnum.YF_INCREASE_SHARE);
						else if (type.equals("DEC_APP"))
							spout.setServiceName(MksServiceEnum.YF_DECREASE_SHARE);
						else if (type.equals("CANCEL"))
							spout.setServiceName(MksServiceEnum.YF_CANCEL_SHARE_AMOUNT_CHANGE);
						ServiceExecuter.execute(spout);
					}
				}
				if (selected) {
					createScreenMessage(bagout, "Mesajınız " + spout.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
				}
				else {
					createScreenMessage(bagout, "İşlem yapılması için en az bir kayıt seçilmelidir. \nMesaj Id : " + spout.getAsString("MESSAGE_ID"));
				}
			}
		}
		catch (KSPException e) {
			handleException(e);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
			handleException(e);
		}
		finally {

		}
		return bagout;
	}
}