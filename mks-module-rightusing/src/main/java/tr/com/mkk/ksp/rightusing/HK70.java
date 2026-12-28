package tr.com.mkk.ksp.rightusing;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.rightusing.internal.RightUsingUtil;
import tr.com.mkk.ksp.rightusing.orm.DividentUpdateEntry;
import tr.com.mkk.ksp.rightusing.orm.RightUsers;

/**
 * @author fyesiltas
 * 
 */
@Component(name = MksComponent.RightUsing)
public class HK70 {

	@MksService(serviceName = MksServiceEnum.SERVICE_HK70_UPDATE_ENTER)
	public SP process_updateEnter(SP spin) throws KSPException {
		Session session = null;
		SP spout = new SP();

		try {
			String refNo = spin.getAsString("REF_NO");
			String yenidurum = spin.getAsString("DURUM");
			BigDecimal yeniBakiye = spin.get("BAKIYE").toBigDecimal();
			BigDecimal yeniTemettuTutari = spin.get("TEMETTU_TUTARI").toBigDecimal();
			String yeniKomisyonTarihi = spin.getAsString("KOMISYON_TARIHI");
			String sruObjid = spin.getAsString("SRU_OBJID");
			String senderMember = spin.getAsString("SENDER_MEMBER");
			String enterUser = spin.getAsString("ENTER_USER");
			String purpose = spin.getAsString("PURPOSE");
			String accNo = spin.getAsString("HESAP");

			session = HibernateUtil.getSession();

			StringBuilder sqlStr = new StringBuilder();
			sqlStr.append("select sru " +
					" from RightUsers sru, DividentUpdateEntry due " +
					" where sru.objid = :sruObjid " +
					" and sru.objid = due.secRuOid " +
					" and due.state = 'G' ");

			Query<?> query = session.createQuery(sqlStr.toString());
			query.setParameter("sruObjid", sruObjid);

			List list = query.list();
			if (list.size() > 0) {
				throw new KSPException(ErrorConstants.HK120_errorCode,
						"Hak Kullanım sahipleri kayıt güncelleme listesinde GİRİŞ durumunda bekleyen kayıt olmamalıdır. ");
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

			if (yeniBakiye.compareTo(sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu()) == 0
					&& yeniTemettuTutari
							.compareTo(sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance()) != 0) {
				throw new KSPException(ErrorConstants.HK128_errorCode, "Bakiye ve Temettü Tutarı birlikte güncellenmelidir.");
			}

			if (yeniBakiye.compareTo(sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu()) != 0
					&& yeniTemettuTutari
							.compareTo(sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance()) == 0) {
				throw new KSPException(ErrorConstants.HK128_errorCode, "Bakiye ve Temettü Tutarı birlikte güncellenmelidir.");
			}

			if ((yeniBakiye.compareTo(sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu()) == 0
					|| yeniTemettuTutari.compareTo(sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance()) == 0)
					&& StringUtils.equals(yenidurum, sruObject.getOpStat())
					&& StringUtils.equals(yeniKomisyonTarihi, sruObject.getComissionDate()))
				throw new KSPException(ErrorConstants.HK124_errorCode,
						"İşlem Durumu, Komisyon Tarihi, Bakiye + Temettü Tutarı alanlarından biri güncellenmelidir. ");

			// bakiye ve temettu miktarları beraber değiştirilmiş ise bu
			// kontroller yapılsın.
			if (yeniBakiye.compareTo(sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu()) != 0
					&& yeniTemettuTutari
							.compareTo(sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance()) != 0) {

				if (yeniTemettuTutari.compareTo(new BigDecimal(0)) == 0 || yeniBakiye.compareTo(new BigDecimal(0)) == 0) {
					throw new KSPException(ErrorConstants.HK125_errorCode, "Girilen bakiye veya girilen temettü tutarı '0' (sıfır) olamaz.  ");
				}

				BigDecimal bakiyeFark = (sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getBalSubjectToRu())
						.subtract(yeniBakiye);
				BigDecimal temettuFark = (sruObject.getRuBalance() == null ? new BigDecimal(0) : (BigDecimal) sruObject.getRuBalance())
						.subtract(yeniTemettuTutari);
				if (bakiyeFark.compareTo(new BigDecimal(0)) == 0 || temettuFark.compareTo(new BigDecimal(0)) == 0) {
					throw new KSPException(ErrorConstants.HK126_errorCode, "Kalan bakiye veya kalan temettü tutarı '0' (sıfır) olamaz.   ");
				}
			}

			if (spin.existsKey("VAR_ORG") && !spin.getAsString("VAR_ORG").equals("MKK")
					&& !(StringUtils.equals("GR", eskidurum) && StringUtils.equals("OM", yenidurum))) {
				throw new KSPException(ErrorConstants.HK167_errorCode);
			}
			SP tempSp = RightUsingUtil.getDefinedUser(enterUser);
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
			DividentUpdateEntry due = new DividentUpdateEntry();
			due.setState("G");
			due.setMbrUserEntry(tempSp.getAsString("USER_OID"));
			due.setMsgIdOid(spin.getAsString("MESSAGE_OID"));
			due.setNewAmount(yeniTemettuTutari);
			due.setOldAmount(sruObject.getRuBalance() == null ? new BigDecimal(0) : sruObject.getRuBalance());
			due.setNewBalRu(yeniBakiye);
			due.setOldBalRu(sruObject.getBalSubjectToRu() == null ? new BigDecimal(0) : sruObject.getBalSubjectToRu());
			due.setNewComissionDate(MKKDateTimeUtil.parseMKKDateFormattedString(yeniKomisyonTarihi));
			due.setOldComissionDate(MKKDateTimeUtil.parseMKKDateFormattedString(sruObject.getComissionDate()));
			due.setNewOpStat(yenidurum);
			due.setOldOpStat(sruObject.getOpStat());
			due.setSecRuOid(sruObject.getObjid());
			session.save(due);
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