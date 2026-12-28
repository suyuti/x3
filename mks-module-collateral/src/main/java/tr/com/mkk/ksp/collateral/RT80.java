package tr.com.mkk.ksp.collateral;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.HibernateException;
import org.hibernate.LockMode;
import org.hibernate.LockOptions;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
import tr.com.mkk.ksp.collateral.orm.PlList;
import tr.com.mkk.ksp.collateral.orm.PlTransaction;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;

/**
 * Alt Art Rehin Çıkış Talebi Onay İşlemleri
 * 
 * @author scelik
 */
@Component(name = MksComponent.Collateral)
public class RT80 implements ErrorConstants {

	/**
	 * <b>Servis adi: </b>RT80_ALT_ART_REHIN_CIKIS_ONAY <br>
	 * <b>Amac: </b>Alt Art Rehin çıkış onay işlemleri yapılır. <br>
	 * <b>Spec: </b>https://confluence.mkk.com.tr/display/MKS/RT76 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_ONAY)
	public SP processOrder_APPROVE(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		Member mbr = null;
		String senderMember = "";

		try {
			session = HibernateUtil.getSession();
			PlEntry plEntry = session.get(PlEntry.class, spIn.getAsString("PL_ENTRY_OID"));
			PlTransaction plTransaction = session.get(PlTransaction.class, spIn.getAsString("PL_TRANSACTIONS_OID"));

			if (true == CollateralUtil.findRelatedPlTransaction(plTransaction)) {
				throw new KSPException(ErrorConstants.RT58_errorCode, "Aynı özelliklerde Giriş, Onay ve Kabul Giriş durumunda kayıt olmamalıdır.");
			}

			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plTransaction);
				session.refresh(plTransaction);

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}
			if (!StringUtils.equals(CollateralConstants.GIRIS, plTransaction.getOpStat()))
				throw new KSPException(M007_errorCode, "");
			if (!StringUtils.equals(CollateralConstants.GIRIS, plEntry.getOpStat()))
				throw new KSPException(M007_errorCode, "");

			PlEntry ple = CollateralUtil.getPlEntryByMsgIdOid(plEntry.getMsgIdOid(), plEntry.getObjid());
			ple.setOpStat(CollateralConstants.ONAY);
			plEntry.setOpStat(CollateralConstants.ONAY);
			plTransaction.setOpStat(CollateralConstants.ONAY);

			session.update(ple);
			session.update(plEntry);
			session.update(plTransaction);
			session.flush();

			mbr = session.get(Member.class, plTransaction.getPlOwnerMbrIdOid());
			senderMember = mbr.getMbrId();
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", spIn.getAsString("SENDER"));
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("ALT_ART_FLAG", spIn.getAsString("ALT_ART_FLAG"));
			tempSp.put("PL_SDR_SUB_ACC_NO", spIn.getAsString("PL_SDR_SUB_ACC_NO"));
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.PURPOSE_RT80_ALT_ART_REHIN_CIKIS_KABUL_GIRIS);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				spIn.setServiceName(MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_KABUL_GIRIS);

				ServiceExecuter.execute(spIn);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>RT80_ALT_ART_REHIN_CIKIS_KABUL_GIRIS <br>
	 * <b>Amac: </b>Alt Art Rehin çıkış işlemlerinde kabul giriş yapılır. <br>
	 * <b>Spec: </b>https://confluence.mkk.com.tr/display/MKS/RT76 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_KABUL_GIRIS)
	public SP processOrder_FIRST_CORRECTION(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		Member mbr = null;
		String senderMember = "";

		try {
			session = HibernateUtil.getSession();

			PlEntry plEntry = session.get(PlEntry.class, spIn.getAsString("PL_ENTRY_OID"));
			PlTransaction plTransaction = session.get(PlTransaction.class, spIn.getAsString("PL_TRANSACTIONS_OID"));

			if (true == CollateralUtil.findRelatedPlTransaction(plTransaction)) {
				throw new KSPException(ErrorConstants.RT58_errorCode, "Aynı özelliklerde Giriş, Onay ve Kabul Giriş durumunda kayıt olmamalıdır.");
			}

			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plTransaction);
				session.refresh(plTransaction);

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			PlEntry ple = CollateralUtil.getPlEntryByMsgIdOid(plEntry.getMsgIdOid(), plEntry.getObjid());
			ple.setOpStat(CollateralConstants.ILK_KABUL);
			plEntry.setOpStat(CollateralConstants.ILK_KABUL);
			plTransaction.setOpStat(CollateralConstants.ILK_KABUL);
			session.update(ple);
			session.update(plEntry);
			session.update(plTransaction);
			session.flush();

			mbr = session.get(Member.class, plTransaction.getPlOwnerMbrIdOid());
			senderMember = mbr.getMbrId();
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", spIn.getAsString("SENDER"));
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("ALT_ART_FLAG", spIn.getAsString("ALT_ART_FLAG"));
			tempSp.put("PL_SDR_SUB_ACC_NO", spIn.getAsString("PL_SDR_SUB_ACC_NO"));
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.PURPOSE_RT80_ALT_ART_REHIN_CIKIS_KABUL_ONAY);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				spIn.setServiceName(MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_KABUL_ONAY);

				ServiceExecuter.execute(spIn);

			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>RT80_ALT_ART_REHIN_CIKIS_KABUL_ONAY <br>
	 * <b>Amac: </b>Alt Art Rehin çıkış işlemlerinde kabul onay yapılır. <br>
	 * <b>Spec: </b>https://confluence.mkk.com.tr/display/MKS/RT76 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_KABUL_ONAY)
	public SP processOrder_FIRST_CORRECTION_APPROVE(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		PlList pll;
		PlBalance plb = null;

		try {
			session = HibernateUtil.getSession();
			String altArtFlag = spIn.getAsString("ALT_ART_FLAG");
			String plSdrSubAccNo = spIn.getAsString("PL_SDR_SUB_ACC_NO");
			String msgSeqNo = "";
			if (spIn.existsAndNotBlank("MSG_SEQ_NO"))
				msgSeqNo = spIn.getAsString("MSG_SEQ_NO");

			PlEntry plEntry = session.get(PlEntry.class, spIn.getAsString("PL_ENTRY_OID"));
			PlTransaction plTransaction = session.get(PlTransaction.class, spIn.getAsString("PL_TRANSACTIONS_OID"));

			if (true == CollateralUtil.findRelatedPlTransaction(plTransaction)) {
				throw new KSPException(ErrorConstants.RT58_errorCode, "Aynı özelliklerde Giriş, Onay ve Kabul Giriş durumunda kayıt olmamalıdır.");
			}

			if (StringUtils.equals(CollateralConstants.ALT_FLAG, altArtFlag)) {

				// Talimat oluşturulur.
				CollateralUtil.createPlInstruction(plEntry.getIsinsMicOid(), KSPConstants.LRCIK, plEntry.getSecAdditionalDefOid(),
						plEntry.getAmount(), plTransaction.getRcvMbrIdOid(), msgSeqNo, plTransaction.getRcvAccIdOid(),
						plTransaction.getRcvSubAccNoOid(), plTransaction.getSdrMbrIdOid(), plTransaction.getSdrAccIdOid(),
						plTransaction.getSdrSubAccNoOid(), new MKKDateTime(true).toDateString(), plTransaction.getMsgIdOid());

				// İlk pl_balance kaydının bakiyesi, alt rehin bakiyesi kadar
				// artıtılır.
				CollateralUtil.updatePlBalanceAmount(plEntry.getAmount(), CollateralConstants.C_FLAG, plTransaction.getPlOwnerMbrIdOid(),
						plTransaction.getPlOwnerAccIdOid(), plTransaction.getPlOwnerSubAccNoOid(), plTransaction.getSdrMbrIdOid(),
						plTransaction.getSdrAccIdOid(), plTransaction.getSdrSubAccNoOid(), plTransaction.getRelatedPlContractNo(),
						plTransaction.getRelatedPlReason(), plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

				// Alt Rehin kaydına ait pl_balance tablosundaki bakiye bilgisi
				// çıkış yapılan miktar kadar azaltılır.
				PlBalance plBalance = session.get(PlBalance.class, plTransaction.getPlBalanceOid());
				plBalance.setPlBalance(plBalance.getPlBalance().subtract(plEntry.getAmount()));
				session.update(plBalance);
				session.flush();

				PlEntry ple = CollateralUtil.getPlEntryByMsgIdOid(plEntry.getMsgIdOid(), plEntry.getObjid());
				ple.setOpStat(CollateralConstants.KABUL_ONAY);
				plEntry.setOpStat(CollateralConstants.KABUL_ONAY);
				plTransaction.setOpStat(CollateralConstants.KABUL_ONAY);
				session.update(ple);
				session.update(plEntry);
				session.update(plTransaction);
				session.flush();

			}
			else {

				if (plSdrSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER)) {

					CollateralUtil.createPlInstruction(plEntry.getIsinsMicOid(), KSPConstants.LRCIK, plEntry.getSecAdditionalDefOid(),
							plEntry.getAmount(), plTransaction.getSdrMbrIdOid(), msgSeqNo, plTransaction.getSdrAccIdOid(),
							plTransaction.getSdrSubAccNoOid(), plTransaction.getPlOwnerMbrIdOid(), plTransaction.getPlOwnerAccIdOid(),
							plTransaction.getPlOwnerSubAccNoOid(), new MKKDateTime(true).toDateString(), plTransaction.getMsgIdOid());

					CollateralUtil.createPlInstruction(plEntry.getIsinsMicOid(), KSPConstants.LRAKT, plEntry.getSecAdditionalDefOid(),
							plEntry.getAmount(), plTransaction.getPlOwnerMbrIdOid(), msgSeqNo, plTransaction.getPlOwnerAccIdOid(),
							plTransaction.getPlOwnerSubAccNoOid(), plTransaction.getRcvMbrIdOid(), plTransaction.getRcvAccIdOid(),
							plTransaction.getRcvSubAccNoOid(), new MKKDateTime(true).toDateString(), plTransaction.getMsgIdOid());
				}

				pll = CollateralUtil.getPlListByPlTransaction(plTransaction, CollateralConstants.ALT_FLAG);

				if (null == pll) {
					pll = CollateralUtil.createNewPlList(plTransaction.getPlContractNo(), plTransaction.getPlReason(), plTransaction.getRcvMbrIdOid(),
							plTransaction.getRcvAccIdOid(), plSdrSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) ? plTransaction.getRcvAccIdOid()
									: plTransaction.getPlOwnerAccIdOid(),
							plTransaction.getRcvSubAccNoOid(), plTransaction.getPlOwnerMbrIdOid(), plTransaction.getPlOwnerAccIdOid(),
							plTransaction.getPlOwnerSubAccNoOid());
				}

				plb = CollateralUtil.investorAccountListExist(pll.getObjid(), plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

				if (null != plb) {
					plb.setPlBalance(plb.getPlBalance().add(plEntry.getAmount()));
					session.update(plb);
					session.flush();
				}
				else {
					CollateralUtil.createNewPlBalance(pll.getObjid(), plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid(), plEntry.getAmount(),
							new MKKDateTime(true).toDateString(), "");
				}

				CollateralUtil.updatePlBalanceAmount(plEntry.getAmount(), CollateralConstants.G_FLAG, plTransaction.getPlOwnerMbrIdOid(),
						plTransaction.getPlOwnerAccIdOid(), plTransaction.getPlOwnerSubAccNoOid(), plTransaction.getSdrMbrIdOid(),
						plTransaction.getSdrAccIdOid(),
						plTransaction.getSdrSubAccNoOid(), plTransaction.getPlContractNo(), plTransaction.getPlReason(), plEntry.getIsinsMicOid(),
						plEntry.getSecAdditionalDefOid());

				PlEntry ple = CollateralUtil.getPlEntryByMsgIdOid(plEntry.getMsgIdOid(), plEntry.getObjid());
				ple.setOpStat(CollateralConstants.KABUL_ONAY);
				plEntry.setOpStat(CollateralConstants.KABUL_ONAY);
				plTransaction.setOpStat(CollateralConstants.KABUL_ONAY);
				session.update(plEntry);
				session.update(plTransaction);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return spOut;
	}
}