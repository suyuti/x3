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
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.AuroraScreenUI;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.AuroraService;
import tr.com.mkk.ksp.core.constants.AuroraServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

public class TH147AU extends AuroraScreenUI {

	@SuppressWarnings("unchecked")
	@AuroraService(serviceName = AuroraServiceEnum.ACCOUNT_GET_INVESTOR_ADDRESS)
 public static CSBag getWebInvestorAddress(CSBag inBag) throws CSException {
		CSBag outBag = new CSBag();
		Session session = null;
		int index = 0;
		try {
			String sender = CSSession.getSession().getSessionParameter("CORE_USERNAME").toString();
			String senderMember = CSSession.getSession().getSessionParameter("CORE_ORGANIZATION_ID").toString();

			/** Yetki kontrolü yapılıyor */
			if (!AccountUtil
					.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(sender, senderMember, KSPConstants.HESAP, AccountConstants.GET_WEB_INVESTOR_ADDRESS)
					.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan yetkisi yok");
			}
			createMessage(inBag, KSPConstants.HESAP, AccountConstants.GET_WEB_INVESTOR_ADDRESS);
			String registryNo = inBag.get("REGISTRY_NO").toString();
			String email = inBag.get("EMAIL").toString();
			String phoneNumber = inBag.get("PHONE_NUMBER").toString();
			session = HibernateUtil.getSession();
			
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append(" select adr.email1, adr.mobile, adr.objid, inv.registryNo");
			queryBuilder.append("   from Address adr, Investor inv  ");
			queryBuilder.append("  where inv.objid = adr.registryNoOid  ");
			queryBuilder.append("    and adr.addressClass = 'W' ");
			queryBuilder.append("    and adr.recordStatus = 'A' ");
			
			if (StringUtils.isNotBlank(registryNo)) {
				queryBuilder.append(" and inv.registryNo =:registryNo ");
			}			
			if (StringUtils.isNotBlank(email)) {
				queryBuilder.append(" and adr.email1 =:email ");
			}
			if (StringUtils.isNotBlank(phoneNumber)) {
				queryBuilder.append(" and adr.mobile =:mobile ");
			}

			Query<Object[]> queryAddress = session.createQuery(queryBuilder.toString());

			if (StringUtils.isNotBlank(registryNo)) {
				queryAddress.setParameter("registryNo", Integer.parseInt(registryNo));
			}
			if (StringUtils.isNotBlank(email)) {
				queryAddress.setParameter("email", email);
			}
			if (StringUtils.isNotBlank(phoneNumber)) {
				queryAddress.setParameter("mobile", phoneNumber);
			}

			List<Object[]> listAddress = queryAddress.list();
			for (int i = 0; i < listAddress.size(); ++i) {
				Object[] obj = listAddress.get(i);
				if (obj[0] != null) {
					outBag.put("LIST_ADDRESS", index, "EMAIL", obj[0].toString());
				}
				if (obj[1] != null) {
					outBag.put("LIST_ADDRESS", index, "TEL", obj[1].toString());
				}
				if (obj[2] != null) {
					Query<?> queryAddressLog = session.createQuery("select max(aLog.opDate) from AddressLog aLog "
							+ "where aLog.logsAddress.objid=:addressOid group by aLog.logsAddress.objid");
					queryAddressLog.setParameter("addressOid", obj[2].toString());
					queryAddressLog.setMaxResults(1);
					List listLog = queryAddressLog.list();
					if (listLog.size() > 0) {
						outBag.put("LIST_ADDRESS", index, "DATE",
								MKKDateTimeUtil.formatAsDateTimeSlash(MKKDateTimeUtil.parseOracleDateTimeFormattedString(listLog.get(0).toString())));
					}
				}
				if (obj[3] != null) {
					outBag.put("LIST_ADDRESS", index, "SICIL", obj[3].toString());
				}
				index++;
			}
			if (listAddress.isEmpty()) {
				throw new KSPException(ErrorConstants.TH147_errorCode, "Web yatırımcı adres bilgisi bulunamamıştır.");
			}
		}
		catch (Exception ex) {
			ExceptionHandler.throwCSException(ex);
		}

		return outBag;
	}
}
