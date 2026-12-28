package tr.com.mkk.ksp.transfer;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.transfer.internal.TransferConstants;
import tr.com.mkk.ksp.transfer.internal.TransferUtil;
import tr.com.mkk.ksp.transfer.orm.DirectTransException;
import tr.com.mkk.ksp.transfer.orm.SecAcceptancePolicy;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

@Component(name = MksComponent.Transfer)
public class KT72 {
	public static void acceptInvStrUpdate_validate(SP spin) throws KSPException {
	}

	@MksService(serviceName = MksServiceEnum.PARAMETER_DELETE_DIRECT_TRANS_EXCP, validatorMethod = "acceptInvStrUpdate_validate")
	public SP process_DeleteDirectTransExcp(SP spin) throws KSPException {
		Session session = null;
		SP tmpSP = new SP();
		String mbrOID = "", forMbrOID = "", accountID = "";
		String accOid = "";
		try {

			session = HibernateUtil.getSession();

			String memberID = spin.getAsString("MEMBER_ID");

			tmpSP.clear();
			tmpSP.put("MEMBER_ID", memberID);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			SP spMember = ServiceExecuter.execute(tmpSP);
			if (spMember.existsKey("MBR_OID")) {
				mbrOID = spMember.getAsString("MBR_OID");
			}
			else {
				throw new KSPException(ErrorConstants.U001_errorCode, "Uygulanan üye tanımlı değil!");
			}

			String forMemberID = spin.getAsString("FOR_MEMBER_ID");

			tmpSP.clear();
			tmpSP.put("MEMBER_ID", forMemberID);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			SP spForMember = ServiceExecuter.execute(tmpSP);

			if (spForMember.existsKey("MBR_OID")) {
				forMbrOID = spForMember.getAsString("MBR_OID");
			}
			else {
				throw new KSPException(ErrorConstants.U001_errorCode, "Uygulanan üye tanımlı değil!");
			}
			accountID = spin.getAsString("ACC_NO");
			SP accSP = new SP();
			accSP.put("ACC_NO", accountID);
			accSP.put("MEMBER_OID", mbrOID);
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP = ServiceExecuter.execute(accSP);
			if (accSP.existsKey("ACC_OID"))
				accOid = accSP.getAsString("ACC_OID");
			else
				throw new KSPException(ErrorConstants.TM114_errorCode, "hesap tanımlı değil!");

			Query qt = session.createQuery("select dte from DirectTransException dte "
					+ " where dte.memberByForMbrIdOid = :forMemberOid "
					+ " and dte.memberByMbrIdOid = :memberOid " +
					"and dte.account =:accOid");
			qt.setParameter("forMemberOid", forMbrOID);
			qt.setParameter("memberOid", mbrOID);
			qt.setParameter("accOid", accOid);

			List list = qt.list();

			if (!(list.size() > 0)) {
				throw new KSPException(ErrorConstants.TM59_errorCode, " ");
			}

			DirectTransException directTransExcept = (DirectTransException) list.get(0);
			directTransExcept.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(directTransExcept);
			TransferUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.PARAMETER_ADD_DIRECT_TRANS_EXCP, validatorMethod = "acceptInvStrUpdate_validate")
	public SP process_AddDirectTransExcp(SP spin) throws KSPException {
		Session session = null;
		SP tmpSP = new SP();
		String mbrOID = "", forMbrOID = "", accountID = "";
		String accOid = "";
		try {

			session = HibernateUtil.getSession();

			String memberID = spin.getAsString("MEMBER_ID");

			tmpSP.clear();
			tmpSP.put("MEMBER_ID", memberID);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			SP spMember = ServiceExecuter.execute(tmpSP);
			if (spMember.existsKey("MBR_OID")) {
				mbrOID = spMember.getAsString("MBR_OID");
			}
			else {
				throw new KSPException(ErrorConstants.U001_errorCode, "Uygulanan üye tanımlı değil!");
			}

			String forMemberID = spin.getAsString("FOR_MEMBER_ID");

			tmpSP.clear();
			tmpSP.put("MEMBER_ID", forMemberID);
			tmpSP.setServiceName(MksServiceEnum.ACCOUNT_GET_MEMBER);

			SP spForMember = ServiceExecuter.execute(tmpSP);

			if (spForMember.existsKey("MBR_OID")) {
				forMbrOID = spForMember.getAsString("MBR_OID");
			}
			else {
				throw new KSPException(ErrorConstants.U001_errorCode, "Uygulanan üye tanımlı değil!");
			}
			accountID = spin.getAsString("ACC_NO");
			SP accSP = new SP();
			accSP.put("ACC_NO", accountID);
			accSP.put("MEMBER_OID", mbrOID);
			accSP.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			accSP = ServiceExecuter.execute(accSP);
			if (accSP.existsKey("ACC_OID"))
				accOid = accSP.getAsString("ACC_OID");
			else
				throw new KSPException(ErrorConstants.TM114_errorCode, "hesap tanımlı değil!");

			SP senderAccountSP = new SP();
			senderAccountSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			senderAccountSP.put("MEMBER_ID", memberID);
			senderAccountSP.put("ACC_NO", accountID);
			senderAccountSP.put("USER_TYPE", spin.getAsString(TransferConstants.MESSAGE_SENDER_USER_TYPE));
			senderAccountSP.put("MSG_TYPE", spin.getAsString(TransferConstants.MESSAGE_TYPE_CODE));
			senderAccountSP.put("MSG_FUNCTION", spin.getAsString(TransferConstants.MESSAGE_PURPOSE));
			senderAccountSP.put("SEND_OR_RECEIVE", KSPConstants.SENDER);

			try {
				ServiceExecuter.execute(senderAccountSP);
			}
			catch (KSPException e) {
				if (StringUtils.equals(KSPConstants.HESAP_AKTEMHES, accountID)
						&& (StringUtils.equals(ErrorConstants.Y182_errorCode, e.getCode()) || StringUtils.equals(ErrorConstants.Y076_errorCode, e.getCode()))) {
					MkkLogger.log(MkkLevel.WARN, null, e);
				}
				else
					throw e;
			}

			Query qt = session.createQuery("select dte from DirectTransException dte "
					+ " where dte.memberByForMbrIdOid = :forMemberOid "
					+ " and dte.memberByMbrIdOid = :memberOid " +
					"and dte.account =:accOid");
			qt.setParameter("forMemberOid", forMbrOID);
			qt.setParameter("memberOid", mbrOID);
			qt.setParameter("accOid", accOid);

			List list = qt.list();

			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.TM58_errorCode, " ");
			}

			qt = session.createQuery("select secPol from SecAcceptancePolicy as secPol " +
					"where (secPol.policyChangeDate, secPol.memberByForMbrIdOid, secPol.memberByMbrIdOid) in " +
					"(select max(sap.policyChangeDate),sap.memberByForMbrIdOid,sap.memberByMbrIdOid from SecAcceptancePolicy as sap " +
					"where sap.memberByForMbrIdOid =:forMemberOid and sap.memberByMbrIdOid =:memberOid " +
					"and trunc(sap.policyChangeDate) < to_date(:today, 'YYYYMMDD') group by sap.memberByMbrIdOid, sap.memberByForMbrIdOid)");

			qt.setParameter("forMemberOid", forMbrOID);
			qt.setParameter("memberOid", mbrOID);
			qt.setParameter("today", new MKKDateTime(true).toDateString());

			List listSecAcc = qt.list();
			SecAcceptancePolicy secAppPol = null;
			if (listSecAcc.size() > 0) {
				secAppPol = (SecAcceptancePolicy) listSecAcc.get(0);
			}
			String directTransAccept = "";
			if (secAppPol != null && secAppPol.getDirectSecTrans().equals("Y")) {
				directTransAccept = "N";
			}
			else {
				directTransAccept = "Y";
			}

			DirectTransException directTransExcept = new DirectTransException();
			directTransExcept.setMemberByForMbrIdOid(forMbrOID);
			directTransExcept.setMemberByMbrIdOid(mbrOID);
			directTransExcept.setDirectTransAccpt(directTransAccept);
			directTransExcept.setAccount(accOid);
			directTransExcept.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			session.save(directTransExcept);
			TransferUtil.call_NOTIFICATION(spin,
					spin.getAsString("ORDER_INDEX"),
			        ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return new SP();
	}
}