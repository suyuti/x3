package tr.com.mkk.ksp.account.presentation.aurora;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

public class TH206AU extends AuroraScreenUI {

	/**
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.TH206_PROCESS)
	public static CSBag process(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			SP messageSP = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_TH206_REPROCESS);

			boolean recordSelected = false;

			SP serviceSP = new SP(messageSP);
			serviceSP.put("SENDER", CSSession.getSession().getSessionParameter("CORE_USERNAME").toString());
			serviceSP.put("PROCESS_TYPE", inBag.get("PROCESS_TYPE").toString());

			serviceSP.setServiceName(MksServiceEnum.TH207_REMATCHING_PARTIAL_MISMATCH_ERROR);	
			
			for (int i = 0; i < inBag.getSize("LIST"); i++) {
				
				if (inBag.get("LIST", i, "SELECTED").toBoolean()) {
					try {
						serviceSP.put("MEMBER_ID", inBag.get("LIST", i, AccountConstants.UYE_KODU).toString());
						serviceSP.put("ACC_NO", inBag.get("LIST", i, AccountConstants.HESAP_NO).toString());
						ServiceExecuter.execute(serviceSP);
						recordSelected = true;
					}
					catch (Exception e) {
						MkkLogger.log(MkkLevel.ERROR, e);
						String exInfo = inBag.get("LIST", i, AccountConstants.UYE_KODU) + " " + inBag.get("LIST", i, AccountConstants.HESAP_NO) + " için hata oluştu. " + e.getMessage();
						ExceptionHandler.throwCSException(exInfo);
					}
				}
				
			}

			if (!recordSelected) {
				ExceptionHandler.throwCSException("Lütfen Kayıt Seçiniz.!");
			}

			String screenMessage  = "İşleminiz " + messageSP.getAsString(KSPConstants.MESSAGE_PARAM_SENDER_REFERENCE) + " Referans Numarası ile kaydedilmiştir. \n";

			createScreenMessage(outBag, screenMessage);

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	/**
	 * 
	 * @param 	inBag
	 * @return
	 * @throws 	CSException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.TH206_PROCESS_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_TH206_PROCESS)
	public static CSBag processList(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();

		try {
			String organization = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
			boolean isMkk = organization.equals(KSPConstants.MKK_CODE);

			if (!isMkk)
				inBag.put(AccountConstants.UYE_KODU, organization);

			StringBuilder queryBuilder = new StringBuilder("");
			Session session = HibernateUtil.getSession();
			queryBuilder.append("select taim.mbrId,taim.mbrAccNo, ti.mernis, ti.firstName, ti.lastName, ti.birthDate, ti.mernisStatReason, ti.objid ")
					.append("from TempAccsInMbr taim, TempInvestor ti where ")
			        .append("ti.accMbr.objid = taim.objid and ti.foreignFlg='D' and ti.gercekTuzel='R' ")
			        .append("and ti.mernisStatReason like 'TH16 - Kısmi Uyuşma%' ");

			if (StringUtils.isNotBlank(inBag.get(AccountConstants.HESAP_NO).toString()))
				queryBuilder.append("and taim.mbrAccNo = :mbrAccNo ");

			if (StringUtils.isNotBlank(inBag.get(AccountConstants.UYE_KODU).toString()))
				queryBuilder.append("and taim.mbrId = :mbrId ");
			else
				ExceptionHandler.throwCSException("Üye Kodu alanı zorunludur!");

			queryBuilder.append("order by taim.mbrId,taim.mbrAccNo,ti.mernis");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());
			
			if (StringUtils.isNotBlank(inBag.get(AccountConstants.HESAP_NO).toString()))
				query.setParameter("mbrAccNo", inBag.get(AccountConstants.HESAP_NO).toString());
			
			if (StringUtils.isNotBlank(inBag.get(AccountConstants.UYE_KODU).toString()))
				query.setParameter("mbrId", inBag.get(AccountConstants.UYE_KODU).toString());

			List<Object[]> list = query.list();

			Object[] result;
			for (int i = 0; i < list.size(); i++) {
				result = list.get(i);
				outBag.put("LIST", i, "UYE_KODU", String.valueOf(result[0]));
				outBag.put("LIST", i, "HESAP_NO", String.valueOf(result[1]));
				outBag.put("LIST", i, "MERNIS", String.valueOf(result[2]));
				outBag.put("LIST", i, "AD", String.valueOf(result[3]));
				outBag.put("LIST", i, "SOYAD", String.valueOf(result[4]));
				outBag.put("LIST", i, "DOGUM_TARIHI", String.valueOf(result[5]));
				outBag.put("LIST", i, "HATA_NEDENI", String.valueOf(result[6]));
				outBag.put("LIST", i, "OBJID", String.valueOf(result[7]));
			}

			setPaginationParams(outBag, "TH206_PAGE_SIZE", "TH206_MAX_ROW_COUNT", "TH206_SELECT_ALL_ALLOWED");	

		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
}
