package tr.com.mkk.ksp.sdd;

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
import tr.com.mkk.ksp.core.model.MemberModel;
import tr.com.mkk.ksp.core.model.SecAdditionalDefModel;
import tr.com.mkk.ksp.sdd.internal.SddUtil;
import tr.com.mkk.ksp.sdd.orm.SecDefaultOsbaTransfer;

@Component(name = MksComponent.SDD)
public class TE154 {

	@MksService(serviceName = MksServiceEnum.BISTECH_TE154_OSBA_ENTRY_PROCESS)
	public SP processEntry(SP spIn) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();

			SP validSP = SddUtil.validate(spIn);

			SP isinsMicSP = SddUtil.getIsinsMicByIsinMic(spIn.getAsString("ISIN"), spIn.getAsString("MIC"));

			SecDefaultOsbaTransfer sdt = new SecDefaultOsbaTransfer();
			sdt.setAccountOid(validSP.getAsString("ACC_OID"));
			sdt.setAddDefCodeOid(new SecAdditionalDefModel().findByAddDefCode(spIn.getAsString("ADD_DEF_CODE")).getObjid());
			sdt.setAmount(spIn.get("AMOUNT").toBigDecimal());
			sdt.setIsinMicOid(isinsMicSP.getAsString("ISIN_MIC_OID"));
			sdt.setOpMemberOid(new MemberModel().findByMbrId(spIn.getAsString("KARSI_UYE")).getObjid());
			sdt.setOpStat(KSPConstants.OP_STAT_GIRIS);
			sdt.setTransferDate(new MKKDateTime(true).toDateString());
			sdt.setSubAccOid(SddUtil.getSubAccountFromCode(spIn.getAsString("ALT_HESAP")));

			Query<?> query = session.createQuery(
					"select sdt from SecDefaultOsbaTransfer sdt where sdt.accountOid = :accountOid and sdt.addDefCodeOid = :addDefCodeOid "
							+ " and sdt.isinMicOid = :isinMicOid and sdt.opMemberOid = :opMemberOid and sdt.opStat = :opStat "
							+ "and sdt.subAccOid=:subAccOid and trunc(transferDate) =:today ");

			query.setParameter("accountOid", sdt.getAccountOid());
			query.setParameter("addDefCodeOid", sdt.getAddDefCodeOid());
			query.setParameter("isinMicOid", sdt.getIsinMicOid());
			query.setParameter("opMemberOid", sdt.getOpMemberOid());
			query.setParameter("opStat", KSPConstants.OP_STAT_GIRIS);
			query.setParameter("subAccOid", sdt.getSubAccOid());
			query.setParameter("today", new MKKDateTime(true).getTime());

			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.T220_errorCode, "Aynı bilgilerle GR durumunda kayıt olmamalıdır.");

			String subAccOid = SddUtil.getSubAccountFromCode(spIn.getAsString("ALT_HESAP"));

			String accOid = SddUtil.getAccount(KSPConstants.TAKASBANK_CODE, spIn.getAsString("HESAP_NO")).getAsString("ACC_OID");

			SP spBalance = SddUtil.getBalance(accOid, subAccOid, sdt.getIsinMicOid(), sdt.getAddDefCodeOid());

			if (spBalance.get("BALANCE").toBigDecimal().compareTo(sdt.getAmount()) < 0)
				throw new KSPException(ErrorConstants.T221_errorCode,
						"Transfer adeti, MIC + ISIN + Ek tanım koduna ait Takasbank hesap bakiyesinden küçük yada eşit olmalıdır.");

			session.save(sdt);
			session.flush();

			SddUtil.makeNotification(spIn, ErrorConstants._0000_errorCode);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}
}