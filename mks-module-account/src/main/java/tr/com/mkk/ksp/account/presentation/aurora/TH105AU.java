package tr.com.mkk.ksp.account.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BILDIREN_KURUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BORC_TUTARI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CHECK;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DOSYA_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_FILE_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HESAP_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_HUKUK_ISLEM_TURU;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_TYPE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_REG_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SICIL_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TCKN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_VKN;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.DormantAccount;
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


public class TH105AU extends AuroraScreenUI implements KSPConstants, ErrorConstants {

	/**
	 * @servicename ACCOUNT_TH105_GET_DORMANT_ACCOUNT
	 * @return @throws
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH105_GET_DORMANT_ACCOUNT, messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_TH105_GET_DORMANT_ACCOUNT)
	public static CSBag getDormantAccount(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			Session session = HibernateUtil.getSession();
			
			String accNo       = inBag.get(PARAM_KEY_ACC_NO).toString();
			String mbrId       = inBag.get(PARAM_KEY_MBR_ID).toString();
			String regNo       = inBag.get(PARAM_KEY_REG_NO).toString();
			String tckn        = inBag.get(PARAM_KEY_TCKN).toString();
			String vkn         = inBag.get(PARAM_KEY_VKN).toString();
			String fileNo      = inBag.get(PARAM_KEY_FILE_NO).toString();
			String reportedMbr = inBag.get(PARAM_KEY_SENDER_MEMBER).toString();

			if (StringUtils.isBlank(accNo) && StringUtils.isBlank(mbrId) && StringUtils.isBlank(regNo) && StringUtils.isBlank(tckn) && StringUtils.isBlank(vkn)
			        && StringUtils.isBlank(fileNo) && StringUtils.isBlank(reportedMbr))
				ExceptionHandler.throwCSException("Bir kriter girilmesi zorunludur.");

			StringBuilder sb = new StringBuilder();
			sb.append(" select da from DormantAccount da where 1=1 ");

			if (StringUtils.isNotBlank(accNo))
				sb.append(" and da.account.accsInMbrs.mbrAccNo = :accNo");

			if (StringUtils.isNotBlank(mbrId))
				sb.append(" and da.account.accsInMbrs.memberByMbrIdOid.mbrId = :mbrId");

			if (StringUtils.isNotBlank(regNo))
				sb.append(" and da.investor.registryNo = :regNo");

			if (StringUtils.isNotBlank(tckn))
				sb.append(" and da.investor.mernis = :tckn");

			if (StringUtils.isNotBlank(vkn))
				sb.append(" and da.investor.taxNo = :vkn");

			if (StringUtils.isNotBlank(fileNo))
				sb.append(" and da.fileNo = :fileNo");

			if (StringUtils.isNotBlank(reportedMbr))
				sb.append(" and da.sender = :sender");

			Query<DormantAccount> query = session.createQuery(sb.toString());

			if (StringUtils.isNotBlank(accNo))
				query.setParameter("accNo", accNo);

			if (StringUtils.isNotBlank(mbrId))
				query.setParameter("mbrId", mbrId);

			if (StringUtils.isNotBlank(regNo))
				query.setParameter("regNo", Integer.parseInt(regNo));

			if (StringUtils.isNotBlank(tckn))
				query.setParameter("tckn", new BigDecimal(tckn));

			if (StringUtils.isNotBlank(vkn))
				query.setParameter("vkn", vkn);

			if (StringUtils.isNotBlank(fileNo))
				query.setParameter("fileNo", fileNo);

			if (StringUtils.isNotBlank(reportedMbr))
				query.setParameter("sender", reportedMbr);
			
			List<DormantAccount> dormantAccountsList = query.list();

			int index = 0;
			for (DormantAccount dormantAccount : dormantAccountsList) {
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_OBJID,            dormantAccount.getObjid());
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_SICIL_NO,         dormantAccount.getInvestor().getRegistryNo());
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_HESAP_NO,         dormantAccount.getAccount().getAccsInMbrs().getMbrAccNo());
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_DOSYA_NO,         dormantAccount.getFileNo());
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_BILDIREN_KURUM,   dormantAccount.getSender());
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_HUKUK_ISLEM_TURU, dormantAccount.getOpType());
				outBag.put(PARAM_KEY_TABLE, index, PARAM_KEY_BORC_TUTARI,      dormantAccount.getAmount().toString());
				index++;
			}

		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
	
	/**
	 * @servicename ACCOUNT_TH105_UPDATE_DORMANT_ACCOUNT
	 * @return @throws
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_TH105_UPDATE_DORMANT_ACCOUNT)
	public static CSBag updateDormantAccount(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		SP messageSP = new SP();
		
		try {
			messageSP = createMessage(inBag, KSPConstants.HESAP, AccountConstants.PURPOSE_UPDATE_DORMANT_ACCOUNT);
			
			String userType = messageSP.get("SENDER_TYPE").toString();
			if (!userType.equals(MKK_KULLANICISI)) {
				throw new KSPException(YT008_errorCode, "Mesajı gönderen MKK kullanıcısı olmalıdır.");
			}
			
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(messageSP.get(PARAM_KEY_SENDER).toString(), messageSP.get(PARAM_KEY_SENDER_MEMBER).toString(), KSPConstants.HESAP, AccountConstants.PURPOSE_UPDATE_DORMANT_ACCOUNT);
			if (authBag.isEmpty()) {
				throw new KSPException(MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}
			
			SP spIn = new SP();
			spIn.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_DORMANT_ACCOUNT);
			
			boolean isChecked = false;
			for (int i = 0; i < inBag.getSize(PARAM_KEY_TABLE); i++) {
				if (inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_CHECK).toString().equals(AccountConstants.SELECTED)) {
					isChecked = true ;
					spIn.put(PARAM_KEY_OBJID,   inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_OBJID).toString());
					spIn.put(PARAM_KEY_SENDER,  inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_BILDIREN_KURUM).toString());
					spIn.put(PARAM_KEY_FILE_NO, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_DOSYA_NO).toString());
					spIn.put(PARAM_KEY_OP_TYPE, inBag.get(PARAM_KEY_TABLE, i, PARAM_KEY_HUKUK_ISLEM_TURU).toString());
					ServiceExecuter.execute(spIn);
				}
			}
			
			if (isChecked)
				createSuccessScreenMessage(outBag, messageSP.getAsString(PARAM_KEY_MESSAGE_ID));
			else
				createScreenMessage(outBag, "Herhangi bir kayıt seçilmedi.");
		}
		catch (Exception e) {
			handleException(e);
		}
		
		return outBag;
	}
}