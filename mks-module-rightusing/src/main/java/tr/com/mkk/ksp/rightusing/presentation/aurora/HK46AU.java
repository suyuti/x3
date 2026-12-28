package tr.com.mkk.ksp.rightusing.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_IS_VARANT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MIC;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SEC_CLASS_CODE;

import java.util.Iterator;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.rightusing.internal.RightUsingConstants;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.UnusedShareDels;


/**
 * Kullanılamayan Payların İptali İşlemleri
 * 
 * @author hpekgoz
 */
public class HK46AU extends AuroraScreenUI {

	/**
	 * Kullanılmayan Payların havuzdan iptali Onay ve İptal İşlemlerini yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK46_APPROVE_OR_CANCEL_SELECTED)
 public static CSBag approveOrCancelSelected(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();
		String purpose = "";

		try {
			String processType = inBag.get("PROCESS_TYPE").toString();
			if (processType.equals("1")) // Onay
				purpose = RightUsingConstants.PURPOSE_APPROVE_PAY_IPTALI;
			else if (processType.equals("2")) // Iptal
				purpose = RightUsingConstants.PURPOSE_CANCEL_PAY_IPTALI;
			spIn.put("VERSION", KSPConstants.VERSION);

			try {
				SP spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

				spIn.putAll(spOut);
			}
			catch (KSPException e1) {
				throw e1;
			}

			int count = inBag.getSize("LIST");
			int index = 1;
			spIn.put("NEW_TX", true);
			for (int i = 0; i < count; i++) {
				if (inBag.get("LIST", i, "IS_SELECTED").toString().equals("1")) {
					spIn.put("ORDER_INDEX", index);
					spIn.put("REF_NO", inBag.get("LIST", i, "REF_NO").toString());
					spIn.put("MBR_ID", inBag.get("MBR_ID").toString());
					spIn.put("RU_MBR_ID", inBag.get("LIST", i, "RU_MBR_ID").toString());
					spIn.put("RU_ISIN", inBag.get("LIST", i, "RU_ISIN").toString());
					spIn.put("RU_ADD_DEF", inBag.get("LIST", i, "RU_ADD_DEF").toString());
					spIn.put("ORG_CLASS", inBag.get("ORG_CLASS").toString());
					spIn.put("LIMIT_INCREASE_CANCEL_FLAG", inBag.get("LIST", i, "LIMIT_INCREASE_CANCEL_FLAG").toBoolean());
					if (processType.equals("1")) // Onay
						spIn.setServiceName(MksServiceEnum.MKK_HK_46_PROCESS_APPROVE);
					else if (processType.equals("2")) // Iptal
						spIn.setServiceName(MksServiceEnum.MKK_HK_46_PROCESS_CANCEL);

					ServiceExecuter.execute(spIn);
					index++;
				}
			}

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"));
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

	/**
	 * Kullanılmayan Payların havuzdan iptali Onay ve İptal ekranında bulunan tabloyu doldurmak için gerekli bilgileri döner.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK46_GET_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HK46_GET_LIST)
 public static CSBag getList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		String refNo;

		if (inBag.existsBagKey("REF_NO"))
			refNo = inBag.get("REF_NO").toString();
		else
			refNo = "";

		Session session = null;
		Iterator<UnusedShareDels> it = null;
		try {
			session = HibernateUtil.getSession();

			Query<UnusedShareDels> query = null;
			if (refNo.equals("") && !inBag.get("MBR_ID").toString().equals("MKK") && inBag.get("ORG_CLASS").toString().equals(KSPConstants.IHRACCI)) {
				query = session.createQuery("select unusedShares from UnusedShareDels unusedShares, Member mbr "
				        + "where unusedShares.refNo like :refNo"
				        + "  and unusedShares.opStat = :opStat "
				        + "  and mbr.objid = unusedShares.mbrIdOid "
				        + "  and mbr.mbrId = :mbrId ");

				query.setParameter("refNo", "%" + refNo);
				query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
				query.setParameter("mbrId", inBag.get("MBR_ID").toString());
			}
			else {
				query = session.createQuery("select unusedShares from UnusedShareDels unusedShares "
				        + "where unusedShares.refNo like :refNo"
				        + "  and unusedShares.opStat=:opStat");

				query.setParameter("refNo", "%" + refNo);
				query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
			}

			it = query.iterate();
			int index = 0;
			UnusedShareDels unusedShares;
			while (it.hasNext()) {
				unusedShares = it.next();
				outBag.put("LIST", index, "REF_NO", unusedShares.getRefNo());

				String ruMbrId = null;
				SP ruMbrIdSP = RightUsingUtil.call_ACCOUNT_GET_MEMBER("", unusedShares.getMbrIdOid(), "");
				if (ruMbrIdSP.existsKey("MBR_ID"))
					ruMbrId = ruMbrIdSP.getAsString("MBR_ID");

				outBag.put("LIST", index, "RU_MBR_ID", ruMbrId);

				SP spIsinMic = RightUsingUtil.getIsinMicFromOid(unusedShares.getIsinMicOid());
				outBag.put("LIST", index, "RU_ISIN", spIsinMic.getAsString("ISIN"));
				outBag.put("LIST", index, "RU_ADD_DEF", RightUsingUtil.getAddDefCode(unusedShares.getAddDefCodeOid()));
				outBag.put("LIST", index, "OP_STAT", unusedShares.getOpStat());
				outBag.put("LIST", index, "AMOUNT", unusedShares.getAmount().toString());
				outBag.put("LIST", index, "LIMIT_INCREASE_CANCEL_FLAG", unusedShares.getLimitIncreaseCancelFlag());
				outBag.put("LIST", index, "LMT_ISSUE_SUB_LIMIT_SPAN_REF_NO", unusedShares.getSubLimitSpanRefNo());

				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}

		return outBag;
	}

	/**
	 * Kullanılmayan Payların havuzdan iptali Kayıt işlemini yapar.
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK46_NEW_CANCEL_PROCESS)
 public static CSBag create(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP spIn = new SP();

		try {
			String purpose = RightUsingConstants.PURPOSE_NEW_PAY_IPTALI;
			spIn.put("PURPOSE", RightUsingConstants.PURPOSE_NEW_PAY_IPTALI);

			spIn.put("VERSION", KSPConstants.VERSION);
			try {
				SP spOut = new SP();
				SPUtil.copyCSBagIntoSP(inBag, spOut);
				spIn.putAll(spOut);
				spOut = createMessage(inBag, KSPConstants.HAK_KULLANIM, purpose);

				spIn.putAll(spOut);

			}
			catch (KSPException e1) {
				throw e1;
			}

			spIn.put("ORDER_INDEX", "1");
			spIn.setServiceName(MksServiceEnum.MKK_HK_46_PROCESS_NEW);

			SP spOut = ServiceExecuter.execute(spIn);

			createSuccessScreenMessage(outBag, spIn.getAsString("MESSAGE_ID"), "İsteğiniz sistemimize " + spIn.getAsString("MESSAGE_ID") + " mesaj numarası ve " + spOut.getAsString("REF_NO")
					+ "referans numarası ile başarılı bir şekilde kaydedilmiştir");

		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}
	
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HK46_IS_VARANT)
	public static CSBag isVarant(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String isinMicOid = RightUsingUtil.getIsinMicOid(inBag.get(PARAM_KEY_ISIN).toString(), inBag.get(PARAM_KEY_MIC).toString());

			SP secClassSP = new SP();
			secClassSP.setServiceName(MksServiceEnum.SECURITIES_GET_SEC_CLASS_CODE_OID_BY_ISIN_MIC_OID);
			secClassSP.put(PARAM_KEY_ISIN_MIC_OID, isinMicOid);
			secClassSP = ServiceExecuter.execute(secClassSP);

			String secClassCode = secClassSP.getAsString(PARAM_KEY_SEC_CLASS_CODE);

			outBag.put(PARAM_KEY_IS_VARANT, secClassCode.equals(KSPConstants.SECURITY_CLASS_CODE_VARANT));

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}