package tr.com.mkk.ksp.accesscontrol;

import java.util.List;

import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlConstants;
import tr.com.mkk.ksp.accesscontrol.internal.AccessControlUtil;
import tr.com.mkk.ksp.accesscontrol.orm.CertificateRevLists;
import tr.com.mkk.ksp.accesscontrol.orm.MKKCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUser;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserCertificate;
import tr.com.mkk.ksp.accesscontrol.orm.MbrUserUpdateEntries;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.AccessControl)
public class YT74 {

	/**
	 * ACCESS_CONTROL_YT74_PROCESS_ON_HOLD_CERTIFICATES
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT74_PROCESS_ON_HOLD_CERTIFICATES)
	public SP processOnHoldCertificates(SP spIn) throws KSPException {
		Session session = null;
		List<Object> onHoldCertsList = null;
		String userCertOid = null;
		try {

			session = HibernateUtil.getSession();
			// Bir kullanıcı ile ilişkilendirilmiş, valid_to sahası bugunden
			// buyuk, nitelikli sertifikalar sorgulanır.
			MkkLogger.log(MkkLevel.INFO, "YT74 : Getting Onhold Qualified Certificates...");

			Query onHoldCertsQuery = session
					.createQuery("select cert.objid, crl.objid, mupe.objid from MKKCertificate cert, MbrUserUpdateEntries mupe, MbrUserCertificate muc, CertificateRevLists crl " +
							"where cert.qualified=:qualified " +
							"and trunc(cert.validTo)>to_date(:today, 'YYYYMMDD') " +
							"and muc.certificate.objid = cert.objid " +
							"and muc.mbrUser.objid = mupe.mbrUserCodeOid " +
							"and muc.certificateStatus=:certificateStatus " +
							"and crl.serialNo = cert.serialNo " +
							"and mupe.mbrUserOpStat=:opStat " +
							"and mupe.mbrUserOpStatSubType=:opStatSubType " +
							"and mupe.opStat=:entryOpStat " +
							"and mupe.opType=:opType " +
							"order by mupe.approvalDate desc, mupe.approvalTime desc");

			onHoldCertsQuery.setParameter("certificateStatus", AccessControlConstants.YES_FLAG);
			onHoldCertsQuery.setParameter("qualified", AccessControlConstants.YES_FLAG);
			onHoldCertsQuery.setParameter("today", new MKKDateTime(true).toDateString());
			onHoldCertsQuery.setParameter("opStat", KSPConstants.ISLEM_YAPAMAZ);
			onHoldCertsQuery.setParameter("opStatSubType", KSPConstants.SERTIFIKA_ASKIDA);
			onHoldCertsQuery.setParameter("opType", AccessControlConstants.OP_UPDATE);
			onHoldCertsQuery.setParameter("entryOpStat", AccessControlConstants.STATUS_APPROVE);

			onHoldCertsQuery.setMaxResults(Integer.parseInt(spIn.getAsString("MAX_QUERY_COUNT")));
			onHoldCertsList = onHoldCertsQuery.list();

			int size = onHoldCertsList.size();
			spIn.put(KSPConstants.JOB_QUERY_SIZE, size);


			Object[] row;
			SP certSp = new SP();
			certSp.putAll(spIn);
			for (int i = 0; i < size; i++) {
				row = (Object[]) onHoldCertsList.get(i);
				userCertOid = String.valueOf(row[0]);

				MkkLogger.log(MkkLevel.INFO, "YT74 : Processing Qualified Certificate [" + userCertOid + "]");

				certSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_YT74_CHECK_CERTS);
				certSp.put("USER_CERT_OID", userCertOid);
				certSp.put("CRL_OID", String.valueOf(row[1]));
				certSp.put("USER_UPDATE_ENT_OID", String.valueOf(row[2]));

				ServiceExecuter.executeInQueueNewTx(certSp, JMSConstants.WEBLOGIC_JMS_ACCESSCONTROL_QUEUENAME);
			}

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return spIn;
	}

	/**
	 * ACCESS_CONTROL_YT74_CHECK_CERTS
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCESS_CONTROL_YT74_CHECK_CERTS)
	public SP checkCerts(SP spIn) throws Exception {
		Session session = null;

		String userCertOid = spIn.getAsString("USER_CERT_OID");
		String crlOid = spIn.getAsString("CRL_OID");
		String userUpdateEntOid = spIn.getAsString("USER_UPDATE_ENT_OID");

		try {
			session = HibernateUtil.getSession();

			MKKCertificate userCert = session.get(MKKCertificate.class, userCertOid);

			SP certSp = new SP();
			certSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_YT72_CHECK_ONE_CERT);			
			certSp.put("OBJID", userCertOid);
			certSp.put("FROM", "YT74");
			certSp.putAll(spIn);
			SP checkOutSP = ServiceExecuter.executeInNewTx(certSp);

			if (checkOutSP.existsAndNotBlank("SUCCEEDED")) {
				MbrUserUpdateEntries mupe = session.get(MbrUserUpdateEntries.class, userUpdateEntOid);
				Query mbrUserLogQuery = session
						.createQuery("select muf.keyCode, mul.oldValue from MbrUserUpdateLogs mul, MbrUserFields muf " +
								"where mul.mbrUserUpdateEntriesOid=:mbrUserUpdateEntriesOid " +
								"and mul.mbrUserFieldsOid = muf.objid " +
								"and muf.keyCode in(:keyCode1,:keyCode2) ");
				mbrUserLogQuery.setParameter("mbrUserUpdateEntriesOid", mupe.getObjid());
				mbrUserLogQuery.setParameter("keyCode1", "opStat");
				mbrUserLogQuery.setParameter("keyCode2", "REASON");

				if (!mbrUserLogQuery.list().isEmpty()) // opStat ve REASON alanları eski hallerine güncellenir
				{
					Object[] rowOldValueFirst = (Object[]) mbrUserLogQuery.list().get(0);
					Object[] rowOldValueSecond = null;

					if (mbrUserLogQuery.list().size() == 2) { // tek kayıt gelmemiş ise
						rowOldValueSecond = (Object[]) mbrUserLogQuery.list().get(1);
					}

					// MBR_USER_UPDATE_ENTRIES tablosuna UPDATE tipinde, durumu ON olan bir kayıt atılır.
					MbrUserUpdateEntries userUpEntry = new MbrUserUpdateEntries();
					userUpEntry.setCountryCodeOid(mupe.getCountryCodeOid());
					userUpEntry.setDepartmentInfo(mupe.getDepartmentInfo());
					userUpEntry.setEmail(mupe.getEmail());
					userUpEntry.setFirstName(mupe.getFirstName());
					userUpEntry.setLastName(mupe.getLastName());
					userUpEntry.setMbrTitle(mupe.getMbrTitle());
					userUpEntry.setMbrUserCodeOid(mupe.getMbrUserCodeOid());
					userUpEntry.setMbrIdOid(mupe.getMbrIdOid());
					userUpEntry.setMbrUserType(mupe.getMbrUserType());
					userUpEntry.setAgentTypeOid(mupe.getAgentTypeOid());
					userUpEntry.setMernis(mupe.getMernis());
					userUpEntry.setTel(mupe.getTel());
					userUpEntry.setTitle(mupe.getTitle());
					userUpEntry.setOpType(AccessControlConstants.OP_UPDATE);
					userUpEntry.setOpStat(AccessControlConstants.STATUS_APPROVE);
					userUpEntry.setPortalUser(mupe.getPortalUser());
					MbrUser user = null;
					SP userSP = new SP();
					userSP.put("USER_CODE", KSPConstants.MKK_BATCH_USER);
					userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
					userSP = ServiceExecuter.execute(userSP);
					if (userSP.existsAndNotEmpty("USER_OID"))
						user = session.get(MbrUser.class, userSP.getAsString("USER_OID"));
					userUpEntry.setEntMbrUserCode(user);
					userUpEntry.setEntranceDate(new MKKDateTime(true).toDateString());
					userUpEntry.setEntranceTime(new MKKDateTime(false).toTimeString(":"));
					userUpEntry.setAppMbrUserCodeOid(userSP.getAsString("USER_OID"));
					userUpEntry.setApprovalDate(new MKKDateTime(true).toDateString());
					userUpEntry.setApprovalTime(new MKKDateTime(false).toTimeString(":"));

					if (rowOldValueFirst[0].toString().equals("opStat")) {
						userUpEntry.setMbrUserOpStat(rowOldValueFirst[1].toString());
						userUpEntry.setMbrUserOpStatSubType(mupe.getMbrUserOpStatSubType());
					}
					else if (rowOldValueFirst[0].toString().equals("REASON")) {
						userUpEntry.setMbrUserOpStatSubType(rowOldValueFirst[1] == null ? "" : rowOldValueFirst[1].toString());
						userUpEntry.setMbrUserOpStat(mupe.getMbrUserOpStat());
					}

					if (rowOldValueSecond != null && rowOldValueSecond[0].toString().equals("opStat"))
						userUpEntry.setMbrUserOpStat(rowOldValueSecond[1].toString());
					else if (rowOldValueSecond != null && rowOldValueSecond[0].toString().equals("REASON"))
						userUpEntry.setMbrUserOpStatSubType(rowOldValueSecond[1] == null ? "" : rowOldValueSecond[1].toString());

					session.saveOrUpdate(userUpEntry);
					session.flush();

					// Create log
					MbrUser mu = session.get(MbrUser.class, mupe.getMbrUserCodeOid());
					AccessControlUtil.mbrUserUpdateLogger(userUpEntry, mu, "UPDATEUSER");

					// Update MbrUser
					if (rowOldValueFirst[0].toString().equals("opStat"))
						mu.setOpStat(rowOldValueFirst[1].toString());
					else if (rowOldValueFirst[0].toString().equals("REASON"))
						mu.setOpStatSubType(rowOldValueFirst[1] == null ? "" : rowOldValueFirst[1].toString());

					if (rowOldValueSecond != null && rowOldValueSecond[0].toString().equals("opStat"))
						mu.setOpStat(rowOldValueSecond[1].toString());
					else if (rowOldValueSecond != null && rowOldValueSecond[0].toString().equals("REASON"))
						mu.setOpStatSubType(rowOldValueSecond[1] == null ? "" : rowOldValueSecond[1].toString());

					Query mbrUserCertQuery = session.createQuery("select mbrUserCert from MbrUserCertificate mbrUserCert " +
							"where mbrUserCert.certificate.objid=:certIdOid and mbrUserCert.mbrUser.objid=:mbrUserOid ");
					mbrUserCertQuery.setParameter("certIdOid", userCert.getObjid());
					mbrUserCertQuery.setParameter("mbrUserOid", mu.getObjid());

					if (!mbrUserCertQuery.list().isEmpty()) {
						MbrUserCertificate mbrUserCert = (MbrUserCertificate) mbrUserCertQuery.list().get(0);
						mbrUserCert.setValidTo(userCert.getValidTo());
						session.update(mbrUserCert);
					}

					CertificateRevLists crl = session.get(CertificateRevLists.class, crlOid);
					crl.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(crl);
					session.update(mu);

					SP portalSp = new SP().setServiceName(MksServiceEnum.ACCESSCONTROL_MAKE_MBR_USER_NOTIF)
							.put("MBR_USERCODE", mu.getMbrUsercode()).put("OPSTAT", mu.getOpStat())
							.put("OPSTAT_SUBTYPE", mu.getOpStatSubType());
					ServiceExecuter.execute(portalSp);
					HibernateUtil.evict(userUpEntry);
				}
			}

			HibernateUtil.evict(userCert);
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, "YT74 : Processing Qualified Certificate ERROR [" + userCertOid + "] ", e);
		}

		return spIn;
	}
}