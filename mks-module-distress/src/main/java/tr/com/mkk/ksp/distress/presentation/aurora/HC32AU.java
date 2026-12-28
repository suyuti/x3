package tr.com.mkk.ksp.distress.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CRI_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FIRST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_INV_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LAST_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TITLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_UYE_KODU;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.internal.DistressUtil;
import tr.com.mkk.ksp.distress.orm.DistressOnlineConformity;

public class HC32AU extends AuroraScreenUI implements ErrorConstants {

	// MKK_HC32_LOAD_ONLINE_CONFORMITY
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC32_LOAD_ONLINE_CONFORMITY, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_HC32_LOAD_ONLINE_CONFORMITY)
	public static CSBag loadOnlineConformity(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String registryNo = inBag.get(PARAM_KEY_SICIL_NO).toString();
			String memberCode = inBag.get(PARAM_KEY_UYE_KODU).toString();
			String accountNo  = inBag.get(PARAM_KEY_HESAP_NO).toString();
			String opStat  	  = inBag.get(PARAM_KEY_OP_STAT).toString();
		   
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select doc from DistressOnlineConformity doc, AccsInMbr aim 	");
			queryBuilder.append(" where doc.recStat = 'A'									 	");
			queryBuilder.append("   and aim.account.objid = doc.csdAccIdOid						");
			
			if (StringUtils.isNotEmpty(opStat))
				queryBuilder.append(" and doc.opStat = :opStat ");
			
			String mbrIdOid = "";
			String registryNoOid = "";
			
			if (StringUtils.isNotEmpty(memberCode)) {
				mbrIdOid = getMbrOid(memberCode);

				if (StringUtils.isEmpty(mbrIdOid))
					throw new KSPException(ErrorConstants.U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { memberCode });
			}

			if (StringUtils.isNotEmpty(accountNo))
				queryBuilder.append(" and aim.mbrAccNo like :mbrAccNo ");

			if (StringUtils.isNotEmpty(registryNo)) {
				registryNoOid = getInvestorOid(registryNo);
				if (StringUtils.isEmpty(registryNoOid))
					throw new KSPException(ErrorConstants.Y123_errorCode, "Sicil Numarası yatırımcı listesinde tanımlı olmalıdır.");
			}

			if (StringUtils.isNotEmpty(mbrIdOid))
				queryBuilder.append(" and doc.mbrIdOid = :mbrIdOid ");
			
			if (StringUtils.isNotEmpty(registryNoOid))
				queryBuilder.append(" and doc.invRegNoOid = :registryNoOid ");
			
			Query<DistressOnlineConformity> query = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotEmpty(opStat))
				query.setParameter("opStat", opStat);
			
			if (StringUtils.isNotEmpty(mbrIdOid))
				query.setParameter("mbrIdOid", mbrIdOid);
			
			if (StringUtils.isNotEmpty(accountNo))
				query.setParameter("mbrAccNo", accountNo + "%");
			
			if (StringUtils.isNotEmpty(registryNoOid))
				query.setParameter("registryNoOid", registryNoOid);
			
			List<DistressOnlineConformity> list = query.list();
			
			for (int i = 0; i < list.size(); i++) {
				DistressOnlineConformity doc = list.get(i);

				if (doc.getMbrIdOid() != null)
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_UYE_KODU, getMbrId(doc.getMbrIdOid()));
				
				if (doc.getCsdAccIdOid() != null)
					outBag.put(PARAM_KEY_TABLE, i, PARAM_KEY_HESAP_NO, getAccountNo(doc.getCsdAccIdOid()));
				
				if (doc.getInvRegNoOid() != null) {
					SP invSP = getInvestorSP(doc.getInvRegNoOid());
					
					String yatirimci = "";
					if (invSP.existsAndNotBlank(PARAM_KEY_FIRST_NAME))
						yatirimci = invSP.getAsString(PARAM_KEY_FIRST_NAME) + " " + invSP.getAsString(PARAM_KEY_LAST_NAME);
					else
						yatirimci = invSP.getAsString(PARAM_KEY_TITLE);
					
					outBag.put(PARAM_KEY_TABLE, i, "SICIL_NO" , invSP.getAsString(PARAM_KEY_REG_NO));
					outBag.put(PARAM_KEY_TABLE, i, "YATIRIMCI", yatirimci);
				}
				
				outBag.put(PARAM_KEY_TABLE, i, "BILDIREN_KURUM"	, doc.getExecutiveOffice());
				outBag.put(PARAM_KEY_TABLE, i, "DOSYA_NO"		, doc.getFileNo());
				outBag.put(PARAM_KEY_TABLE, i, "HACIZ_NEDENI"	, doc.getReason());
				outBag.put(PARAM_KEY_TABLE, i, "ALACAK_TUTARI"	, doc.getCreditAmount().toString());
				outBag.put(PARAM_KEY_TABLE, i, "OBJID"			, doc.getObjid());
				outBag.put(PARAM_KEY_TABLE, i, "TEDBIR_DURUMU"	, DistressUtil.isInvestorHasInjunction(doc) ? "VAR" : "YOK");
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwCSException(e);
		}
		
		return outBag;
	}

	// MKK_HC32_PROCESS_ONLINE_CONFORMITY
	@AuroraService(serviceName = AuroraServiceEnum.MKK_HC32_PROCESS_ONLINE_CONFORMITY)
	public static CSBag processOnlineConformity(CSBag inbag) throws CSException {
		CSBag outbag = new CSBag();
		String processType = inbag.get("PROCESS_TYPE").toString();
		
		String purpose = "";
		if (processType.equals("CONFORM_YES"))
			purpose = DistressConstants.HC32_MG_PURPOSE;
		else if (processType.equals("CONFORM_NO"))
			purpose = DistressConstants.HC32_MR_PURPOSE;
		
		try {
			SP temp = createMessage(inbag, KSPConstants.HACIZ_ISLEMLERI, purpose);
			if (temp.existsKey("XML"))
				temp.remove("XML");
			
			if (temp.existsKey("SIGN"))
				temp.remove("SIGN");
			
			if (processType.equals("CONFORM_YES")) {
				boolean sel = false;
				for (int i = 0; i < inbag.getSize("INPUT_TABLE"); i++) {
					if (inbag.get("INPUT_TABLE", i, "SELECTION").toString().equals("1")) {
						sel = true;
						temp.setServiceName(MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_YES_HC32);
						temp.put(PARAM_KEY_OBJID, inbag.get("INPUT_TABLE", i, PARAM_KEY_OBJID).toString());
						temp.put(PARAM_KEY_OP_STAT, inbag.get(PARAM_KEY_OP_STAT).toString());
						ServiceExecuter.execute(temp);
					}
				}
				
				if (!sel)
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"), "Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir." + "\n"
							+ "UYARI:" + "\n" + "Mutabakat Kabul işlevi için en az bir veri seçilmelidir.");
				else
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
			}
			else if (processType.equals("CONFORM_NO")) {
				boolean sel = false;
				for (int i = 0; i < inbag.getSize("INPUT_TABLE"); i++) {
					if (inbag.get("INPUT_TABLE", i, "SELECTION").toString().equals("1")) {
						sel = true;
						temp.setServiceName(MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_NO_HC32);
						temp.put(PARAM_KEY_OBJID, inbag.get("INPUT_TABLE", i, PARAM_KEY_OBJID).toString());
						ServiceExecuter.execute(temp);
					}
				}
				if (!sel)
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"), "Mesajınız " + temp.getAsString("MESSAGE_ID") + " Referans Numarası ile Kaydedilmiştir." + "\n"
							+ "UYARI:" + "\n" + "Mutabakat Red işlevi için en az bir veri seçilmelidir.");
				else
					createSuccessScreenMessage(outbag, temp.getAsString("MESSAGE_ID"));
			}
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outbag;
	}
	
	private static String getMbrId(String mbrOid) throws KSPException {
		return DistressUtil.call_ACCOUNT_GET_MEMBER(null, mbrOid).getAsStringNotFound(PARAM_KEY_MBR_ID);
	}
	
	private static String getMbrOid(String mbrId) throws KSPException {
		return DistressUtil.call_ACCOUNT_GET_MEMBER(mbrId, null).getAsStringNotFound(PARAM_KEY_MBR_OID);
	}
	
	private static String getAccountNo(String accountOid) throws KSPException {
		SP accountSP = new SP();
		accountSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
		accountSP.put(PARAM_KEY_OID, accountOid);
		return ServiceExecuter.execute(accountSP).getAsStringNotFound(PARAM_KEY_ACC_NO);
	}
	
	private static String getInvestorOid(String registryNo) throws KSPException {
		SP investorSP = new SP();
		investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_REGNO);
		investorSP.put(PARAM_KEY_CRI_REG_NO, registryNo);
		investorSP.put(PARAM_KEY_INV_STAT  , KSPConstants.HEPSI);
		return ServiceExecuter.execute(investorSP).getAsStringNotFound(PARAM_KEY_INV_OID);
	}
	
	private static SP getInvestorSP(String investorOid) throws KSPException {
		SP investorSP = new SP();
		investorSP.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
		investorSP.put(PARAM_KEY_OID	 , investorOid);
		investorSP.put(PARAM_KEY_INV_STAT, KSPConstants.HEPSI);
		return ServiceExecuter.execute(investorSP);
	}
	
}