/*
 * Created on 15.Eyl.2005
 *
 * To change the template for this generated file go to
 * Window&gt;Preferences&gt;Java&gt;Code Generation&gt;Code and Comments
 */
package tr.com.mkk.ksp.account;

import java.util.List;

import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.internal.InvestorUtil;
import tr.com.mkk.ksp.account.orm.InvRegPasswdReq;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

/**
 * @author abaser Creation Date: 15.Eyl.2005 / 17:04:41
 */
@Component(name = MksComponent.Account)
public class TH80 implements KSPConstants, ErrorConstants {

	@MksService(serviceName = MksServiceEnum.ACCOUNT_INVESTOR_PASSWORD_CANCEL)
	public SP cancel(SP spin) throws KSPException {
		SP spout = new SP();

		Session session = null;

		String msgOid = spin.getAsString("MESSAGE_OID");
		String purpose = spin.getAsString("PURPOSE");
		String sendRef = spin.getAsString("SENDER_REFERENCE");
		String sendMember = spin.getAsString("SENDER_MEMBER");
		String userCode = spin.get("SENDER").toString();
		String invRegNo = spin.getAsString("INV_REG_NO");

		try {
			SP authBag = AccountUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, sendMember, KSPConstants.HESAP, purpose);
			if (!authBag.existsKey("AUTH_ID_OID")) {
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderenin ilgili kurumdan bu işlemi yapmaya yetkisi yoktur");
			}

			session = HibernateUtil.getSession();

			Investor investor = AccountUtil.getInvestorByRegNo(invRegNo);
			if (investor == null) {
				throw new KSPException(ErrorConstants.YB02_errorCode, "Sicil numarası sistemde tanımlı olmalıdır");
			}

			if (!InvestorUtil.isInvestorDefinedInMbr(invRegNo, sendMember)) {
				throw new KSPException(ErrorConstants.Y141_errorCode, "Sicil numarası üyede tanımlı olmalıdır");
			}
			Query<?> query = session.createQuery("select irpr from InvRegPasswdReq irpr where irpr.RegistryNoOid =:RegistryNoOid  "
					+ "and irpr.OpStat =:OpStat order by irpr.ReqDate desc ");
			query.setParameter("RegistryNoOid", investor.getObjid());
			query.setParameter("OpStat", OP_STAT_AKTIF);
			List list = query.list();

			InvRegPasswdReq invRegPasswd = null;
			if (list.size() > 0) {
				invRegPasswd = (InvRegPasswdReq) list.get(0);
				if (!invRegPasswd.getPassPrintStat().equals(STAT_HAYIR)) {
					throw new KSPException(ErrorConstants.YB11_errorCode,
							"SİCİL ŞİFRESİ GÖNDERİLECEK YATIRIMCI listesinde SICIL_SIFRE _BASIM sahası: Hayır ‘H’ olmalıdır");

				}
				else {
					session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(invRegPasswd);
					session.refresh(invRegPasswd);
					invRegPasswd.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(invRegPasswd);
					session.flush();
				}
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

}