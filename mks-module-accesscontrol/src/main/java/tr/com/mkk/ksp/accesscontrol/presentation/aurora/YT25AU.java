/**
 * YT25 Online Entegrasyon Kullanıcı Şifre Değiştirme
 * 
 * @author skilic
 * */

package tr.com.mkk.ksp.accesscontrol.presentation.aurora;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_CORE_PSWD_CHANGE;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_LIST;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_PASSWORD;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_NEW_PASSWORD_GRANT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_USER_CODE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_USER_CODE;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import freemarker.template.utility.StringUtil;
import tr.com.mkk.aurora.auroracore.utility.CSBag;
import tr.com.mkk.aurora.auroracore.utility.CSException;
import tr.com.mkk.aurora.auroracore.utility.CSSession;
import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraPurposeEnum;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;


public class YT25AU extends AuroraScreenUI {
	/**
	 * 
	 * @param inBag
	 * @return
	 * @throws CSException
	 * @throws KSPException
	 */
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT25_OE_CHANGE_PASSWORD)
 public static CSBag changePassword(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		try {
			// mesajın ms10 a gönderilmesi
			SP spout = createMessage(inBag, KSPConstants.YETKI, AccessControlConstants.PURPOSE_OE_CHANGE_PASSWORD);
			SP spin = new SP();
			spin.putAll(spout);

			// mesajın işlenmesi
			spin.setServiceName(MksServiceEnum.ACCESS_CONTROL_OE_CHANGE_PASSWORD);
			spin.put(PARAM_KEY_USER_CODE, inBag.get(PARAM_KEY_USER_CODE).toString());
			spin.put(PARAM_KEY_NEW_PASSWORD, inBag.get(PARAM_KEY_NEW_PASSWORD).toString());
			spin.put(PARAM_KEY_NEW_PASSWORD_GRANT, inBag.get(PARAM_KEY_NEW_PASSWORD_GRANT).toString());
			spin.put(AccessControlConstants.YT_MESSAGE_ORDER_INDEX, 1);
			SP returnSP =ServiceExecuter.execute(spin);
			String memberPassive="";
			if (returnSP.existsKey("USER_ACTIVE")) {
				memberPassive = "\nHatırlatma : \nŞifre Güncellemesi Yapmış Olduğunuz Kullanıcının Durumu Pasiftir. MKS Ekranından Aktifleştirebilirsiniz. ";
			}
			createScreenMessage(outBag, "İşleminiz başarılı bir şekilde gerçekleştirilmiştir."+ memberPassive);
			CSSession.getSession().setSessionParameter(PARAM_KEY_CORE_PSWD_CHANGE, AccessControlConstants.PASSWORD_CHANGE_NO);
		}
		catch (Exception e) {
			handleException(e);
		}

		return outBag;
	}
	
	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.MKK_YT25_OE_GET_USERS ,messagePurpose = AuroraPurposeEnum.PURPOSE_MKK_YT25_OE_GET_USERS)
	 public static CSBag loadUserAffiliatedMembers(CSBag inBag) throws CSException {
			CSBag outBag = new CSBag();
			try {
				Session session = HibernateUtil.getSession();
				String senderMember = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_ORGANIZATION_ID).toString();
				String userType = CSSession.getSession().getSessionParameter(KSPConstants.CS_SESSION_PARAM_KEY_CORE_USER_TYPE).toString();
				String userCode = senderMember+"99%";
				
				boolean checkUserCode = (StringUtils.equals(senderMember,KSPConstants.MKK_CODE) && StringUtils.equals(userType,KSPConstants.MKK_KULLANICISI));
				
				StringBuilder queryBuilder = new StringBuilder();
				queryBuilder.append(" select mu ");
				queryBuilder.append("   from MbrUser mu, ");
				queryBuilder.append("        Member m ");
				queryBuilder.append("  where mu.mbrIdOid = m.objid ");
				queryBuilder.append("    and mu.opStat <> 'X' ");
				if (checkUserCode) {
					queryBuilder.append("   and (mu.mbrUsercode like '%991' ");
					queryBuilder.append("   or mu.mbrUsercode like '%992' ");
					queryBuilder.append("   or mu.mbrUsercode like '%993' ");
					queryBuilder.append("   or mu.mbrUsercode like '%994' ");
					queryBuilder.append("   or mu.mbrUsercode like '%995' ");
					queryBuilder.append("   or mu.mbrUsercode like '%996' ");
					queryBuilder.append("   or mu.mbrUsercode like '%997' ");
					queryBuilder.append("   or mu.mbrUsercode like '%998' ");
					queryBuilder.append("   or mu.mbrUsercode like '%999' )");
				} else {
					queryBuilder.append("    and mu.mbrUsercode like :userCode ");
					queryBuilder.append("    and m.mbrId = :mbrId");
				}
				queryBuilder.append("  order by mu.mbrUsercode ");

				Query<MbrUser> query = session.createQuery(queryBuilder.toString());
				
				if(!checkUserCode) {
				query.setParameter(QUERY_PARAM_USER_CODE,userCode);
				query.setParameter(KSPQueryParameterConstants.QUERY_PARAM_MBR_ID, senderMember);
				}
				
				
				
				List<MbrUser> list = query.list();
				MbrUser mbrUser;
				for (int i = 0; i < list.size(); i++) {
					mbrUser = list.get(i);
					outBag.put(PARAM_KEY_LIST, i, 0,  mbrUser.getMbrUsercode());
					outBag.put(PARAM_KEY_LIST, i, 1,  mbrUser.getMbrUsercode());
				}
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
				ExceptionHandler.throwCSException("kullancı kodlarını comboBox'a doldurmada hata alındı.");
			}

			return outBag;
		}
	
}