package tr.com.mkk.ksp.sdd;

import java.math.BigDecimal;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.query.Query;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.sdd.internal.SddConstants;
import tr.com.mkk.ksp.sdd.internal.SddUtil;
import tr.com.mkk.ksp.sdd.orm.SecDefaultOsbaTransfer;

@Component(name = MksComponent.SDD)
public class TE156 {

	@MksService(serviceName = MksServiceEnum.BISTECH_TE156_OSBA_APPROVE_PROCESS)
	public SP processApprove(SP spIn) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();

			SP validSP = SddUtil.validate(spIn);

			String talimatId = "";

			String hesapSinifi = spIn.getAsString("HESAP_SINIFI");

			SecDefaultOsbaTransfer sdt = session.get(SecDefaultOsbaTransfer.class, spIn.getAsString("OBJID"));

			String subAccOid = SddUtil.getSubAccountFromCode(spIn.getAsString("ALT_HESAP"));

			String serbSubAccOid = SddUtil.getSubAccountFromCode(KSPConstants.SERBEST);

			SP spBalance = SddUtil.getBalance(sdt.getAccountOid(), subAccOid, sdt.getIsinMicOid(), sdt.getAddDefCodeOid());

			if (spBalance.get("BALANCE").toBigDecimal().compareTo(sdt.getAmount()) < 0)
				throw new KSPException(ErrorConstants.T221_errorCode,
						"Transfer adeti, MIC + ISIN + Ek tanım koduna ait Takasbank hesap bakiyesinden küçük yada eşit olmalıdır.");

			if (!sdt.getOpStat().equals(KSPConstants.OP_STAT_GIRIS))
				throw new KSPException(ErrorConstants.T222_errorCode, "Onaylanacak /İptal edilecek kayıt giriş durumunda olmalıdır.");

			else if (hesapSinifi.equals(KSPConstants.OSBA_CCP_TEMERRÜT_HESABI) || hesapSinifi.equals(KSPConstants.OSBA_NCCP_TEMERRÜT_HESABI)
					|| hesapSinifi.equals(KSPConstants.PAY_REPO_TEMERRÜT_HESABI)) {

				talimatId = SddUtil.getTalimatID();

				SddUtil.createInstruction(talimatId,
						1,
						new InstructionCodeModel().findByInstCode(KSPConstants.TBTOB_TALIMATI).getObjid(),
						validSP.getAsString("ADD_DEF_CODE_OID"),
						amount,
						new MKKDateTime(true).toDateString(),
						new MKKDateTime(false).toTimeString(),
						new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE).getObjid(),
						new MemberModel().findByMbrId(spIn.getAsString("KARSI_UYE")).getObjid(),
						SddUtil.getAccount(KSPConstants.TAKASBANK_CODE, spIn.getAsString("HESAP_NO")).getAsString("ACC_OID"),
						SddUtil.getAccount(spIn.getAsString("KARSI_UYE"), "AKTEMHES").getAsString("ACC_OID"),
						validSP.getAsString("ISIN_MIC_OID"),
						subAccOid,
						subAccOid,
						spIn.get("MSG_SEQ_NO").toString(),
						spIn.getAsString("MESSAGE_OID"),
						new MKKDateTime(true).toDateString(), new MKKDateTime(true).toDateString(),
						new MKKDateTime(false).toTimeString(),
						KSPConstants.TALIMAT_ONCELIK_BES, KSPConstants.ANLIK,
						KSPConstants.INST_NOT_PIECED);

				talimatId = SddUtil.getTalimatID();

				SddUtil.createInstruction(talimatId,
						1,
						new InstructionCodeModel().findByInstCode(KSPConstants.TBFOB_TALIMATI).getObjid(),
						validSP.getAsString("ADD_DEF_CODE_OID"),
						amount,
						new MKKDateTime(true).toDateString(),
						new MKKDateTime(false).toTimeString(),
						new MemberModel().findByMbrId(spIn.getAsString("KARSI_UYE")).getObjid(),
						new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE).getObjid(),
						SddUtil.getAccount(spIn.getAsString("KARSI_UYE"), "AKTEMHES").getAsString("ACC_OID"),
						SddUtil.getAccount(KSPConstants.TAKASBANK_CODE, StringUtils.equals(hesapSinifi, KSPConstants.OSBA_CCP_TEMERRÜT_HESABI) ? SddConstants.OTH_HESABI
								: StringUtils.equals(hesapSinifi, KSPConstants.PAY_REPO_TEMERRÜT_HESABI) ? SddConstants.TRTAH_HESABI : SddConstants.OTHNC_HESABI)
								.getAsString("ACC_OID"),
						validSP.getAsString("ISIN_MIC_OID"),
						subAccOid,
						serbSubAccOid,
						spIn.get("MSG_SEQ_NO").toString(),
						spIn.getAsString("MESSAGE_OID"),
						new MKKDateTime(true).toDateString(), new MKKDateTime(true).toDateString(),
						new MKKDateTime(false).toTimeString(),
						KSPConstants.TALIMAT_ONCELIK_BES, KSPConstants.ANLIK,
						KSPConstants.INST_NOT_PIECED);

				Query<?> query = session.createQuery("select i from Instruction i where i.isinsMicOid = :isinsMicOid and "
						+ " i.memberByFromMbrIdOid = :opMbrOid and i.instCodeOid = :instCodeOid and i.instStat in ('BB','BH','BK') and i.vlEndDate =:today ");

				query.setParameter("isinsMicOid", validSP.getAsString("ISIN_MIC_OID"));
				query.setParameter("opMbrOid", new MemberModel().findByMbrId(spIn.getAsString("KARSI_UYE")).getObjid());
				query.setParameter("instCodeOid", new InstructionCodeModel()
						.findByInstCode(KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_REPO_HAVUZU_ANLIK).getObjid());
				query.setParameter("today", new MKKDateTime(true).getTime());

				List<?> list = query.list();

				if (!list.isEmpty()) {
					Instruction instruction = (Instruction) list.get(0);
					if (instruction.getRemainder().compareTo(amount) > 0) {
						Instruction newInstruction = (Instruction) instruction.clone();
						newInstruction.setRemainder(instruction.getRemainder().subtract(amount));
						newInstruction.setAmount(instruction.getRemainder().subtract(amount));
						newInstruction.setTransactions(null);
						newInstruction.setInstId(Long.parseLong(SddUtil.getTalimatID()));
						session.save(newInstruction);

						instruction.setInstStatWithLog(spIn.getAsString("MESSAGE_OID"), KSPConstants.KALAN_IPTAL);
						session.update(instruction);
						session.flush();
					}
					else {
						instruction.setInstStatWithLog(spIn.getAsString("MESSAGE_OID"), KSPConstants.TUMU_IPTAL);
						session.update(instruction);
						session.flush();
					}
				}
			}
			sdt.setOpStat("ON");
			sdt.setInstId(talimatId);
			session.update(sdt);
			session.flush();

			SddUtil.makeNotification(spIn, ErrorConstants._0000_errorCode);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	@MksService(serviceName = MksServiceEnum.BISTECH_TE156_OSBA_CANCEL_PROCESS)
	public SP processCancel(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			SecDefaultOsbaTransfer sdt = session.get(SecDefaultOsbaTransfer.class, spIn.getAsString("OBJID"));
			if (!sdt.getOpStat().equals(KSPConstants.OP_STAT_GIRIS))
				throw new KSPException(ErrorConstants.T222_errorCode, "Onaylanacak /İptal edilecek kayıt giriş durumunda olmalıdır.");
			sdt.setOpStat(KSPConstants.OP_STAT_IPTAL);
			session.update(sdt);
			session.flush();

			SddUtil.makeNotification(spIn, ErrorConstants._0000_errorCode);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

}