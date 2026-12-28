package tr.com.mkk.ksp.unknownshare;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ADD_DEF_CODE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_BALANCE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_DATE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISIN;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MBR_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MEMBER_ID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MSG_FUNCTION_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OLD_ADD_DEF;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SENDER_MEMBER_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_SUB_ACC_NO;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_TABLE;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.unknownshare.internal.UnknownShareUtil;
import tr.com.mkk.ksp.unknownshare.orm.AddDefCodeTrans;

/**
 * Bilinmeyen Paylar işlemleri kapsamında yer alan "Dönüşüm Bilgilerinin İletilmesi" ekranının fonksiyonlarını çalıştıran metotların classı.
 * 
 * @author vdogan
 * @ex-author buner
 */
@Component(name = MksComponent.UnknownShare)
public class BP46 {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MKK_SERVICE_BP46_NOTIFICATION)
	public SP processCancelApproveStatus(SP spin) throws KSPException {
		
		int orderSum = 0;
		try {
			Session session = HibernateUtil.getSession();

			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select re, m.mbrId, aim.mbrAccNo, sa.subAccCode, im.isin.isin, sad.addDefCode, re.Amount,sadNew.addDefCode ");
			queryBuilder.append("  from AddDefCodeTrans re, Member m, AccsInMbr aim, SubAccount sa, IsinsMic im,SecAdditionalDef sad,SecAdditionalDef sadNew ");
			queryBuilder.append(" where re.opStat =:opStat ");
			queryBuilder.append("   and re.transformDate =  :date");
			queryBuilder.append("   and re.errorCode <>:errT073 ");
			queryBuilder.append("   and re.invAccIdOid = aim.account.objid ");
			queryBuilder.append("   and m.objid = re.mbrIdOid ");
			queryBuilder.append("   and re.mbrIdOid =:mbrIdOid ");
			queryBuilder.append("   and re.invSubAccIdOid = sa.objid ");
			queryBuilder.append("   and re.isinMicOid = im.objid ");
			queryBuilder.append("   and re.addDefOid = sadNew.objid ");
			queryBuilder.append("   and re.oldAddDefOid = sad.objid ");

			Query<Object[]> query = session.createQuery(queryBuilder.toString());

			StringBuilder queryMemberBuilder = new StringBuilder();
			queryMemberBuilder.append("select distinct re.mbrIdOid ");
			queryMemberBuilder.append("  from AddDefCodeTrans re ");
			queryMemberBuilder.append(" where re.opStat =:opStat ");
			queryMemberBuilder.append("   and re.transformDate =  :date ");
			queryMemberBuilder.append("   and re.errorCode <>:errT073 ");	

			Query<String> queryMember = session.createQuery(queryMemberBuilder.toString());

			queryMember.setParameter("opStat", KSPConstants.BP_APPROVE);
			queryMember.setParameter("errT073", ErrorConstants.T073_errorCode);
			queryMember.setParameter("date", new MKKDateTime(true).getTime());

			int index = 0;
			List<String> mbrIdOidList = queryMember.list();

			if (!mbrIdOidList.isEmpty()) {
				for (String mbrIdOid : mbrIdOidList) {

					query.setParameter("opStat", KSPConstants.BP_APPROVE);
					query.setParameter("errT073", ErrorConstants.T073_errorCode);
					query.setParameter("mbrIdOid", mbrIdOid);
					query.setParameter("date", new MKKDateTime(true).getTime());
					List<Object[]> objectList = query.list();
					
					AddDefCodeTrans adct = null;

					String member = "";
					String accNo = "";
					String subAccNo = "";
					String isin = "";
					String oldAddDef = "";
					String balance = "";
					String addDefCode = "";

					SP mbrSP = new SP();
					String date = new MKKDateTime(true).toDateString("/");					

					for (Object[] obj : objectList) {

						adct = (AddDefCodeTrans) obj[0];
						member = (String) obj[1];
						accNo = (String) obj[2];
						subAccNo = (String) obj[3];
						isin = (String) obj[4];
						oldAddDef = (String) obj[5];
						balance = obj[6].toString();
						addDefCode = obj[7].toString();

						mbrSP.put(PARAM_KEY_TABLE, index, PARAM_KEY_MBR_ID, member);
						mbrSP.put(PARAM_KEY_TABLE, index, PARAM_KEY_ACC_NO, accNo);
						mbrSP.put(PARAM_KEY_TABLE, index, PARAM_KEY_SUB_ACC_NO, subAccNo);
						mbrSP.put(PARAM_KEY_TABLE, index, PARAM_KEY_ISIN, isin);
						mbrSP.put(PARAM_KEY_TABLE, index, PARAM_KEY_OLD_ADD_DEF, oldAddDef);
						mbrSP.put(PARAM_KEY_TABLE, index, PARAM_KEY_ADD_DEF_CODE, addDefCode);
						mbrSP.put(PARAM_KEY_TABLE, index, PARAM_KEY_BALANCE, balance);

						adct.setOpStat(KSPConstants.BP_PERIODIC_CANCEL);
						EntityUtil.saveOrUpdateEntity(adct);
						index++;
						HibernateUtil.evict(adct);
					}
					session.flush();
					if (index > 0) {
						mbrSP.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
						mbrSP.put(PARAM_KEY_MSG_FUNCTION_OID, spin.getAsString(PARAM_KEY_MSG_FUNCTION_OID));
						mbrSP.put(PARAM_KEY_SENDER_MEMBER_OID, spin.getAsString(PARAM_KEY_SENDER_MEMBER_OID));
						mbrSP.put(PARAM_KEY_MEMBER_ID, member);
						mbrSP.put(PARAM_KEY_DATE, date);
						UnknownShareUtil.callNotificationInNewTx(mbrSP, "", ErrorConstants._0000_errorCode, "Hatasız Kaydedilmiştir");
						mbrSP.clear();
						index = 0;
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			spin.put(KSPConstants.JOB_QUERY_SIZE, orderSum);
		}
		return spin;
	}
}