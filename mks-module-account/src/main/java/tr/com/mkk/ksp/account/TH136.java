package tr.com.mkk.ksp.account;

import java.util.Iterator;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountConstants;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.JointDeclarationEntry;
import tr.com.mkk.ksp.account.orm.JointReasonCode;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.MbrIssueClass;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.Account)
public class TH136 implements ErrorConstants {

	/**
	 * <b>Servis adi: </b>ACCOUNT_TH136_CREATE <br>
	 * <b>Amac: </b>Joint Declaration listesine her bir neden kodu için ayrı kayıt eklenir. <br>
	 * <b>Spect: </b> <br>
	 * <b>Input: </b> SP { SENDER, SENDERMEMBER, messageSP, NEDEN,NEDENKODU,AD,SOYAD,UNVAN,SICILNO,TCKN,VKN,PROCESS_TYPE } <br>
	 * <b>Output: </b>SP
	 * 
	 * @param sp girdi parametrelerini tutan SP nesnesi
	 * @return outSP Cikti parametrelerini tutan SP nesnesi
	 * @throws Exception
	 */

	@MksService(serviceName = MksServiceEnum.ACCOUNT_TH136_CREATE)
	public SP create(SP sp) throws Exception {

		Session session = null;
		SP outSP = null;
		try {
			outSP = new SP();
			session = HibernateUtil.getSession();

			JointReasonCode reason = AccountUtil.getJointReasonCode(sp.getAsString("NEDENKODU"));
			Member member = AccountUtil.getMember(sp.getAsString("SENDERMEMBER"));
			Investor investor = null;
			if (!member.getMemberClass().getMbrClassCode().equals(KSPConstants.IHRACCI)) {
				throw new KSPException(TM957_errorCode, "Bilgi ileten uyenin turu Ihracci, ihrac turu Hisse Senedi olmalidir.");
			}
			else {
				Iterator mbrIssueClassIterator = member.getMbrIssueClass().iterator();
				boolean issueTypeHS = false;
				while (mbrIssueClassIterator.hasNext() && !issueTypeHS) {
					MbrIssueClass mbrIssueClass = (MbrIssueClass) mbrIssueClassIterator.next();
					if (mbrIssueClass.getHisseSenedi() != null && AccountUtil.convToTrueFalse(mbrIssueClass.getHisseSenedi()))
						issueTypeHS = true;
				}
				if (!issueTypeHS)
					throw new KSPException(TM957_errorCode, " Bilgi iletilen uyenin turu Ihracci, ihrac turu Hisse Senedi olmalidir.");
			}

			investor = AccountUtil.getInvestorByRegNo(sp.getAsString("SICILNO"), null);

			if (null == reason) {
				throw new KSPException(TM948_errorCode, "Hesap açma neden kodu tanımlanmış kodlardan farklı olmamalıdır");
			}

			if ((StringUtils.isNotEmpty(sp.getAsString("AD")) || StringUtils.isNotEmpty(sp.getAsString("SOYAD")))
					&& (reason.getReasonCode().equals("10") || reason.getReasonCode().equals("13"))) {
				throw new KSPException(TM951_errorCode, "Neden kodu 10, 13 ise Ad/Soyad bilgisi girilmemelidir.");
			}

			if ((StringUtils.isNotEmpty(sp.getAsString("UNVAN"))) && reason.getReasonCode().equals("12")) {
				throw new KSPException(TM952_errorCode, "Neden kodu 12 ise ünvan bilgisi girilmemelidir.");
			}

			String sql = "select e from JointDeclarationEntry e where e.mbrIdOid =:mbrIdOid and " +
					"e.registryNoOid = :secondParam and e.reasonCodeOid =:reasonCodeOid " +
					"and e.opType='E' and e.opStat in ('GR','ON') and e.isActive='A' ";
			outSP.put("SORGU_TIPI", "SICIL_NO");

			Query<?> query = session.createQuery(sql);
			query.setParameter("mbrIdOid", member.getObjid());
			query.setParameter("secondParam", null != investor ? investor.getObjid() : null);
			query.setParameter("reasonCodeOid", reason.getObjid());

			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.TM933_errorCode, ErrorConstants.TM933_errorCode);

			JointDeclarationEntry entry = new JointDeclarationEntry();
			entry.setOpType("E");
			entry.setOpStat("GR");
			entry.setIsActive("A");
			entry.setEntryDate(new MKKDateTime().getDateTime());
			entry.setFirstName(sp.getAsString("AD"));
			entry.setLastName(sp.getAsString("SOYAD"));
			entry.setMbrIdOid(member.getObjid());
			entry.setMsgIdOid(sp.getAsString("MESSAGE_OID"));
			entry.setReasonCodeOid(reason.getObjid());
			entry.setRecordStatus(KSPConstants.STATUS_ACTIVE);
			entry.setRegistryNoOid(null != investor ? investor.getObjid() : null);
			entry.setTckn(StringUtils.isEmpty(sp.getAsString("TCKN")) ? null : sp.get("TCKN").toBigDecimal());
			entry.setTitle(sp.getAsString("UNVAN"));
			entry.setVkn(sp.getAsString("VKN"));
			entry.setTransRegNo(sp.getAsString("SICILNO"));
			entry.setRegDate(new MKKDateTime().getDateTime());

			session.save(entry);
			session.flush();

			outSP.put("MEMBER_ID", member.getMbrId());
			outSP.put("TABLE", 0, "OBJID", entry.getObjid());
			outSP.put("TABLE", 0, "REASON_CODE_OID", entry.getReasonCodeOid());
			outSP.put("TABLE", 0, "TCKN", entry.getTckn());
			outSP.put("TABLE", 0, "VKN", entry.getVkn());
			outSP.put("TABLE", 0, "SICIL_NO", null != investor ? investor.getRegistryNo() + "" : "");
			outSP.put("TABLE", 0, "CHK", true);

			// hatasız kayıtlar için Bildirim yapılıyor.
			AccountUtil.makeNotification(ErrorConstants._0000_errorCode, "1", sp.getAsString("MESSAGE_OID"),
					AccountConstants.PURPOSE_TH136_CREATE, sp.getAsString("SENDER_REFERENCE"), sp.getAsString("SENDER_MEMBER"), sp, true);

		}
		catch (KSPException e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return outSP;
	}

}