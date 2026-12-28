/*
 * Created on 15.Eyl.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account;

import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * @author abaser Creation Date: 15.Eyl.2005 / 17:04:41
 */
public class TH86 implements KSPConstants, ErrorConstants {

	public static SP save(SP spin) throws KSPException {
		SP spout = new SP();

		Session session = null;

		String msgOid = spin.getAsString("MESSAGE_OID");
		String purpose = spin.getAsString("PURPOSE");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String updUserCode = spin.getAsString("SENDER");

		String invRegNo = spin.getAsString("INV_REG_NO");
		String reqDate = spin.getAsString("REQ_DATE");
		String printStat = spin.getAsString("PRINT_STAT");
		String sendStat = spin.getAsString("SEND_STAT");
		String arrivalSat = spin.getAsString("ARRIVAL_STAT");
		String printDate = spin.getAsString("PRINT_DATE");
		String sendDate = spin.getAsString("SEND_DATE");
		String arrivalDate = spin.getAsString("ARRIVAL_DATE");
		String commStat = spin.getAsString("COMM_STAT");
		String commDate = spin.getAsString("COMM_DATE");
		String postalBarcode = spin.getAsString("POSTAL_BARCODE");
		String userCode = spin.getAsString("USER_CODE");
		String sendMember = spin.getAsString("MBR_CODE");
		String classCode = spin.getAsString("CLASS_CODE");
		String objid = spin.getAsString("OBJID");

		try {
			session = HibernateUtil.getSession();
			Member member = AccountUtil.getMember(sendMember);
			if (null == member)
				throw new KSPException(ErrorConstants.U067_errorCode, "Üye kodu tanımlı olmalıdır.", new String[] { sendMember });

			SP updUserSP = new SP();
			updUserSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			updUserSP.put("USER_CODE", updUserCode);
			updUserSP = ServiceExecuter.execute(updUserSP);

			SP userSP = new SP();
			userSP.setServiceName(MksServiceEnum.ACCESS_CONTROL_GET_DEFINED_USER);
			userSP.put("USER_CODE", userCode);
			userSP = ServiceExecuter.execute(userSP);
			if (userSP.isEmpty()) {
				throw new KSPException(ErrorConstants.MY12_errorCode, "Kullanıcı kodu tanımlı olmalıdır.");
			}

			Investor investor = AccountUtil.getInvestorByRegNo(invRegNo);
			if (investor == null) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}

			InvRegPasswdReq invRegPasswdOld = session.get(InvRegPasswdReq.class, objid);
			if (invRegPasswdOld != null) {
				// Eski kayıt silinir.
				invRegPasswdOld.setOpStat(KSPConstants.OP_STAT_PASIF);
				session.update(invRegPasswdOld);
				session.flush();

				// Yeni bir kayıt insert edilir.
				InvRegPasswdReq invRegPasswd = new InvRegPasswdReq();
				invRegPasswd.setMbrIdOid(member);
				invRegPasswd.setMbrUsercodeOid(userSP.getAsString("USER_OID"));
				invRegPasswd.setPassArrivalStat(arrivalSat);
				invRegPasswd.setPassPrintStat(printStat);
				invRegPasswd.setPassSendStat(sendStat);
				invRegPasswd.setClassCode(classCode);
				invRegPasswd.setPassArrivalDate(arrivalDate);
				invRegPasswd.setPassPrintDate(printDate);
				invRegPasswd.setPassSendDate(sendDate);
				invRegPasswd.setCommCollectStat(commStat);
				invRegPasswd.setCommCollectDate(commDate);
				invRegPasswd.setRegistryNoOid(investor);
				invRegPasswd.setReqDate(reqDate);
				invRegPasswd.setPostalBarcode(postalBarcode);
				invRegPasswd.setClassCode(classCode);
				invRegPasswd.setUpdMbrUsercodeOid(updUserSP.getAsString("USER_OID"));

				invRegPasswd.setRecordStatus(KSPConstants.STATUS_ACTIVE);
				invRegPasswd.setOpStat(KSPConstants.OP_STAT_AKTIF);

				// yeni alanlar
				invRegPasswd.setCsdAccIdOid(invRegPasswdOld.getCsdAccIdOid());
				invRegPasswd.setPortfolioValue(invRegPasswdOld.getPortfolioValue());
				invRegPasswd.setPwdStat(invRegPasswdOld.getPwdStat());

				session.save(invRegPasswd);
				session.flush();

			}
			else {
				throw new KSPException(ErrorConstants.YB10_errorCode,
						"SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde sicil numarasına ait kayıt olmalıdır. ");
			}

			AccountUtil.makeNotification(_0000_errorCode, "1", msgOid, purpose, sendRef, sendMember, spin, false);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return spout;
	}

	public static List getInvRegPasswdReq(String invRegNo) throws KSPException {

		Session session = null;
		try {
			session = HibernateUtil.getSession();

			if (!StringUtils.isNumeric(invRegNo)) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}

			Investor investor = AccountUtil.getInvestorByRegNo(invRegNo);
			if (investor == null) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}
			Query<?> query = session.createQuery("select irpr from InvRegPasswdReq irpr where irpr.RegistryNoOid.objid =:RegistryNoOid " +
					"and irpr.OpStat =:OpStat order by irpr.ReqDate desc ");
			query.setParameter("RegistryNoOid", investor.getObjid().toString());
			query.setParameter("OpStat", OP_STAT_AKTIF);
			List list = query.list();

			if (list.size() > 0) {
				return list;
			}
			else {
				throw new KSPException(ErrorConstants.YB10_errorCode,
						"SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde sicil numarasına ait kayıt olmalıdır. ");
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}

		return null;
	}

}
