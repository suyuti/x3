package tr.com.mkk.ksp.account;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.JointDeclaration;
import tr.com.mkk.ksp.account.orm.JointDeclarationEntry;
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

@Component(name = MksComponent.Account)
public class TH144 {

	private static final String DEC_TYPE_TCKN_YKN = "TCKN/YKN";
	private static final String DEC_TYPE_VKN = "VKN";

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH144_PROCESS_BATCH <br>
	 * <b>Amac: </b>Sicil no alanı boş olan kayıtların, daha sonra sicil alması durumunda, alınan sicilin otomatik olarak joint_declaration_entries ve joint_declarations tablolarında güncellenmesini
	 * sağlar. <br>
	 * <b>Spec: </b> https://confluence.mkk.com.tr/pages/viewpage.action?pageId=20382895 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */

	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH144_PROCESS_BATCH)
	public SP process(SP spIn) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();
			boolean checked = false;
			/**
			 * registry_no_oid boş, TCKN ya da VKN dolu olan kayıtlar bulunur.
			 */
			Query<?> query = session.createQuery("select jd from JointDeclaration jd " +
					"where jd.registryNoOid is null " +
					"and ((jd.tckn is not null) or (jd.vkn is not null)) ");
			List entries = query.list();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, entries.size());
			for (int i = 0; i < entries.size(); i++) {
				JointDeclaration jd = (JointDeclaration) entries.get(i);
				checked = false;
				if (null != jd.getTckn()) {
					checked = true;
					Query invQuery = session.createQuery("select inv from Investor inv where inv.mernis =:mernis");
					invQuery.setParameter("mernis", jd.getTckn());
					if (invQuery.list().size() > 0) {
						Investor inv = (Investor) invQuery.list().get(0);
						if (StringUtils.equals(inv.getFirstName(), jd.getFirstName()) &&
								StringUtils.equals(inv.getLastName(), jd.getLastName())) {
							jd.setRegistryNoOid(inv.getObjid());
							jd.setRegDate(new MKKDateTime().getDateTime());
							session.saveOrUpdate(jd);

							Query<JointDeclarationEntry> jdeQuery = session.createQuery("select jde from JointDeclarationEntry jde where jde.tckn =:tckn");
							jdeQuery.setParameter("tckn", jd.getTckn());
							List<JointDeclarationEntry> jdeList = jdeQuery.list();
							for (int j = 0; j < jdeList.size(); j++) {
								JointDeclarationEntry jde = jdeList.get(j);
								jde.setRegistryNoOid(inv.getObjid());
								jde.setRegDate(new MKKDateTime().getDateTime());
								session.saveOrUpdate(jde);
							}
						}
						else
							prepareAndMakeNotif(jd, DEC_TYPE_TCKN_YKN, spIn);
					}
				}

				else if (null != jd.getVkn() && !checked) {
					Query invQuery = session.createQuery("select inv from Investor inv where inv.taxNo =:taxNo");
					invQuery.setParameter("taxNo", jd.getVkn());

					if (invQuery.list().size() > 0) {
						Investor inv = (Investor) invQuery.list().get(0);
						boolean titleMatched = (null != jd.getTitle()) && StringUtils.equals(inv.getTitle(), jd.getTitle());
						boolean adSoyadMatched = (null != jd.getFirstName() && null != jd.getLastName())
								&& StringUtils.equals(inv.getFirstName(), jd.getFirstName())
								&& StringUtils.equals(inv.getLastName(), jd.getLastName());
						if (titleMatched || adSoyadMatched) {
							jd.setRegistryNoOid(inv.getObjid());
							jd.setRegDate(new MKKDateTime().getDateTime());
							session.saveOrUpdate(jd);

							Query jdeQuery = session.createQuery("select jde from JointDeclarationEntry jde where jde.vkn =:vkn");
							jdeQuery.setParameter("vkn", jd.getVkn());

							List jdeList = jdeQuery.list();
							for (int j = 0; j < jdeList.size(); j++) {
								JointDeclarationEntry jde = (JointDeclarationEntry) jdeList.get(j);
								jde.setRegistryNoOid(inv.getObjid());
								jde.setRegDate(new MKKDateTime().getDateTime());
								session.saveOrUpdate(jde);
							}
						}
						else
							prepareAndMakeNotif(jd, DEC_TYPE_VKN, spIn);
					}
					session.flush();
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return null;
	}

	public static void prepareAndMakeNotif(JointDeclaration jd, String declarationType, SP spIn) throws KSPException {
		try {
			SP spNotif = new SP();
			spNotif.put("FIRST_NAME", jd.getFirstName());
			spNotif.put("LAST_NAME", jd.getLastName());
			spNotif.put("TITLE", jd.getTitle());
			spNotif.put("MERNIS", jd.getTckn());
			spNotif.put("TAX_NO", jd.getVkn());
			spNotif.put("DECLARATION_DATE", jd.getProcessStartDate().toString());
			spNotif.put("DECLARATION_TYPE", declarationType);
			spNotif.put("MEMBER", AccountUtil.getMemberByOid(jd.getMbrIdOid()).getMbrId());
			AccountUtil.makeNotification(ErrorConstants._0000_errorCode, "", spIn.getAsString("MESSAGE_OID"),
					AccountConstants.PURPOSE_TH144_UNMATCHED_JOINT_NOTIFICATION, "", spIn.getAsString("SENDER_MEMBER"), spNotif, false);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

	}

}