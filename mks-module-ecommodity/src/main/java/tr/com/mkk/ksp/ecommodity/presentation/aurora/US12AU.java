package tr.com.mkk.ksp.ecommodity.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_AUTH_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BRANCH_NAME;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_NAME;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_BRANCH_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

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
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.ecommodity.internal.USConstants;
import tr.com.mkk.ksp.ecommodity.internal.USUtil;
import tr.com.mkk.ksp.ecommodity.orm.ECBranchUserAuth;

public class US12AU extends AuroraScreenUI {
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US12_GET_BRANCH_USER_AUTH_LIST, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_US12_GET_BRANCH_USER_AUTH_LIST)
	public static CSBag getBranchUserAuthList(CSBag inBag) throws CSException {
		CSBag bagout = new CSBag();
		try {
			String userCode = inBag.get(PARAM_KEY_USER_CODE).toString();
			if(StringUtils.isBlank(userCode))
				ExceptionHandler.throwCSException("Kullanıcı kodu zorunludur.");
			
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select branchAut, mbr.mbrId from ECBranchUserAuth branchAut, Member mbr ");
			queryBuilder.append("  where mbr.objid = branchAut.ecBranch.mbrIdOid   ");
			queryBuilder.append("    and branchAut.opStat              = :opStat   ");
			queryBuilder.append("    and branchAut.mbrUser.mbrUsercode = :userCode ");
			
			Query<Object[]> authQuery = session.createQuery(queryBuilder.toString());
			authQuery.setParameter(QUERY_PARAM_USER_CODE , userCode);
			authQuery.setParameter(QUERY_PARAM_OP_STAT   , KSPConstants.OP_STAT_ONAY);
			
			int index = 0;
			String memberCode;
			ECBranchUserAuth userAuth;
			List<Object[]> authList = authQuery.list();
			for (Object[] authObj : authList) {
				userAuth   = (ECBranchUserAuth) authObj[0];
				memberCode = (String) authObj[1];
				
				bagout.put(PARAM_KEY_AUTH_LIST, index, PARAM_KEY_AUTH_OID     , userAuth.getObjid());
				bagout.put(PARAM_KEY_AUTH_LIST, index, PARAM_KEY_USER_CODE    , userAuth.getMbrUser().getMbrUsercode());
				bagout.put(PARAM_KEY_AUTH_LIST, index, PARAM_KEY_USER_NAME    , userAuth.getMbrUser().getFirstName() + " " + userAuth.getMbrUser().getLastName());
				bagout.put(PARAM_KEY_AUTH_LIST, index, PARAM_KEY_MEMBER_CODE  , memberCode);
				bagout.put(PARAM_KEY_AUTH_LIST, index, PARAM_KEY_BRANCH_CODE  , userAuth.getEcBranch().getBranchCode());
				bagout.put(PARAM_KEY_AUTH_LIST, index, PARAM_KEY_BRANCH_NAME  , userAuth.getEcBranch().getBranchName());
				index++;
			}
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_US12_ADD_BRANCH_USER_AUTH)
	public static CSBag addBranchUserAuth(CSBag inBag) throws CSException {
		CSBag bagout = new CSBag();
		try {
			String userCode   = inBag.get(PARAM_KEY_USER_CODE).toString();
			String branchCode = inBag.get(PARAM_KEY_BRANCH_CODE).toString();
			if(StringUtils.isBlank(userCode))
				ExceptionHandler.throwCSException("Kullanıcı kodu zorunludur.");
			
			if(StringUtils.isBlank(branchCode))
				ExceptionHandler.throwCSException("Şube kodu zorunludur.");
			
			createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_US12_ADD_BRANCH_USER_AUTH);
			
			Session session = HibernateUtil.getSession();
			
			Query<Integer> authQuery = session.createQuery("select 1 from ECBranchUserAuth branchAut where branchAut.mbrUser.mbrUsercode = :userCode and branchAut.ecBranch.branchCode = :branchCode and opStat = 'ON'");
			authQuery.setParameter(QUERY_PARAM_USER_CODE   , userCode);
			authQuery.setParameter(QUERY_PARAM_BRANCH_CODE , branchCode);
			if(!authQuery.list().isEmpty())
				ExceptionHandler.throwCSException("Kullanıcının belirtilen şubede yetkisi bulunmaktadır.");
			
			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.SERVICE_US12_ADD_BRANCH_USER_AUTH);
			serviceSP.put(PARAM_KEY_USER_CODE   , userCode);
			serviceSP.put(PARAM_KEY_BRANCH_CODE , branchCode);
			ServiceExecuter.execute(serviceSP);
			
			createSuccessScreenMessage(bagout);
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}

	@AuroraService(serviceName = AuroraServiceEnum.MKK_US12_REMOVE_BRANCH_USER_AUTH)
	public static CSBag removeBranchUserAuth(CSBag inBag) throws CSException {
		CSBag bagout = new CSBag();
		try {
			SP messageSP = createMessage(inBag, KSPConstants.ELUS, USConstants.PURPOSE_US12_REMOVE_BRANCH_USER_AUTH);

			SP serviceSP = new SP();
			serviceSP.setServiceName(MksServiceEnum.SERVICE_US12_REMOVE_BRANCH_USER_AUTH);

			boolean isSelected   = false;
			String serviceResult = "";
			StringBuilder errorMessageBuilder = new StringBuilder();

			for (int i = 0; i < inBag.getSize(PARAM_KEY_AUTH_LIST); i++) {
				if (inBag.get(PARAM_KEY_AUTH_LIST, i, PARAM_KEY_CHECK).toBoolean()) {
					isSelected = true;
					serviceSP.put(PARAM_KEY_AUTH_OID, inBag.get(PARAM_KEY_AUTH_LIST, i, PARAM_KEY_AUTH_OID).toString());
					
					// Execute service in new transaction and get error desc if exists
					serviceResult = USUtil.exeuteServiceInNewTxWithoutException(serviceSP, i);
					if(StringUtils.isNotEmpty(serviceResult))
						errorMessageBuilder.append(serviceResult);
				}
			}

			if (!isSelected)
				ExceptionHandler.throwCSException("Yetki silme işlemi yapabilmek için lütfen tablodan seçim yapınız.");

			if (errorMessageBuilder.length() > 0)
				ExceptionHandler.throwCSException("Hata alınan kayıtlar bulunmaktadır !\n" + errorMessageBuilder.toString());

			createSuccessScreenMessage(bagout, messageSP.getAsString(KSPConstants.MESSAGE_PARAM_MESSAGE_ID));
		}
		catch (Exception e) {
			handleException(e);
		}

		return bagout;
	}
	
}