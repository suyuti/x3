package tr.com.mkk.ksp.account;

import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Account;
import tr.com.mkk.ksp.account.orm.AccountIdentity;
import tr.com.mkk.ksp.account.orm.AccsInMbr;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.QualifyInvs;
import tr.com.mkk.ksp.common.MessageDetailUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.csv.CsvReader;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.JMSConstants;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Account)
public class TH132 implements KSPConstants, ErrorConstants {

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS)
	public SP getQualifyInvs(SP in) throws KSPException {

		Session session = null;

		SP out = new SP();
		try {
			session = HibernateUtil.getSession();

			String mbrId = in.existsKey("MEMBER_ID") ? in.getAsString("MEMBER_ID") : "";
			String deleteMbrIdOid = in.existsKey("DELETE_MEMBER_ID_OID") ? in.getAsString("DELETE_MEMBER_ID_OID") : "";
			String invOid = in.existsKey("INV_OID") ? in.getAsString("INV_OID") : "";
			String statusCodes = in.existsKey("STATUS_CODE") ? in.getAsString("STATUS_CODE") : "";
			String invQualicationStat = in.existsKey("QUALIFICATION_STAT") ? in.getAsString("QUALIFICATION_STAT") : "";
			String[] statusCodesArr = statusCodes.split(",");

			StringBuilder sql = new StringBuilder();
			sql.append(" select  qi ");
			sql.append("  from QualifyInvs qi ");
			sql.append(" where qi.statusCode in (:statusCodes)");
			if (StringUtils.isNotEmpty(deleteMbrIdOid)) {
				sql.append(" and (qi.member.mbrId=:mbrId");
				sql.append(" or qi.deleteMbrIdOid = :mbrIdOid )");
			}
			else if (StringUtils.isNotEmpty(mbrId))
				sql.append(" and qi.member.mbrId=:mbrId ");
			if (StringUtils.isNotEmpty(invOid))
				sql.append(" and qi.investor.objid=:invOid");
			if (StringUtils.isNotEmpty(invQualicationStat))
				sql.append(" and qi.qualificationStat =:invQualicationStat");

			Query<QualifyInvs> query = session.createQuery(sql.toString());

			if (StringUtils.isNotEmpty(mbrId))
				query.setParameter("mbrId", mbrId);
			if (StringUtils.isNotEmpty(invOid))
				query.setParameter("invOid", invOid);
			if (StringUtils.isNotEmpty(invQualicationStat))
				query.setParameter("invQualicationStat", invQualicationStat);
			if (StringUtils.isNotEmpty(deleteMbrIdOid))
				query.setParameter("mbrIdOid", deleteMbrIdOid );

			query.setParameterList("statusCodes", statusCodesArr);
			List<QualifyInvs> qualifyInvsList = query.list();

			int i = 0;

			for (QualifyInvs qualifyInvs : qualifyInvsList) {

				Investor investor = qualifyInvs.getInvestor();

				if (qualifyInvs.getAccount() != null) {
					if (qualifyInvs.getAccount().getAccType() != null && qualifyInvs.getAccount().getAccType().equals(HESAP_TIPI_NAMA))
						out.put("TABLE", i, "JOINT_ACC", qualifyInvs.getAccount().getJointAcc());

					AccsInMbr aim = qualifyInvs.getAccount().getAccsInMbrs();
					if (aim != null) {
						if (aim.getMemberByMbrIdOid() == qualifyInvs.getMember())
							out.put("TABLE", i, "MBR_ACC_NO", aim.getMbrAccNo());
					}
				}
				out.put("TABLE", i, "OBJID", qualifyInvs.getObjid());
				out.put("TABLE", i, "MBR_ID", qualifyInvs.getMember().getMbrId());
				out.put("TABLE", i, "REG_NO", Integer.toString(investor.getRegistryNo()));
				out.put("TABLE", i, "QUALIFICATION_STAT", investor.getQualificationStat());

				if (investor.getTitle() != null)
					out.put("TABLE", i, "INV_TITLE", qualifyInvs.getInvestor().getTitle());
				else
					out.put("TABLE", i, "INV_TITLE", investor.getFirstName() + " " + investor.getLastName());

				out.put("TABLE", i, "INV_OID", qualifyInvs.getInvestor().getObjid());
				i++;
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return out;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS_BY_ACC_NO)
	public SP getQualifyInvsByAccNo(SP in) throws KSPException {

		Session session = null;

		Iterator aiIterator = null;
		SP out = new SP();
		try {
			session = HibernateUtil.getSession();

			String mbrId = in.existsKey("MEMBER_ID") ? in.getAsString("MEMBER_ID") : "";
			String accNo = in.existsKey("ACC_NO") ? in.getAsString("ACC_NO") : "";
			String invQualicationStat = in.existsKey("QUALIFICATION_STAT") ? in.getAsString("QUALIFICATION_STAT") : "";

			StringBuilder sql = new StringBuilder();
			sql.append(" select  ai ");
			sql.append("  from AccsInMbr aim, AccountIdentity ai ");
			if (StringUtils.isNotEmpty(mbrId))
				sql.append(" where ai.member.mbrId=:mbrId and aim.account.objid = ai.account.objid ");
			if (StringUtils.isNotEmpty(accNo))
				sql.append("  and aim.mbrAccNo=:mbrAccNo ");

			if (StringUtils.isNotEmpty(invQualicationStat))
				sql.append(" and ai.investor.qualificationStat =:invQualicationStat");

			Query<AccountIdentity> query = session.createQuery(sql.toString());
			if (StringUtils.isNotEmpty(mbrId))
				query.setParameter("mbrId", mbrId);
			if (StringUtils.isNotEmpty(accNo))
				query.setParameter("mbrAccNo", accNo);
			if (StringUtils.isNotEmpty(invQualicationStat))
				query.setParameter("invQualicationStat", invQualicationStat);

			List<AccountIdentity> accountIndentityList = query.list();

			int i = 0;
			for (AccountIdentity ai : accountIndentityList) {

				Investor investor = ai.getInvestor();

				if (ai.getAccount() != null) {
					if (ai.getAccount().getAccType() != null && ai.getAccount().getAccType().equals(HESAP_TIPI_NAMA))
						out.put("TABLE", i, "JOINT_ACC", ai.getAccount().getJointAcc());

					AccsInMbr aim = ai.getAccount().getAccsInMbrs();
					if (aim != null) {
						if (aim.getMemberByMbrIdOid() == ai.getMember())
							out.put("TABLE", i, "MBR_ACC_NO", aim.getMbrAccNo());
					}
				}
				out.put("TABLE", i, "OBJID", ai.getObjid());
				out.put("TABLE", i, "MBR_ID", ai.getMember().getMbrId());
				out.put("TABLE", i, "REG_NO", Integer.toString(investor.getRegistryNo()));
				out.put("TABLE", i, "QUALIFICATION_STAT", investor.getQualificationStat());

				if (investor.getTitle() != null)
					out.put("TABLE", i, "TITLE", ai.getInvestor().getTitle());
				else
					out.put("TABLE", i, "TITLE", investor.getFirstName() + " " + investor.getLastName());

				out.put("TABLE", i, "INV_OID", ai.getInvestor().getObjid());
				i++;
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return out;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_ENTRY_QUALIFY_INVS)
	public SP newQualifyInvsEntry(SP in) throws KSPException {

		Session session = null;
		SP out = new SP();

		try {
			session = HibernateUtil.getSession();

			String mbrId = in.getAsString("MBR_ID");
			String mbrAccNo = in.existsKey("MBR_ACC_NO") ? in.getAsString("MBR_ACC_NO") : "";
			String regNo = in.getAsString("REG_NO");
			String statusCode = in.getAsString("STATUS_CODE");
			String msgIdOid = in.getAsString("MESSAGE_OID");
			String qualificationStat = in.existsKey("QUALIFICATION_STAT") ? in.getAsString("QUALIFICATION_STAT") : "";

			Member member = AccountUtil.getMember(mbrId);
			Account account = AccountUtil.getAccount(mbrId, mbrAccNo, true);
			Investor investor = AccountUtil.getInvestorByRegNo(regNo, null);

			if (in.existsKey("FROM_OI") || in.existsKey("FROM_CSV")) {

				if (null == investor)
					throw new KSPException(Y123_errorCode, "Sicil Numarası INVESTORS Listesinde tanımlı olmalıdır.");

				if (investor.getInvStat() != null && investor.getInvStat().equals(PASIF))
					throw new KSPException(Y124_errorCode, "Sicil Numarasının Statusu P- Pasif olmamalıdır. ");

				if (statusCode.equals(QUALIFY_INVS_GIRIS)) {

					SP error741 = new SP();
					error741.put("INV_OID", investor.getObjid());
					error741.put("MEMBER_ID", mbrId);
					error741.put("STATUS_CODE", QUALIFY_INVS_GIRIS);
					error741.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS);
					SP errorOut = ServiceExecuter.execute(error741);

					if (errorOut.getSize("TABLE") > 0) {
						throw new KSPException(TM741_errorCode, "");
					}

					/*
					 * TM742 Sicil niteliklidir, nitelikli sicil girişi yapılamaz. (Giriş işlemi için ilgili üye+sicile ait nitelikli yatırımcı tablosunda ON veya SG durumunda kayıt var ise hata
					 * verilecektir.)
					 */
					SP error742 = new SP();
					error742.put("INV_OID", investor.getObjid());
					error742.put("MEMBER_ID", mbrId);
					error742.put("STATUS_CODE", QUALIFY_INVS_GIRIS_ONAY + "," + QUALIFY_INVS_SILME_GIRIS);
					error742.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS);
					errorOut = ServiceExecuter.execute(error742);

					if (errorOut.getSize("TABLE") > 0) {
						throw new KSPException(TM742_errorCode, "");
					}
				}
				else if (statusCode.equals(QUALIFY_INVS_SILME_GIRIS)) {
					SP error743 = new SP();
					error743.put("INV_OID", investor.getObjid());
					error743.put("MEMBER_ID", mbrId);
					error743.put("STATUS_CODE", QUALIFY_INVS_SILME_GIRIS);
					error743.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS);
					SP errorOut = ServiceExecuter.execute(error743);

					if (errorOut.getSize("TABLE") > 0)
						throw new KSPException(TM743_errorCode, "");
				}

				if (investor.getAccountIdentities() != null) {
					boolean found = false;
					for (AccountIdentity ai : (Set<AccountIdentity>) investor.getAccountIdentities()) {
						if (ai.getMember().getMbrId().equals(mbrId))
							found = true;
					}
					if (!found) {
						throw new KSPException(TM589_errorCode, "");
					}
				}
			}

			QualifyInvs qualifyInv = null;

			if (statusCode.equals(QUALIFY_INVS_GIRIS)) {
				qualifyInv = new QualifyInvs();
				qualifyInv.setMember(member);
				qualifyInv.setAccount(account);
				qualifyInv.setInvestor(investor);
				qualifyInv.setStatusCode(statusCode);
				qualifyInv.setRecordStatus(STATUS_ACTIVE);
				qualifyInv.setEntryMsgId(msgIdOid);
				qualifyInv.setQualificationStat(qualificationStat);
				session.save(qualifyInv);
				session.flush();

			}
			else if (statusCode.equals(QUALIFY_INVS_SILME_GIRIS)) {
				qualifyInv = getQualifyInv(investor.getObjid());
				qualifyInv.setQualificationStat(qualificationStat);
				qualifyInv.setStatusCode(statusCode);
				qualifyInv.setDeleteMsgId(msgIdOid);
				qualifyInv.setDeleteCsdAccOid(mbrAccNo);
				qualifyInv.setDeleteMbrIdOid(member.getObjid());
				session.update(qualifyInv);
				session.flush();
			}

			String userCode = in.get("SENDER").toString();
			String mbrID = in.get("MBR_ID").toString();

			/*
			 * Kullanıcının "Nitelikli Yatırımcı Giriş Onay" yetkisi(ACCEPT_QUALIFY_INVS) var ise kayıt onaylanmaya çalışılır.
			 */
			SP authApprove = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, mbrID, KSPConstants.HESAP,
			        statusCode.equals(QUALIFY_INVS_GIRIS) ? AccountConstants.PURPOSE_ACCEPT_QUALIFY_INVS
			                : AccountConstants.PURPOSE_ACCEPT_NEW_DELETE_QUALIFY_INVS);

			if (!authApprove.isEmpty()) {
				SP approveSP = new SP();
				approveSP.put("STATUS_CODE", statusCode.equals(QUALIFY_INVS_GIRIS) ? QUALIFY_INVS_GIRIS_ONAY : QUALIFY_INVS_SILME_ONAY);

				if (statusCode.equals(QUALIFY_INVS_GIRIS))
					approveSP.put("STATUS_CODE_SEARCH", QUALIFY_INVS_GIRIS);
				else if (statusCode.equals(QUALIFY_INVS_SILME_GIRIS))
					approveSP.put("STATUS_CODE_SEARCH", QUALIFY_INVS_SILME_GIRIS);
				else
					approveSP.put("STATUS_CODE_SEARCH", QUALIFY_INVS_GIRIS_ONAY);

				approveSP.put("MESSAGE_OID", msgIdOid);
				approveSP.put("MEMBER_ID", mbrId);
				approveSP.put("REG_NO", regNo);
				approveSP.put("QUALIFICATION_STAT", qualificationStat);
				approveSP.put("SENDER", userCode);
				approveSP.put("TABLE", 0, "OBJID", qualifyInv.getObjid());
				approveSP.put("TABLE", 0, "SELECT", true);
				approveSP.setServiceName(MksServiceEnum.ACCOUNT_UPDATE_QUALIFY_INVS);
				ServiceExecuter.execute(approveSP);
			}

			if (in.existsKey("FROM_CSV")) {
				String msgOID = in.getAsString("MESSAGE_OID");
				String seqNo = (in.existsKey("ORDER_INDEX")) ? in.getAsString("ORDER_INDEX") : "1";

				String csvRow = in.getAsString("CSV_ROW");
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, null);
			}
			if (qualifyInv != null)
				out.put("OBJID", qualifyInv.getObjid());
			out.put("SELECT", true);

			// Notification
			in.put("ERROR_CODE", _0000_errorCode);
			in.put("TYPE", KSPConstants.HESAP);
			in.put("PURPOSE", AccountConstants.PURPOSE_NEW_QUALIFY_INVS);
			in.put("ORDER_INDEX", "1");
			in.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(in);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}
		catch (KSPException e) {
			if (in.existsKey("FROM_CSV")) {
				String csvRow = in.getAsString("CSV_ROW");
				String msgOID = in.getAsString("MESSAGE_OID");
				String seqNo = (in.existsKey("ORDER_INDEX")) ? in.getAsString("ORDER_INDEX") : "1";
				MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, e);
			}

			ExceptionHandler.throwException(e);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return out;
	}

	public static QualifyInvs getQualifyInv(String invOid) throws KSPException {
		QualifyInvs qualifyInv = null;
		try {
			Session session = HibernateUtil.getSession();
			Query<?> query = session.createQuery(
			        "select q from QualifyInvs q where q.investor.objid = :invOid and q.statusCode = :statusCode");
			query.setParameter("invOid", invOid);
			query.setParameter("statusCode", KSPConstants.QUALIFY_INVS_GIRIS_ONAY);
			if (query.list().size() > 0)
				qualifyInv = (QualifyInvs) query.list().get(0);
			else
				throw new KSPException(TM735_errorCode, "");
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return qualifyInv;
	}

	@MksService(serviceName = MksServiceEnum.ACCOUNT_DELETE_QUALIFY_INVS)
	public SP updateQualifyInvsEntry(SP in) throws KSPException {

		Session session = null;

		SP out = new SP();
		SP inv = new SP();
		String msgIdOid = in.getAsString("MESSAGE_OID");
		String qualificationStat = in.existsKey("QUALIFICATION_STAT") ? in.getAsString("QUALIFICATION_STAT") : "";
		try {
			session = HibernateUtil.getSession();
			String statusCode = in.getAsString("STATUS_CODE");
			for (int j = 0; j < in.getSize("TABLE"); j++) {

				if (in.get("TABLE", j, "SELECT").toBoolean()) {

					inv.put("INV_OID", in.get("TABLE", j, "INV_OID").toString());
					inv.put("STATUS_CODE", QUALIFY_INVS_GIRIS_ONAY);
					inv.setServiceName(MksServiceEnum.ACCOUNT_GET_QUALIFY_INVS);
					SP outSP = ServiceExecuter.execute(inv);

					for (int i = 0; i < outSP.getSize("TABLE"); i++) {

						QualifyInvs qualifyInv = session.get(QualifyInvs.class, outSP.getAsString("TABLE", i, "OBJID"));
						qualifyInv.setStatusCode(statusCode);
						qualifyInv.setQualificationStat(qualificationStat);
						if (statusCode.equals(QUALIFY_INVS_SILME_GIRIS)) {
							qualifyInv.setDeleteMsgId(msgIdOid);
							qualifyInv.setDeleteCsdAccOid(in.getAsString("TABLE", j, "MBR_ACC_NO"));
							qualifyInv.setDeleteMbrIdOid(in.getAsString("SENDER_MEMBER_OID"));
						}
						session.save(qualifyInv);

						out.put("TABLE", j, "OBJID", qualifyInv.getObjid());
						out.put("TABLE", j, "SELECT", true);
					}

				}
			}

			session.flush();

			// Notification
			in.put("ERROR_CODE", _0000_errorCode);
			in.put("TYPE", KSPConstants.HESAP);
			in.put("PURPOSE", AccountConstants.PURPOSE_NEW_QUALIFY_INVS);
			in.put("ORDER_INDEX", "1");
			in.setServiceName(MksServiceEnum.NOTIFICATION_MAKE_NOTIFICATION);
			try {
				ServiceExecuter.execute(in);
			}
			catch (Exception e) {
				MkkLogger.log(MkkLevel.WARN, null, e);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return out;
	}

	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.ACCOUNT_ENTRY_QUALIFY_INVS_CSV)
	public SP newQualifyInvsEntryCSV(SP spin) throws KSPException {

		SP out;
		CsvReader csv = null;
		Map<String, String> regNoMap = new HashMap<String, String>();

		try {
			String msgOID = spin.getAsString("MESSAGE_OID");
			String messageId = spin.getAsString("MESSAGE_ID");
			String sendRef = spin.getAsString("SENDER_REFERENCE");
			String sendMember = spin.getAsString("SENDER_MEMBER");
			String purpose = spin.getAsString("PURPOSE");
			String csvString = spin.getAsString("CSV");
			String sender = spin.getAsString("SENDER");
			String type = spin.getAsString("TYPE");
			String receiver = spin.getAsString("RECEIVER");
			String senderType = spin.getAsString("SENDER_TYPE");
			csv = CsvReader.parse(csvString);

			SP spService = new SP();
			spService.put("MESSAGE_OID", msgOID);
			spService.put("MESSAGE_ID", messageId);
			spService.put("SENDER", sender);
			spService.put("RECEIVER", receiver);
			spService.put("PURPOSE", purpose);
			spService.put("TYPE", type);
			spService.put("SENDER_TYPE", senderType);
			spService.put("SENDER_REFERENCE", sendRef);
			spService.put("SENDER_MEMBER", sendMember);

			String csvRow;
			while (csv.readRecord()) {
				// 1,12345710,12345711
				String seqNo = csv.get(0); // Order Index
				String mbrId = csv.get(1); // oldRegNo
				String regNo = csv.get(2); // newRegNo
				String isQualified = csv.get(3);

				csvRow = csv.getRawRecord();
				spService.put("CSV_ROW", csvRow);
				if (!regNoMap.containsKey(regNo))
					regNoMap.put(regNo, mbrId);
				else {
					KSPException kse = new KSPException(TH130_errorCode);
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
					continue;
				}

				if (!sendMember.equals(MKK_CODE) && !sendMember.equals(mbrId)) {
					KSPException kse = new KSPException(KT208_errorCode, "Sisteme bağlanan üye ile csv dosyasında yer alan üye aynı olmalıdır.", new String[] { mbrId });
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
					continue;
				}

				if (null == AccountUtil.getMember(mbrId)) {
					KSPException kse = new KSPException(U001_errorCode, "Gönderen Üye kodu tanımlı olmalıdır.", new String[] { mbrId });
					MessageDetailUtil.createMessageDetailWithNewTrx(msgOID, seqNo, csvRow, kse);
					continue;
				}

				if (isQualified.equals(EVET)) {

					spService.put("ORDER_INDEX", seqNo);
					spService.put("MBR_ID", mbrId);
					spService.put("REG_NO", regNo);
					spService.put("FROM_CSV", true);
					spService.put("QUALIFICATION_STAT", isQualified);
					spService.put("STATUS_CODE", QUALIFY_INVS_GIRIS);
					spService.setServiceName(MksServiceEnum.ACCOUNT_ENTRY_QUALIFY_INVS);
					ServiceExecuter.executeInQueueNewTx(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);

				}
				else if (isQualified.equals(HAYIR)) {

					spService.put("ORDER_INDEX", seqNo);
					spService.put("MBR_ID", mbrId);
					spService.put("REG_NO", regNo);
					spService.put("FROM_CSV", true);
					spService.put("QUALIFICATION_STAT", isQualified);
					spService.put("STATUS_CODE", QUALIFY_INVS_SILME_GIRIS);
					spService.setServiceName(MksServiceEnum.ACCOUNT_ENTRY_QUALIFY_INVS);
					ServiceExecuter.executeInQueueNewTx(spService, JMSConstants.WEBLOGIC_JMS_ACCOUNT_QUEUE);
				}

			}
		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}
		finally {
			if (csv != null) {
				csv.close();
			}
		}
		return new SP();
	}

	public static boolean checkHasInvestorQualificationStat(String investorOid, List<String> qualificationStatList) {
		Session session;
		try {
			session = HibernateUtil.getSession();
			Query<?> query = session.createQuery("select inv from Investor inv where inv.objid=:objid and inv.qualificationStat in (:qualificationStat)");
			query.setParameter("objid", investorOid);
			query.setParameter("qualificationStat", qualificationStatList);
			if (query.list().size() > 0)
				return true;

		}
		catch (Exception e) {
			MkkLogger.log(MkkLevel.WARN, null, e);
		}

		return false;

	}
}