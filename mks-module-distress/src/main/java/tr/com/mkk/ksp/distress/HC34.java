package tr.com.mkk.ksp.distress;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.distress.internal.DistressConstants;
import tr.com.mkk.ksp.distress.orm.DistressOnlineConformity;

@Component(name = MksComponent.Distress)
public class HC34 {

	// DISTRESS_ONLINE_CONFORMITY_APPROVE_HC34
	@MksService(serviceName = MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_APPROVE_HC34)
	public SP onlineConformity_APPROVE_HC34(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;

		String objid = inSP.existsKey("OBJID") ? inSP.getAsString("OBJID") : "";
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			DistressOnlineConformity doc = null;
			Query<?> query = session.createQuery("select doc from DistressOnlineConformity doc " +
					"where doc.recStat = 'A' " +
					"and doc.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.HC012_errorCode, "İlgili online mutabakat kaydı tanımlı olmalıdır.");
			else {
				doc = (DistressOnlineConformity) it.next();
				if (!doc.getOpStat().equals(DistressConstants.STAT_HC_ONLINE_CONFORM_YES_ENTER) &&
						!doc.getOpStat().equals(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_ENTER))
					throw new KSPException(ErrorConstants.HC015_errorCode, "İlgili online mutabakat kaydının durumu 'MG' veya 'MR' olmalıdır.");
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(doc);
					session.refresh(doc);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				if (doc.getRecStat().equals(KSPConstants.PASSIVE))
					return new SP();
				doc.setRecStat(KSPConstants.PASSIVE);
				session.update(doc);
			}

			DistressOnlineConformity docMG = new DistressOnlineConformity();
			docMG.setInvRegNoOid(doc.getInvRegNoOid());
			docMG.setMbrIdOid(doc.getMbrIdOid());
			docMG.setCsdAccIdOid(doc.getCsdAccIdOid());
			docMG.setDorAccOid(doc.getDorAccOid());
			docMG.setExecutiveOffice(doc.getExecutiveOffice());
			docMG.setFileNo(doc.getFileNo());
			docMG.setReason(doc.getReason());
			docMG.setCreditAmount(doc.getCreditAmount());
			docMG.setElectronicDistressRequestOid(doc.getElectronicDistressRequestOid());

			docMG.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
			docMG.setRecStat(KSPConstants.ACTIVE);
			docMG.setDistType(doc.getDistType());
			docMG.setRecDate(new MKKDateTime().getDateTime());

			if (doc.getOpStat().equals(DistressConstants.STAT_HC_ONLINE_CONFORM_YES_ENTER)) {

				docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_YES_APPROVE);

				SP infoMessage = new SP();
				if (doc.getMbrIdOid() != null) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);
					temp.put("OID", doc.getMbrIdOid());
					temp = ServiceExecuter.execute(temp);
					infoMessage.put("UYE_KODU", temp.getAsString("MBR_ID"));
				}
				if (doc.getCsdAccIdOid() != null) {
					SP tmp = new SP();
					tmp.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
					tmp.put("OID", doc.getCsdAccIdOid());
					tmp = ServiceExecuter.execute(tmp);
					if (tmp.existsKey("ACC_NO"))
						infoMessage.put("HESAP_NO", tmp.getAsString("ACC_NO"));
					else
						infoMessage.put("HESAP_NO", "");
				}
				if (doc.getInvRegNoOid() != null) {
					SP temp = new SP();
					temp.setServiceName(MksServiceEnum.ACCOUNT_GET_INVESTOR_BY_OID);
					temp.put("OID", doc.getInvRegNoOid());
					temp.put("INV_STAT", "ALL");
					temp = ServiceExecuter.execute(temp);
					infoMessage.put("SICIL_NO", temp.getAsString("REG_NO"));
					String yatirimci = "";
					if (temp.existsAndNotBlank("FIRST_NAME"))
						yatirimci = temp.getAsString("FIRST_NAME") + " " + temp.getAsString("LAST_NAME");
					else
						yatirimci = temp.getAsString("TITLE");
					
					infoMessage.put("YATIRIMCI", yatirimci);
				}
				infoMessage.put("BILDIREN_KURUM", doc.getExecutiveOffice());
				infoMessage.put("DOSYA_NO", doc.getFileNo());
				infoMessage.put("HACIZ_NEDENI", doc.getReason());
				infoMessage.put("ALACAK_TUTARI", doc.getCreditAmount().toString());

				infoMessage.put("SENDER", inSP.getAsString("SENDER"));
				infoMessage.put("MSG_SUBJECT", "İŞLEM DURUM BİLDİRİMİ");

				infoMessage.setServiceName(MksServiceEnum.HC_MAKE_MKK_DISTRESS_CONFORMITY_BY_HC34);
				ServiceExecuter.execute(infoMessage);

				String opStat = "";
				String beforeOldOpStat = "";
				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.HC_GET_ONLINE_CONFORMITY_LOG);
				temp.put("DOC_OID", doc.getObjid());
				temp = ServiceExecuter.execute(temp);
				if (temp.existsKey("OP_STAT"))
					opStat = temp.getAsString("OP_STAT");
				if (temp.existsKey("OLD_OP_STAT"))
					beforeOldOpStat = temp.getAsString("OLD_OP_STAT");
				if (opStat.equals(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_APPROVE)
						|| beforeOldOpStat.equals(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_APPROVE)) {
					SP dorAcc = new SP();
					dorAcc.setServiceName(MksServiceEnum.HC_CALL_ACCOUNT_DORMANT_ACCOUNTS_ENTRY);
					dorAcc.put("DOC_OID", doc.getObjid());
					dorAcc.put("MESSAGE_OID", inSP.getAsString("MESSAGE_OID"));
					dorAcc.put("SENDER_REFERENCE", inSP.getAsString("SENDER_REFERENCE"));
					dorAcc.put("SENDER_MEMBER", inSP.getAsString("SENDER_MEMBER"));
					dorAcc.put("SENDER", inSP.getAsString("SENDER"));
					dorAcc = ServiceExecuter.execute(dorAcc);

					docMG.setNewDorAccOid(dorAcc.getAsString("DOR_ACC_OID"));
				}
			}
			else if (doc.getOpStat().equals(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_ENTER)) {

				docMG.setOpStat(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_APPROVE);

				SP temp = new SP();
				temp.setServiceName(MksServiceEnum.HC_CALL_CANCEL_ACCPLBLK_DORMANT_ACCOUNT);
				temp.put("DOR_ACC_OID", doc.getDorAccOid());
				temp.put("MESSAGE_OID", inSP.getAsString("MESSAGE_OID"));
				temp.put("SENDER_REFERENCE", inSP.getAsString("SENDER_REFERENCE"));
				temp.put("SENDER_MEMBER", inSP.getAsString("SENDER_MEMBER"));
				temp.put("SENDER", inSP.getAsString("SENDER"));
				temp.put("PURPOSE", inSP.getAsString("PURPOSE"));
				temp.put("DIST_TYPE", doc.getDistType());
				temp.put("SOURCE", KSPConstants.HC34_HC_ONLINE_CONFORM_APPROVE);
				ServiceExecuter.execute(temp);

				SP accs = new SP();
				accs.setServiceName(MksServiceEnum.ACCOUNT_GET_TH104INSTRUCTIONS_BY_DORACCOID);
				accs.put("DOR_ACC_OID", doc.getDorAccOid());
				accs = ServiceExecuter.execute(accs);

				accs.setServiceName(MksServiceEnum.ACCOUNT_CANCEL_INST_DORMANT_ACCOUNT);
				accs.put("DOR_ACC_OID", doc.getDorAccOid());
				accs.put("MESSAGE_OID", inSP.getAsString("MESSAGE_OID"));
				accs.put("SENDER_REFERENCE", inSP
						.getAsString("SENDER_REFERENCE"));
				accs.put("SENDER_MEMBER", inSP.getAsString("SENDER_MEMBER"));
				accs.put("SENDER", inSP.getAsString("SENDER"));
				accs.put("PURPOSE", "CANCEL_INST_DORMANT_ACCOUNT");
				ServiceExecuter.execute(accs);
			}

			docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(docMG);
			session.flush();

			HibernateUtil.evict(docMG);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}

	// DISTRESS_ONLINE_CONFORMITY_CANCEL_HC34
	@MksService(serviceName = MksServiceEnum.DISTRESS_ONLINE_CONFORMITY_CANCEL_HC34)
	public SP onlineConformity_CANCEL_HC34(SP inSP) throws KSPException {
		Session session = null;
		Iterator it = null;
		String opStat = "";
		String beforeOldOpStat = "";

		String objid = inSP.existsKey("OBJID") ? inSP.getAsString("OBJID") : "";
		try {
			session = HibernateUtil.getSession();
			/**
			 * İlgili mesajı gönderenin göndermeye yetkisi var mı? Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir. Hata
			 * kodu = "MY04” Mesaj Kodu : Sistem Sabiti, Üye Kodu :Sistem Sabiti kullanıcı Üye Kodu, İşlev:Silme
			 **/
			SP privilage = new SP();

			privilage.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			privilage.put("USER_CODE", inSP.getAsString("SENDER"));
			privilage.put("MBR_ID", inSP.getAsString("SENDER_MEMBER"));
			privilage.put("MSG_TYPE", inSP.getAsString("TYPE"));
			privilage.put("MSG_PURPOSE", inSP.getAsString("PURPOSE"));

			privilage = ServiceExecuter.execute(privilage);
			if (privilage.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Kullanıcının sistem sabiti silme yetkisi olmalıdır.");
			}

			DistressOnlineConformity doc = null;
			Query<?> query = session.createQuery("select doc from DistressOnlineConformity doc " +
					"where doc.recStat = 'A' " +
					"and doc.objid = :objid ");
			query.setParameter("objid", objid);
			it = query.iterate();
			if (!it.hasNext())
				throw new KSPException(ErrorConstants.HC012_errorCode, "İlgili online mutabakat kaydı tanımlı olmalıdır.");
			else {
				doc = (DistressOnlineConformity) it.next();
				if (!doc.getOpStat().equals(DistressConstants.STAT_HC_ONLINE_CONFORM_YES_ENTER) &&
						!doc.getOpStat().equals(DistressConstants.STAT_HC_ONLINE_CONFORM_NO_ENTER))
					throw new KSPException(ErrorConstants.HC015_errorCode, "İlgili online mutabakat kaydının durumu 'MG' veya 'MR' olmalıdır.");
				try {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(doc);
					session.refresh(doc);
				}
				catch (HibernateException e) {
					throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
				}
				if (doc.getRecStat().equals(KSPConstants.PASSIVE))
					return new SP();
				doc.setRecStat(KSPConstants.PASSIVE);
				session.update(doc);
			}

			DistressOnlineConformity docMG = new DistressOnlineConformity();
			docMG.setInvRegNoOid(doc.getInvRegNoOid());
			docMG.setMbrIdOid(doc.getMbrIdOid());
			docMG.setCsdAccIdOid(doc.getCsdAccIdOid());
			docMG.setDorAccOid(doc.getDorAccOid());
			docMG.setExecutiveOffice(doc.getExecutiveOffice());
			docMG.setFileNo(doc.getFileNo());
			docMG.setReason(doc.getReason());
			docMG.setCreditAmount(doc.getCreditAmount());
			docMG.setElectronicDistressRequestOid(doc.getElectronicDistressRequestOid());

			docMG.setMsgIdOid(inSP.getAsString("MESSAGE_OID"));
			docMG.setRecStat(KSPConstants.ACTIVE);
			docMG.setRecDate(new MKKDateTime().getDateTime());
			docMG.setDistType(doc.getDistType());

			SP temp = new SP();
			temp.setServiceName(MksServiceEnum.HC_GET_ONLINE_CONFORMITY_LOG);
			temp.put("DOC_OID", doc.getObjid());
			temp = ServiceExecuter.execute(temp);
			if (temp.existsKey("OP_STAT"))
				opStat = temp.getAsString("OP_STAT");
			if (temp.existsKey("OLD_OP_STAT"))
				beforeOldOpStat = temp.getAsString("OLD_OP_STAT");

			docMG.setOpStat(StringUtils.isNotBlank(beforeOldOpStat) ? beforeOldOpStat : opStat);

			docMG.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(docMG);

			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {
			HibernateUtil.closeIterator(it);

		}
		return new SP();
	}
}