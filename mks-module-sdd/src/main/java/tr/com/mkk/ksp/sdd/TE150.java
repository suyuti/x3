package tr.com.mkk.ksp.sdd;

import java.math.BigDecimal;
import java.util.List;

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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.core.model.InstructionCodeModel;
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.instruction.orm.Instruction;
import tr.com.mkk.ksp.sdd.internal.SddUtil;
import tr.com.mkk.ksp.sdd.orm.SecDefaultTransfer;

/**
 * TE150 TVS Temerrüt Sözleşme Borç Kapatma Giriş
 */
@Component(name = MksComponent.SDD)
public class TE150 {

	/**
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.BISTECH_TE150_PROCESS)
	public SP processOrder(SP spIn) throws KSPException {
		Session session = null;
		String processType = spIn.getAsString("PROCESS_TYPE");

		try {
			session = HibernateUtil.getSession();

			BigDecimal amount = spIn.get("AMOUNT").toBigDecimal();

			SP validSP = validate(spIn);

			if (processType.equals("NEW")) {

				SP isinsMicSP = SddUtil.getIsinsMicByIsinMic(spIn.getAsString("ISIN"), spIn.getAsString("MIC"));

				SecDefaultTransfer sdt = new SecDefaultTransfer();
				sdt.setAccountOid(validSP.getAsString("ACC_OID"));
				sdt.setAddDefCodeOid(new SecAdditionalDefModel().findByAddDefCode(spIn.getAsString("ADD_DEF_CODE")).getObjid());
				sdt.setAmount(spIn.get("AMOUNT").toBigDecimal());
				sdt.setIsinMicOid(isinsMicSP.getAsString("ISIN_MIC_OID"));
				sdt.setOpMemberOid(new MemberModel().findByMbrId(spIn.getAsString("KARSI_UYE")).getObjid());
				sdt.setOpStat(KSPConstants.OP_STAT_GIRIS);
				sdt.setTransferDate(new MKKDateTime(true).toDateString());
				sdt.setSubAccOid(SddUtil.getSubAccountFromCode(spIn.getAsString("ALT_HESAP")));

				Query<?> query = session.createQuery(
						"select sdt from SecDefaultTransfer sdt where sdt.accountOid = :accountOid and sdt.addDefCodeOid = :addDefCodeOid "
								+ " and sdt.isinMicOid = :isinMicOid and sdt.opMemberOid = :opMemberOid and sdt.opStat = :opStat and sdt.subAccOid=:subAccOid and trunc(transferDate) =:today ");

				query.setParameter("accountOid", sdt.getAccountOid());
				query.setParameter("addDefCodeOid", sdt.getAddDefCodeOid());
				query.setParameter("isinMicOid", sdt.getIsinMicOid());
				query.setParameter("opMemberOid", sdt.getOpMemberOid());
				query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
				query.setParameter("subAccOid", sdt.getSubAccOid());
				query.setParameter("today", new MKKDateTime(true).getTime());

				if (!query.list().isEmpty())
					throw new KSPException(ErrorConstants.T220_errorCode, "Aynı bilgilerle GR durumunda kayıt olmamalıdır.");

				String accOid = "";

				String subAccOid = SddUtil.getSubAccountFromCode(spIn.getAsString("ALT_HESAP"));

				accOid = SddUtil.getAccount(KSPConstants.TAKASBANK_CODE, spIn.getAsString("HESAP_NO")).getAsString("ACC_OID");

				SP spBalance = SddUtil.getBalance(accOid, subAccOid, sdt.getIsinMicOid(), sdt.getAddDefCodeOid());

				if (spBalance.get("BALANCE").toBigDecimal().compareTo(sdt.getAmount()) < 0)
					throw new KSPException(ErrorConstants.T221_errorCode,
							"Transfer adeti, MIC + ISIN + Ek tanım koduna ait Takasbank hesap bakiyesinden küçük yada eşit olmalıdır.");

				session.save(sdt);
				session.flush();

			}
			else if (processType.equals("CONFIRM")) {

				String talimatId = "";

				String hesapSinifi = spIn.getAsString("HESAP_SINIFI");

				SecDefaultTransfer sdt = session.get(SecDefaultTransfer.class, spIn.getAsString("OBJID"));

				String subAccOid = SddUtil.getSubAccountFromCode(spIn.getAsString("ALT_HESAP"));

				String serbSubAccOid = SddUtil.getSubAccountFromCode(KSPConstants.SERBEST);

				SP spBalance = SddUtil.getBalance(sdt.getAccountOid(), subAccOid, sdt.getIsinMicOid(), sdt.getAddDefCodeOid());

				if (spBalance.get("BALANCE").toBigDecimal().compareTo(sdt.getAmount()) < 0)
					throw new KSPException(ErrorConstants.T221_errorCode,
							"Transfer adeti, MIC + ISIN + Ek tanım koduna ait Takasbank hesap bakiyesinden küçük yada eşit olmalıdır.");

				if (!sdt.getOpStat().equals(KSPConstants.OP_STAT_GIRIS))
					throw new KSPException(ErrorConstants.T222_errorCode, "Onaylanacak /İptal edilecek kayıt giriş durumunda olmalıdır.");

				if (hesapSinifi.equals(KSPConstants.TBCCP_HESABI) || hesapSinifi.equals(KSPConstants.TBNCCP_HESABI) || hesapSinifi.equals(KSPConstants.AK_PORTFOY_HESABI)) {

					talimatId = SddUtil.getTalimatID();

					SddUtil.createInstruction(talimatId,
							1,
							new InstructionCodeModel().findByInstCode(KSPConstants.TBCCB_TALIMATI).getObjid(),
							validSP.getAsString("ADD_DEF_CODE_OID"),
							amount,
							new MKKDateTime(true).toDateString(),
							new MKKDateTime(false).toTimeString(),
							new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE).getObjid(),
							new MemberModel().findByMbrId(KSPConstants.TAKASBANK_CODE).getObjid(),
							validSP.getAsString("ACC_OID"),
							SddUtil.getAccount(KSPConstants.TAKASBANK_CODE, "TBTAH").getAsString("ACC_OID"),
							validSP.getAsString("ISIN_MIC_OID"),
							subAccOid,
							serbSubAccOid,
							spIn.get("MSG_SEQ_NO").toString(),
							spIn.getAsString("MESSAGE_OID"),
							new MKKDateTime(true).toDateString(), new MKKDateTime(true).toDateString(),
							new MKKDateTime(false).toTimeString(),
							KSPConstants.TALIMAT_ONCELIK_BES, KSPConstants.ANLIK,
							KSPConstants.INST_NOT_PIECED);

				}
				else if (hesapSinifi.equals(KSPConstants.TVSONBEHALF_HESABI) || hesapSinifi.equals(KSPConstants.TVSONBEHALF_NCCP_HESABI)) {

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
							SddUtil.getAccount(KSPConstants.TAKASBANK_CODE, "TBTAH").getAsString("ACC_OID"),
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
					query.setParameter("instCodeOid", hesapSinifi.equals(KSPConstants.TVSONBEHALF_HESABI) ? new InstructionCodeModel()
							.findByInstCode(KSPConstants.AK_TAKASBANK_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK).getObjid()
					        : new InstructionCodeModel()
									.findByInstCode(KSPConstants.AK_TAKASBANK_NCCP_TEMERRUT_HESABI_TAKASBANK_TEMERRUT_HAVUZU_ANLIK).getObjid());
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

			}
			else if (processType.equals("CANCEL")) {
				SecDefaultTransfer sdt = session.get(SecDefaultTransfer.class, spIn.getAsString("OBJID"));
				sdt.setOpStat("IP");
				session.update(sdt);
				session.flush();
			}

			SddUtil.makeNotification(spIn, ErrorConstants._0000_errorCode);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	public static SP validate(SP spin) throws KSPException {
		SP spOut = new SP();
		try {

			// OR40
			SP securitySP = new SP();
			securitySP.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_ISIN_MIC);
			securitySP.put("ISIN", spin.getAsString("ISIN"));
			securitySP.put("MIC", spin.getAsString("MIC"));
			securitySP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			securitySP.put("MSG_TYPE", KSPConstants.TEMERRUT);
			securitySP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			try {
				securitySP = ServiceExecuter.execute(securitySP);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR40_errorCode, "", new String[] { e.getCode(), e.getMessage() });
			}

			// OR42
			SP secAddDef = new SP();
			secAddDef.setServiceName(MksServiceEnum.SECURITIES_VALIDATE_SEC_ADDEF);
			secAddDef.put("ADD_DEF_CODE", spin.get("ADD_DEF_CODE"));
			secAddDef.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			secAddDef.put("MSG_TYPE", spin.getAsString("TYPE"));
			secAddDef.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			secAddDef.put("SENDER_RECEIVER", KSPConstants.SENDER);
			secAddDef.put("MBR_ID", spin.getAsString("SENDER_MEMBER"));
			secAddDef = ServiceExecuter.execute(secAddDef);

			// OR44
			SP memberSP = new SP();
			memberSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_MEMBER);
			memberSP.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
			memberSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			memberSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			memberSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			memberSP.put("SEND_OR_RECEIVE", "S");
			try {
				memberSP = ServiceExecuter.execute(memberSP);
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR44_errorCode, "OR44");
			}

			// OR46
			SP accSP = new SP();
			accSP.put("MEMBER_ID", spin.getAsString("SENDER_MEMBER"));
			accSP.put("ACC_NO", spin.getAsString("HESAP_NO"));
			accSP.put("USER_TYPE", spin.getAsString("SENDER_TYPE"));
			accSP.put("SEND_OR_RECEIVE", "S");
			accSP.put("MSG_TYPE", spin.getAsString("TYPE"));
			accSP.put("MSG_FUNCTION", spin.getAsString("PURPOSE"));
			accSP.setServiceName(MksServiceEnum.ACCOUNT_VALIDATE_ACCOUNT);
			try {
				accSP = ServiceExecuter.execute(accSP); // ACC_OID
			}
			catch (KSPException e) {
				throw new KSPException(ErrorConstants.OR46_errorCode, "", new String[] { e.getCode(), e.getMessage() });
			}

			spOut.put("ACC_OID", accSP.getAsString("ACC_OID"));
			spOut.put("ACC_NO", spin.getAsString("HESAP_NO"));
			spOut.put("MBR_ID", memberSP.getAsString("MBR_ID"));
			spOut.put("MBR_ID_OID", memberSP.getAsString("MBR_OID"));
			spOut.put("ADD_DEF_CODE", spin.get("ADD_DEF_CODE"));
			spOut.put("ADD_DEF_CODE_OID", secAddDef.getAsString("ADD_DEF_CODE_OID"));
			spOut.put("ISIN_MIC_OID", securitySP.getAsString("ISIN_MIC_OID"));

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return spOut;

	}
}