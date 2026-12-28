package tr.com.mkk.ksp.account;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Insider;
import tr.com.mkk.ksp.account.orm.InsiderEntry;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author merden
 */
@Component(name = MksComponent.Account)
public class TH158 {
	/**
	 * <b>Servis adi: </b>CONFIRM_CANCEL_TH158 <br>
	 * <b>Amac: </b>insider onay iptal işlemi <br>
	 * <b>Spec: </b>TH158
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=24906153 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param orderSP ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.CONFIRM_CANCEL_TH158)
	public SP processOrder_CONFIRM_CANCEL_INSIDER_REQUEST(SP orderSP) throws KSPException {
		Session session = null;
		SP spOut = new SP();
		try {
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(orderSP.getAsString("SENDER"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP.getAsString("TYPE"),
					orderSP.getAsString("PURPOSE"));
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının yetkisi olmalıdır.");
			}

			session = HibernateUtil.getSession();

			InsiderEntry iOldEntry = session.get(InsiderEntry.class, orderSP.getAsString("INSIDER_REQ_OID"));

			Investor investor = session.get(Investor.class, iOldEntry.getRegistryNoOid());

			if (orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_INSIDER_CONFIRM_NEW) ||
					orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_INSIDER_CONFIRM_UPDATE) ||
					orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_INSIDER_CONFIRM_DELETE)) {
				if (orderSP.getAsString("OP_STAT").equals(AccountConstants.OP_STAT_GR)
						|| orderSP.getAsString("OP_STAT").equals(AccountConstants.OP_STAT_GN)) // with
																								// GN
				{
					if (!((iOldEntry.getOpStat().equals(AccountConstants.OP_STAT_GR) || iOldEntry.getOpStat().equals(AccountConstants.OP_STAT_GN))
							&& iOldEntry.getIsActive().equals(KSPConstants.ACTIVE) &&
							investor.getRegistryNo() == Integer.parseInt(orderSP.getAsString("INSIDER_SICIL_NO")) &&
							iOldEntry.getMember().getMbrId().equals(orderSP.getAsString("INSIDER_MBR_ID")))) {
						throw new KSPException(ErrorConstants.TM987_errorCode,
								"Aynı ÜYE+Sicil No ya ait kaydın durumu Giriş veya Güncelleme Giriş olmalıdır.  ");
					}

					if (!orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_INSIDER_CONFIRM_NEW)) {
						Query<InsiderEntry> query = session.createQuery("select ie from InsiderEntry ie  where ie.registryNoOid = :registryNoOid "
								+ "and ie.insider.objid = :insiderOid and (opStat = :opStat1 or opStat =:opStat2) "
								+ "and ie.isActive = :isActive");
						query.setParameter("registryNoOid", iOldEntry.getRegistryNoOid());
						query.setParameter("insiderOid", iOldEntry.getInsider().getObjid());
						query.setParameter("opStat1", AccountConstants.OP_STAT_ON);
						query.setParameter("opStat2", AccountConstants.OP_STAT_GO);
						query.setParameter("isActive", KSPConstants.ACTIVE);

						List<InsiderEntry> insiderList = query.list();

						for (int i = 0; i < insiderList.size(); i++) {

							InsiderEntry iOldEntryOn = (InsiderEntry) insiderList.get(0);
							iOldEntryOn.setIsActive(KSPConstants.PASSIVE);
						}
					}

					iOldEntry.setIsActive(KSPConstants.PASSIVE);

					InsiderEntry iEntry = new InsiderEntry();
					iEntry.setDescription(StringUtils.isBlank(orderSP.getAsString("INSIDER_ACIKLAMA")) ? iOldEntry.getDescription()
							: orderSP.getAsString("INSIDER_ACIKLAMA"));
					iEntry.setEndDate(iOldEntry.getEndDate());
					iEntry.setIsActive(KSPConstants.ACTIVE);
					iEntry.setMember(iOldEntry.getMember());
					iEntry.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
					iEntry.setName(iOldEntry.getName());
					if (iOldEntry.getOpStat().equals(AccountConstants.OP_STAT_GN))
						iEntry.setOpStat(AccountConstants.OP_STAT_GO);
					else
						iEntry.setOpStat(AccountConstants.OP_STAT_ON);
					iEntry.setReason(iOldEntry.getReason());
					iEntry.setRegistryNoOid(iOldEntry.getRegistryNoOid());
					iEntry.setStartDate(iOldEntry.getStartDate());
					iEntry.setSurname(iOldEntry.getSurname());
					iEntry.setTitle(iOldEntry.getTitle());
					iEntry.setUpDate(iOldEntry.getUpDate());
					iEntry.setResponsible(iOldEntry.getResponsible());
					session.save(iEntry);
					session.update(iOldEntry);
					session.flush();

					if (iOldEntry.getOpStat().equals(AccountConstants.OP_STAT_GN)) {
						Insider oldInsider = iOldEntry.getInsider();

						oldInsider.setDescription(iEntry.getDescription());
						oldInsider.setEndDate(iEntry.getEndDate());
						oldInsider.setMember(iEntry.getMember());
						oldInsider.setName(iEntry.getName());
						oldInsider.setReason(iEntry.getReason());
						oldInsider.setRegistryNoOid(iEntry.getRegistryNoOid());
						oldInsider.setStartDate(iEntry.getStartDate());
						oldInsider.setSurname(iEntry.getSurname());
						oldInsider.setTitle(iEntry.getTitle());
						oldInsider.setUpDate(iEntry.getUpDate());
						oldInsider.setResponsible(iEntry.getResponsible());
						session.save(oldInsider);
						session.flush();

						iEntry.setInsider(oldInsider);
						session.update(iEntry);
						session.flush();
					}
					else {
						Insider oldInsider = iOldEntry.getInsider();
						Investor investorEntry = session.get(Investor.class, iEntry.getRegistryNoOid());

						if (oldInsider != null) {
							oldInsider.setRecordStatus(KSPConstants.STATUS_DELETED);
							session.update(oldInsider);
							session.flush();
						}
						Insider insider = new Insider();
						insider.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
						insider.setDescription(iEntry.getDescription());
						insider.setEndDate(iEntry.getEndDate());
						insider.setMember(iEntry.getMember());
						insider.setName(iEntry.getName());
						insider.setReason(iEntry.getReason());
						insider.setRegistryNoOid(iEntry.getRegistryNoOid());
						insider.setStartDate(iEntry.getStartDate());
						insider.setSurname(iEntry.getSurname());
						insider.setTitle(iEntry.getTitle());
						insider.setUpDate(iEntry.getUpDate());
						insider.setDeclaredRegistryNo(Integer.valueOf(investorEntry.getRegistryNo()));
						insider.setDeclaredFirstName(iEntry.getName());
						insider.setDeclaredLastName(iEntry.getSurname());
						insider.setResponsible(iEntry.getResponsible());
						session.save(insider);
						session.flush();

						iEntry.setInsider(insider);
						session.update(iEntry);
						session.flush();
					}
				}
				else if (orderSP.getAsString("OP_STAT").equals(AccountConstants.OP_STAT_SG)) {
					if (!(iOldEntry.getOpStat().equals(AccountConstants.OP_STAT_SG) && iOldEntry.getIsActive().equals(KSPConstants.ACTIVE) &&
							investor.getRegistryNo() == Integer.parseInt(orderSP.getAsString("INSIDER_SICIL_NO")) &&
							iOldEntry.getMember().getMbrId().equals(orderSP.getAsString("INSIDER_MBR_ID")))) {
						throw new KSPException(ErrorConstants.TM988_errorCode, "Aynı ÜYE+Sicil No ya ait kaydın durumu Silme Giriş olmalıdır.  ");
					}

					iOldEntry.setIsActive(KSPConstants.PASSIVE);

					InsiderEntry iEntry = new InsiderEntry();
					iEntry.setDescription(StringUtils.isBlank(orderSP.getAsString("INSIDER_ACIKLAMA")) ? iOldEntry.getDescription()
							: orderSP.getAsString("INSIDER_ACIKLAMA"));
					iEntry.setEndDate(iOldEntry.getEndDate());
					iEntry.setIsActive(KSPConstants.ACTIVE);
					iEntry.setMember(iOldEntry.getMember());
					iEntry.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
					iEntry.setName(iOldEntry.getName());
					iEntry.setOpStat(AccountConstants.OP_STAT_SL);
					iEntry.setReason(iOldEntry.getReason());
					iEntry.setRegistryNoOid(iOldEntry.getRegistryNoOid());
					iEntry.setStartDate(iOldEntry.getStartDate());
					iEntry.setSurname(iOldEntry.getSurname());
					iEntry.setTitle(iOldEntry.getTitle());
					iEntry.setUpDate(iOldEntry.getUpDate());
					iEntry.setInsider(iOldEntry.getInsider());
					iEntry.setResponsible(iOldEntry.getResponsible());
					session.save(iEntry);
					session.update(iOldEntry);
					session.flush();

					Insider oldInsider = iOldEntry.getInsider();

					if (oldInsider != null) {
						oldInsider.setRecordStatus(KSPConstants.STATUS_DELETED);
						oldInsider.setCancelMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
						session.update(oldInsider);
						session.flush();
					}
				}
			}
			else if (orderSP.getAsString("PROCESS").equals(AccountConstants.PROCESS_INSIDER_CANCEL)) {
				if (orderSP.getAsString("OP_STAT").equals(AccountConstants.OP_STAT_GR)) // with
																						// GN
				{
					if (!((iOldEntry.getOpStat().equals(AccountConstants.OP_STAT_GR) || iOldEntry.getOpStat().equals(AccountConstants.OP_STAT_GN))
							&& iOldEntry.getIsActive().equals(KSPConstants.ACTIVE) &&
							investor.getRegistryNo() == Integer.parseInt(orderSP.getAsString("INSIDER_SICIL_NO")) &&
							iOldEntry.getMember().getMbrId().equals(orderSP.getAsString("INSIDER_MBR_ID")))) {
						throw new KSPException(ErrorConstants.TM987_errorCode,
								"Aynı ÜYE+Sicil No ya ait kaydın durumu Giriş veya Güncelleme Giriş olmalıdır.  ");
					}

					iOldEntry.setIsActive(KSPConstants.PASSIVE);

					InsiderEntry iEntry = new InsiderEntry();
					iEntry.setDescription(StringUtils.isBlank(orderSP.getAsString("INSIDER_ACIKLAMA")) ? iOldEntry.getDescription()
							: orderSP.getAsString("INSIDER_ACIKLAMA"));
					iEntry.setEndDate(iOldEntry.getEndDate());
					iEntry.setIsActive(KSPConstants.ACTIVE);
					iEntry.setMember(iOldEntry.getMember());
					iEntry.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
					iEntry.setName(iOldEntry.getName());
					iEntry.setOpStat(AccountConstants.OP_STAT_IP);
					iEntry.setReason(iOldEntry.getReason());
					iEntry.setRegistryNoOid(iOldEntry.getRegistryNoOid());
					iEntry.setStartDate(iOldEntry.getStartDate());
					iEntry.setSurname(iOldEntry.getSurname());
					iEntry.setTitle(iOldEntry.getTitle());
					iEntry.setInsider(iOldEntry.getInsider());
					iEntry.setUpDate(iOldEntry.getUpDate());
					iEntry.setResponsible(iOldEntry.getResponsible());
					session.save(iEntry);
					session.update(iOldEntry);
					session.flush();

				}
				else if (orderSP.getAsString("OP_STAT").equals(AccountConstants.OP_STAT_SG)) {
					if (!(iOldEntry.getOpStat().equals(AccountConstants.OP_STAT_SG) && iOldEntry.getIsActive().equals(KSPConstants.ACTIVE) &&
							investor.getRegistryNo() == Integer.parseInt(orderSP.getAsString("INSIDER_SICIL_NO")) &&
							iOldEntry.getMember().getMbrId().equals(orderSP.getAsString("INSIDER_MBR_ID")))) {
						throw new KSPException(ErrorConstants.TM988_errorCode, "Aynı ÜYE+Sicil No ya ait kaydın durumu Silme Giriş olmalıdır.  ");
					}

					iOldEntry.setIsActive(KSPConstants.PASSIVE);

					InsiderEntry iEntry = new InsiderEntry();
					iEntry.setDescription(StringUtils.isBlank(orderSP.getAsString("INSIDER_ACIKLAMA")) ? iOldEntry.getDescription()
							: orderSP.getAsString("INSIDER_ACIKLAMA"));
					iEntry.setEndDate(iOldEntry.getEndDate());
					iEntry.setIsActive(KSPConstants.ACTIVE);
					iEntry.setMember(iOldEntry.getMember());
					iEntry.setMsgIdOid(orderSP.getAsString("MESSAGE_OID"));
					iEntry.setName(iOldEntry.getName());
					iEntry.setOpStat(AccountConstants.OP_STAT_IP);
					iEntry.setReason(iOldEntry.getReason());
					iEntry.setRegistryNoOid(iOldEntry.getRegistryNoOid());
					iEntry.setStartDate(iOldEntry.getStartDate());
					iEntry.setSurname(iOldEntry.getSurname());
					iEntry.setTitle(iOldEntry.getTitle());
					iEntry.setInsider(iOldEntry.getInsider());
					iEntry.setUpDate(iOldEntry.getUpDate());
					iEntry.setResponsible(iOldEntry.getResponsible());
					session.save(iEntry);
					session.update(iOldEntry);
					session.flush();
				}
			}

			AccountUtil.makeNotification(ErrorConstants._0000_errorCode,
					orderSP.getAsString("ORDER_INDEX"),
					orderSP.getAsString("MESSAGE_OID"),
					orderSP.getAsString("PURPOSE"),
					orderSP.getAsString("SENDER_REFERENCE"),
					orderSP.getAsString("SENDER_MEMBER"),
					orderSP, true);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

}