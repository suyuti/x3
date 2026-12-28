package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DividentUpdateEntry;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;
import tr.com.mkk.ksp.rightusing.orm.RightUsingInfo;
import tr.com.mkk.ksp.securities.orm.IsinsMic;

/**
 * @author fyesiltas
 * 
 */
@Component(name = MksComponent.RightUsing)
public class HK72 {
	@MksService(serviceName = MksServiceEnum.SERVICE_HK72_UPDATE_APPROVE)
	public SP process_updateApprove(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			String refNo = spin.getAsString("REF_NO");
			String yenidurum = spin.getAsString("DURUM");
			BigDecimal yeniBakiye = spin.get("BAKIYE").toBigDecimal();
			BigDecimal yeniTemettuTutari = spin.get("TEMETTU_TUTARI").toBigDecimal();
			String sruObjid = spin.getAsString("SRU_OBJID");
			String dueObjid = spin.getAsString("DUE_OBJID");
			String senderMember = spin.getAsString("SENDER_MEMBER");
			String approveUser = spin.getAsString("APPROVE_USER");
			String purpose = spin.getAsString("PURPOSE");
			String accNo = spin.getAsString("HESAP");
			session = HibernateUtil.getSession();

			DividentUpdateEntry dueObject = session.get(DividentUpdateEntry.class, dueObjid);
			if (!StringUtils.equals(dueObject.getState().toString(), "G")) {
				throw new KSPException(ErrorConstants.HK121_errorCode,
						"Hak Kullanım sahipleri kayıt güncelleme listesinde ilgili kayıt Giriş durumunda olmalıdır.  ");
			}

			RightUsers sruObject = session.get(RightUsers.class, sruObjid);
			String eskidurum = sruObject.getOpStat();
			if (yeniBakiye.compareTo(sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu()) == 1) {
				throw new KSPException(ErrorConstants.HK122_errorCode,
						"Hak Kullanım sahipleri listesinde ilgili kaydın Bakiyesi >= Girilen Bakiye olmalıdır.");
			}

			if (yeniTemettuTutari.compareTo(sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance()) == 1) {
				throw new KSPException(ErrorConstants.HK123_errorCode,
						"Hak Kullanım sahipleri listesinde ilgili kaydın Temettü Tutarı >= Girilen Temettü Tutarı olmalıdır. ");
			}

			// bakiye ve temettu miktarları beraber değiştirilmiş ise bu
			// kontroller yapılsın.
			BigDecimal bakiyeFark = (sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu())
					.subtract(yeniBakiye);
			BigDecimal temettuFark = (sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance())
					.subtract(yeniTemettuTutari);

			if (yeniBakiye.compareTo(sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu()) != 0
					|| yeniTemettuTutari
							.compareTo(sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance()) != 0) {

				if (yeniTemettuTutari.compareTo(new BigDecimal(0)) == 0 || yeniBakiye.compareTo(new BigDecimal(0)) == 0) {
					throw new KSPException(ErrorConstants.HK125_errorCode, "Girilen bakiye veya girilen temettü tutarı '0' (sıfır) olamaz.  ");
				}

				if (bakiyeFark.compareTo(new BigDecimal(0)) == 0 || temettuFark.compareTo(new BigDecimal(0)) == 0) {
					throw new KSPException(ErrorConstants.HK126_errorCode, "Kalan bakiye veya kalan temettü tutarı '0' (sıfır) olamaz.   ");
				}
			}

			if (spin.existsKey("VAR_ORG") && !spin.getAsString("VAR_ORG").equals("MKK")
					&& !(StringUtils.equals("GR", eskidurum) && StringUtils.equals("OM", yenidurum))) {
				throw new KSPException(ErrorConstants.HK167_errorCode);
			}

			SP tempSp = RightUsingUtil.getDefinedUser(approveUser);
			SP member = RightUsingUtil.call_ACCOUNT_GET_MEMBER(spin.getAsString("UYE"), "", "");
			SP spAcc = new SP();
			spAcc.setServiceName(MksServiceEnum.ACCOUNT_GET_ACCOUNT);
			spAcc.put("MEMBER_ID", spin.getAsString("UYE"));
			spAcc.put("ACC_NO", accNo);
			spAcc = ServiceExecuter.execute(spAcc);
			if (!StringUtils.equals(senderMember, KSPConstants.MKK_CODE)) {
				if (spAcc.existsKey("MBR_ID_OID") && StringUtils.equals(member.getAsString("MBR_CLASS_CODE"), KSPConstants.IHRACCI))
					throw new KSPException(ErrorConstants.HK169_errorCode);
			}

			// işlem durumu (STATE) = G Giriş olan kayıt(lar) O Onay durumuna
			// güncellenir.
			dueObject.setState("O");
			dueObject.setMbrUserApprove(tempSp.getAsString("USER_OID"));
			session.update(dueObject);
			session.flush();

			// bakiye ve temettü ikisi de değişmemişse.
			if (yeniBakiye.compareTo(sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu()) == 0
					&& yeniTemettuTutari
							.compareTo(sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance()) == 0) {
				sruObject.setOpStat(yenidurum);
				if (dueObject.getOldOpStat().equals("OK") && dueObject.getNewOpStat().equals("GR")) {
					sruObject.setCorrBankTransOid(null);
				}
				session.update(sruObject);
				session.flush();
			}
			else {
				// eski kayıt(kalan bakiye ve kalan temettu)
				sruObject.setBalSubjectToRu(bakiyeFark);
				sruObject.setRuBalance(temettuFark);
				session.update(sruObject);
				session.flush();

				RightUsers sruClone = (RightUsers) sruObject.clone();
				sruClone.setBalSubjectToRu(yeniBakiye);
				sruClone.setRuBalance(yeniTemettuTutari);
				sruClone.setOpStat(yenidurum);
				sruClone.setComissionDate(sruObject.getComissionDate());
				sruClone.setDivComState("E");
				if (dueObject.getOldOpStat().equals("OK") && dueObject.getNewOpStat().equals("GR")) {
					sruClone.setCorrBankTransOid(null);
				}
				session.save(sruClone);
				session.flush();
			}

			SP paramSP = new SP();
			String mbrId = (session.get(Member.class, sruObject.getMbrIdOid())).getMbrId();
			paramSP.put("SRU_MBR_ID", mbrId);
			paramSP.put("SRU_OP_STAT", sruObject.getOpStat());
			RightUsingInfo rui = session.get(RightUsingInfo.class, sruObject.getRuRefOid());
			paramSP.put("ISSUER_MBR_ID", ((Member) session.get(Member.class, rui.getMbrIdOid())).getMbrId());
			paramSP.put("REF_NO", rui.getRefNo());
			paramSP.put("CAP_INC_DATE", rui.getCapIncDate());
			paramSP.put("TRANS_DATE", rui.getTransDate());
			paramSP.put("ISIN", ((IsinsMic) session.get(IsinsMic.class, rui.getIsinMicOid())).getIsin().getIsin());
			if (spin.existsKey("VAR_ORG") && !spin.getAsString("VAR_ORG").equals("MKK")) {
				/** Bildirim yapılır. */
				RightUsingUtil.makeNotification(refNo, "HK72_UPDATE_APPROVE_MAIL", spin.getAsString("MESSAGE_OID"),
						1, senderMember, spin.getAsString("MESSAGE_ID"), "", false, "", paramSP);
			}
			else {
				RightUsingUtil.makeNotification(refNo, purpose, spin.getAsString("MESSAGE_OID"),
						1, senderMember, spin.getAsString("MESSAGE_ID"), "", false, "", paramSP);
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

	@MksService(serviceName = MksServiceEnum.SERVICE_HK72_UPDATE_CANCEL)
	public SP process_updateCancel(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			String refNo = spin.getAsString("REF_NO");
			String dueObjid = spin.getAsString("DUE_OBJID");
			String senderMember = spin.getAsString("SENDER_MEMBER");
			String approveUser = spin.getAsString("APPROVE_USER");
			String purpose = spin.getAsString("PURPOSE");

			session = HibernateUtil.getSession();

			DividentUpdateEntry dueObject = session.get(DividentUpdateEntry.class, dueObjid);
			if (!StringUtils.equals(dueObject.getState().toString(), "G")) {
				throw new KSPException(ErrorConstants.HK121_errorCode,
						"Hak Kullanım sahipleri kayıt güncelleme listesinde İLGİLİ KAYIT GİRİŞ durumunda olmalıdır.  ");
			}

			// işlem durumu (STATE) = G Giriş olan kayıt(lar) I Onay durumuna
			// güncellenir.
			SP tempSp = RightUsingUtil.getDefinedUser(approveUser);
			dueObject.setState("I");
			dueObject.setMbrUserApprove(tempSp.getAsString("USER_OID"));
			session.update(dueObject);
			session.flush();

			/** Bildirim yapılır. */
			RightUsingUtil.makeNotification(refNo, purpose, spin.getAsString("MESSAGE_OID"),
					1, senderMember, spin.getAsString("MESSAGE_ID"), "", false, "", null);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spout;
	}

}