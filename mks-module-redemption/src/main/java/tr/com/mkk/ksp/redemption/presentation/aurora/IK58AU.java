package tr.com.mkk.ksp.redemption.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.util.SPUtil;
import tr.com.mkk.ksp.redemption.internal.RedemptionConstants;
import tr.com.mkk.ksp.redemption.internal.RedemptionUtil;

public class IK58AU extends AuroraScreenUI {
	/**
	 * MKK_DIBS_ITFA_IK58_LIST
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK58_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK58_LIST)
 public static CSBag dibsIK58List(CSBag inbag) throws CSException {
		Session session = null;
		CSBag bagout = new CSBag();

		try {
			session = HibernateUtil.getSession();

			String opStat = "";
			String issueMbrOid = "";
			StringBuilder queryStr = new StringBuilder();
			queryStr.append(
					"select dpp.objid, mbr.mbrId, mbr.title, dpp.secType.secTypeCode, mbr2.mbrId from DibsPaymentPolicy dpp, Member mbr, Member mbr2 where mbr.objid = dpp.mbrOid and mbr2.objid = dpp.issuerOid ");

			if (!StringUtils.isEmpty(inbag.get("ISSUER_MBR_ID").toString())) {
				issueMbrOid = RedemptionUtil.call_ACCOUNT_GET_MEMBER(inbag.get("ISSUER_MBR_ID").toString(), "").getAsString("MBR_OID");
				queryStr.append("and dpp.issuerOid = :issuerOid ");
			}

			if (!StringUtils.isEmpty(inbag.get("OP_STAT").toString())) {
				opStat = inbag.get("OP_STAT").toString();
				queryStr.append("and dpp.opStat = :opStat ");
			}

			Query<?> query = session.createQuery(queryStr.toString());

			if (!StringUtils.isEmpty(opStat)) {
				query.setParameter("opStat", opStat);
			}

			if (!StringUtils.isEmpty(issueMbrOid)) {
				query.setParameter("issuerOid", issueMbrOid);
			}

			List<?> resultList = query.list();

			for (int i = 0; i < resultList.size(); i++) {
				Object[] row = (Object[]) resultList.get(i);
				bagout.put("TABLE", i, "OBJID", row[0].toString());
				bagout.put("TABLE", i, "ODEME_YAPMA_UYE", row[1].toString());
				bagout.put("TABLE", i, "UNVAN", row[2].toString());
				bagout.put("TABLE", i, "SEC_TYPE_CODE", row[3].toString());
				bagout.put("TABLE", i, "ISSUER_MBR_ID", row[4].toString());
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}

	/**
	 * MKK_DIBS_ITFA_IK58_PROCESS
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK58_PROCESS)
 public static CSBag dibsIK58Process(CSBag inbag) throws CSException {
		CSBag outBag = new CSBag();
		SP spout;

		try {

			String purpose = inbag.get("PURPOSE").toString();

			spout = createMessage(inbag, KSPConstants.ITFA, purpose);

			spout.setServiceName(MksServiceEnum.DIBS_ITFA_IK58_PROCESS);

			SPUtil.copyCSBagIntoSP(inbag, spout);
			spout.removeAll("TABLE");

			if (StringUtils.isEmpty(inbag.get("ISSUER_MBR_ID").toString()) && (purpose.equals(RedemptionConstants.PURPOSE_IK58_NEW) || purpose.equals(RedemptionConstants.PURPOSE_IK58_DELETE)))
				ExceptionHandler.throwCSException("Lütfen uygulayan üye kodu giriniz!");

			SP confirmSP = new SP();
			SP authSP;

			if (purpose.equals(RedemptionConstants.PURPOSE_IK58_NEW)) {
				authSP = askForPrivilage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK58_CONFIRM, false);
				int addIndex = 0;
				for (int i = 0; i < inbag.getSize("TABLE"); ++i) {
					if (inbag.get("TABLE", i, "SELECTED").toString().equals("1")) {
						addIndex++;
						if (StringUtils.isNotEmpty(inbag.get("TABLE", i, "ODEME_YAPMA_UYE").toString())) {
							spout.put("FOR_MBR_ID", inbag.get("TABLE", i, "ODEME_YAPMA_UYE").toString());
							spout.put("SEC_TYPE_CODE", inbag.get("TABLE", i, "SEC_TYPE_CODE").toString());
							confirmSP.putAll(spout);
							confirmSP.putAll(ServiceExecuter.execute(spout));
							if (authSP.existsKey("AUTH_ID_OID")) {
								confirmSP.remove("MSG_FUNCTION_OID");
								confirmSP.setServiceName(MksServiceEnum.DIBS_ITFA_IK58_PROCESS);
								confirmSP.put("PURPOSE", RedemptionConstants.PURPOSE_IK58_CONFIRM);
								ServiceExecuter.execute(confirmSP);
							}
						}
					}
				}
				if (addIndex == 0)
					ExceptionHandler.throwCSException("Lütfen eklemek için tablodan kayıt seçiniz!");
			}
			else if (purpose.equals(RedemptionConstants.PURPOSE_IK58_DELETE)) {
				authSP = askForPrivilage(inbag, KSPConstants.ITFA, RedemptionConstants.PURPOSE_IK58_CONFIRM, false);
				int delIndex = 0;
				for (int i = 0; i < inbag.getSize("TABLE"); ++i) {
					if (inbag.get("TABLE", i, "SELECTED").toString().equals("1")) {
						delIndex++;
						if (StringUtils.isNotEmpty(inbag.get("TABLE", i, "OBJID").toString())) {
							spout.put("OBJID", inbag.get("TABLE", i, "OBJID").toString());
							confirmSP.putAll(spout);
							confirmSP.putAll(ServiceExecuter.execute(spout));
							if (authSP.existsKey("AUTH_ID_OID")) {
								confirmSP.remove("MSG_FUNCTION_OID");
								confirmSP.put("ISSUER_MBR_ID", inbag.get("TABLE", i, "ISSUER_MBR_ID").toString());
								confirmSP.setServiceName(MksServiceEnum.DIBS_ITFA_IK58_PROCESS);
								confirmSP.put("PURPOSE", RedemptionConstants.PURPOSE_IK58_CONFIRM);
								ServiceExecuter.execute(confirmSP);
							}
						}

					}
				}
				if (delIndex == 0)
					ExceptionHandler.throwCSException("Lütfen silmek için tablodan kayıt seçiniz!");
			}

			else if (purpose.equals(RedemptionConstants.PURPOSE_IK58_CONFIRM) || purpose.equals(RedemptionConstants.PURPOSE_IK58_CANCEL)) {
				int index = 0;
				for (int i = 0; i < inbag.getSize("TABLE"); ++i) {
					if (inbag.get("TABLE", i, "SELECTED").toString().equals("1")) {
						index++;
						if (StringUtils.isNotEmpty(inbag.get("TABLE", i, "OBJID").toString())) {
							spout.put("OBJID", inbag.get("TABLE", i, "OBJID").toString());
							spout.put("ISSUER_MBR_ID", inbag.get("TABLE", i, "ISSUER_MBR_ID").toString());
							ServiceExecuter.execute(spout);
						}
					}
				}
				if (index == 0)
					ExceptionHandler.throwCSException("Lütfen işlem için tablodan kayıt seçiniz!");
			}

			createScreenMessage(outBag, "Mesajınız " + spout.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir.");
		}
		catch (Exception e) {
			handleException(e);

		}
		return outBag;
	}

	/**
	 * MKK_DIBS_ITFA_IK58_SEC_TYPES
	 * 
	 * @param inbag
	 * @return
	 * @throws CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_DIBS_ITFA_IK58_SEC_TYPES, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_DIBS_ITFA_IK58_SEC_TYPES)
 public static CSBag getSecTypes(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			String secTypes[] = CacheUtil.getGeneralParamByKeyCode("IK58_SEC_TYPES", "").getKeyValue().split(",");
			for (int i = 0; i < secTypes.length; i++) {
				String key = secTypes[i].trim();
				outBag.put("SEC_TYPES", i, "0", key);
				outBag.put("SEC_TYPES", i, "1", key);
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		return outBag;
	}

}
