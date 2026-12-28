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
import tr.com.mkk.ksp.common.orm.SubAccount;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.member.orm.Member;
import tr.com.mkk.logger.MkkLevel;
import tr.com.mkk.logger.MkkLogger;

/**
 * @author aaytar
 */
@Component(name = MksComponent.Collateral)
public final class RT76 implements ErrorConstants {
	/**
	 * <b>Servis adi: </b>RT76_ALT_ART_REHIN_ONAY
	 * 
	 * @param inSp ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT76_ALT_ART_REHIN_ONAY)
	public SP processApproveEntry(SP inSp) throws KSPException {
		Session session = null;
		String senderMember = "";
		Member mbr = null;
		try {
			session = HibernateUtil.getSession();
			PlTransaction plTrans = session.get(PlTransaction.class, inSp.getAsString("PL_TRANSACTIONS_OID"));
			PlEntry plEntry = session.get(PlEntry.class, inSp.getAsString("PL_ENTRY_OID"));
			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plTrans);
				session.refresh(plTrans);

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}
			if (!StringUtils.equals(CollateralConstants.GIRIS, plTrans.getOpStat()))
				throw new KSPException(M007_errorCode, "");

			if (!StringUtils.equals(CollateralConstants.GIRIS, plEntry.getOpStat()))
				throw new KSPException(M007_errorCode, "");

			plTrans.setOpStat(CollateralConstants.ONAY);
			plEntry.setOpStat(CollateralConstants.ONAY);
			PlEntry ple = CollateralUtil.getPlEntryByMsgIdOid(plEntry.getMsgIdOid(), plEntry.getObjid());
			ple.setOpStat(CollateralConstants.ONAY);
			session.update(plTrans);
			session.update(plEntry);
			session.update(ple);
			session.flush();

			if (StringUtils.equals(plTrans.getAltArtFlag(), CollateralConstants.ALT_FLAG))
				mbr = session.get(Member.class, plTrans.getPlOwnerMbrIdOid());
			else if (StringUtils.equals(plTrans.getAltArtFlag(), CollateralConstants.ART_FLAG))
				mbr = session.get(Member.class, plTrans.getSdrMbrIdOid());
			if (mbr != null)
				senderMember = mbr.getMbrId();

			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", inSp.getAsString("SENDER"));
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.PURPOSE_RT76_ALT_ART_REHIN_KABUL_GIRIS);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				inSp.setServiceName(MksServiceEnum.RT76_ALT_ART_REHIN_KABUL_GIRIS);
				try {
					ServiceExecuter.execute(inSp);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.INFO, "ON durumundaki kayit onaylanirken hata almistir");
				}
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>RT76_ALT_ART_REHIN_KABUL_GIRIS
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT76_ALT_ART_REHIN_KABUL_GIRIS)
	public SP processFirstAccept(SP inSp) throws KSPException {
		Session session = null;
		String senderMember = "";
		Member mbr = null;
		try {
			session = HibernateUtil.getSession();
			PlTransaction plTrans = session.get(PlTransaction.class, inSp.getAsString("PL_TRANSACTIONS_OID"));
			PlEntry plEntry = session.get(PlEntry.class, inSp.getAsString("PL_ENTRY_OID"));
			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plTrans);
				session.refresh(plTrans);

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (!StringUtils.equals(CollateralConstants.ONAY, plTrans.getOpStat()))
				throw new KSPException(M034_errorCode, "");

			if (!StringUtils.equals(CollateralConstants.ONAY, plEntry.getOpStat()))
				throw new KSPException(M034_errorCode, "");

			plTrans.setOpStat(CollateralConstants.ILK_KABUL);
			plEntry.setOpStat(CollateralConstants.ILK_KABUL);
			PlEntry ple = CollateralUtil.getPlEntryByMsgIdOid(plEntry.getMsgIdOid(), plEntry.getObjid());
			ple.setOpStat(CollateralConstants.ILK_KABUL);
			session.update(plTrans);
			session.update(plEntry);
			session.update(ple);
			session.flush();
			if (StringUtils.equals(plTrans.getAltArtFlag(), CollateralConstants.ALT_FLAG))
				mbr = session.get(Member.class, plTrans.getPlOwnerMbrIdOid());
			else if (StringUtils.equals(plTrans.getAltArtFlag(), CollateralConstants.ART_FLAG))
				mbr = session.get(Member.class, plTrans.getSdrMbrIdOid());
			if (mbr != null)
				senderMember = mbr.getMbrId();
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", inSp.getAsString("SENDER"));
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.PURPOSE_RT76_ALT_ART_REHIN_KABUL_ONAY);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				inSp.setServiceName(MksServiceEnum.RT76_ALT_ART_REHIN_KABUL_ONAY);
				try {
					ServiceExecuter.execute(inSp);
				}
				catch (KSPException e) {
					MkkLogger.log(MkkLevel.INFO, "KG durumundaki kayit onaylanirken hata almistir");
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>RT76_ALT_ART_REHIN_KABUL_ONAY
	 * 
	 * @param inSp
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT76_ALT_ART_REHIN_KABUL_ONAY)
	public SP processApproveFirstAccept(SP inSp) throws KSPException {
		Session session = null;
		PlList pll = null;
		PlBalance plb = null;
		try {
			session = HibernateUtil.getSession();
			String altArtFlag = inSp.getAsString("ALT_ART_FLAG");
			PlTransaction plTrans = session.get(PlTransaction.class, inSp.getAsString("PL_TRANSACTIONS_OID"));
			PlEntry plEntry = session.get(PlEntry.class, inSp.getAsString("PL_ENTRY_OID"));
			try {

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plTrans);
				session.refresh(plTrans);

				session.buildLockRequest(LockOptions.UPGRADE).setLockMode(LockMode.UPGRADE_NOWAIT).lock(plEntry);
				session.refresh(plEntry);

			}
			catch (HibernateException e) {
				throw new KSPException(ErrorConstants.M080_errorCode, "Emrin durumu başka bir kullanıcı tarafından değiştirildi.");
			}

			if (!StringUtils.equals(CollateralConstants.ILK_KABUL, plTrans.getOpStat()))
				throw new KSPException(M030_errorCode, "");

			if (!StringUtils.equals(CollateralConstants.ILK_KABUL, plEntry.getOpStat()))
				throw new KSPException(M030_errorCode, "");

			plTrans.setOpStat(CollateralConstants.KABUL_ONAY);
			plEntry.setOpStat(CollateralConstants.KABUL_ONAY);
			PlEntry ple = CollateralUtil.getPlEntryByMsgIdOid(plEntry.getMsgIdOid(), plEntry.getObjid());
			ple.setOpStat(CollateralConstants.KABUL_ONAY);
			session.update(plTrans);
			session.update(plEntry);
			session.update(ple);
			if (StringUtils.equals(CollateralConstants.ALT_FLAG, altArtFlag))
				CollateralUtil.createPlInstruction(plEntry.getIsinsMicOid(), KSPConstants.LRAKT,
						plEntry.getSecAdditionalDefOid(), plEntry.getAmount(), plTrans.getSdrMbrIdOid(), inSp.getAsString("MSG_SEQ_NO"),
						plTrans.getSdrAccIdOid(), plTrans.getSdrSubAccNoOid(), plTrans.getRcvMbrIdOid(),
						plTrans.getRcvAccIdOid(), plTrans.getRcvSubAccNoOid(), plEntry.getValorDate(), inSp.getAsString("MESSAGE_OID"));

			CollateralUtil.updatePlBalanceAmount(plEntry.getAmount(), CollateralConstants.G_FLAG,
					plTrans.getPlOwnerMbrIdOid(), plTrans.getPlOwnerAccIdOid(), plTrans.getPlOwnerSubAccNoOid(),
					plTrans.getSdrMbrIdOid(), plTrans.getSdrAccIdOid(), plTrans.getSdrSubAccNoOid(),
					plTrans.getRelatedPlContractNo(), plTrans.getRelatedPlReason(), plEntry.getIsinsMicOid(),
					plEntry.getSecAdditionalDefOid());

			pll = CollateralUtil.getPlListByPlTransaction(plTrans, altArtFlag);
			if (null == pll) {
				SubAccount subAcc = session.get(SubAccount.class, plTrans.getSdrSubAccNoOid());
				String plRcvAccIdOid = "";
				if (StringUtils.equals(CollateralConstants.ALT_FLAG, altArtFlag)) {
					if (StringUtils.equals(KSPConstants.REHIN_ALINAN_KIYMETLER, subAcc.getSubAccCode()))
						plRcvAccIdOid = plTrans.getRcvAccIdOid();
					else if (StringUtils.equals(KSPConstants.REHIN_VERILEN_KIYMETLER, subAcc.getSubAccCode()))
						plRcvAccIdOid = plTrans.getPlOwnerAccIdOid();
					pll = CollateralUtil.createNewPlList(plTrans.getPlContractNo(), plTrans.getPlReason(), plTrans.getRcvMbrIdOid(),
							plTrans.getRcvAccIdOid(), plRcvAccIdOid, plTrans.getRcvSubAccNoOid(), plTrans.getPlOwnerMbrIdOid(),
							plTrans.getPlOwnerAccIdOid(), plTrans.getPlOwnerSubAccNoOid());
				}
				else if (StringUtils.equals(CollateralConstants.ART_FLAG, altArtFlag)) {
					if (StringUtils.equals(KSPConstants.REHIN_ALINAN_KIYMETLER, subAcc.getSubAccCode()))
						plRcvAccIdOid = plTrans.getSdrAccIdOid();
					else if (StringUtils.equals(KSPConstants.REHIN_VERILEN_KIYMETLER, subAcc.getSubAccCode()))
						plRcvAccIdOid = plTrans.getPlOwnerAccIdOid();
					pll = CollateralUtil.createNewPlList(plTrans.getPlContractNo(), plTrans.getPlReason(), plTrans.getSdrMbrIdOid(),
							plTrans.getSdrAccIdOid(), plRcvAccIdOid, plTrans.getSdrSubAccNoOid(), plTrans.getPlOwnerMbrIdOid(),
							plTrans.getPlOwnerAccIdOid(), plTrans.getPlOwnerSubAccNoOid());
				}
			}

			if (null != pll)
				plb = CollateralUtil.investorAccountListExist(pll.getObjid(), plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid());

			if (null != plb) {
				plb.setPlBalance(plb.getPlBalance().add(plEntry.getAmount()));
				plb.setAltArtFlag(altArtFlag);
				session.update(plb);
				session.flush();
			}
			else {
				plb = CollateralUtil.createNewPlBalance(pll.getObjid(), plEntry.getIsinsMicOid(), plEntry.getSecAdditionalDefOid(),
						plEntry.getAmount(), new MKKDateTime(true).toDateString(), altArtFlag);
			}
			plTrans.setPlBalanceOid(plb.getObjid());
			session.update(plTrans);
			session.flush();
			CollateralUtil.updateRelatedPlTransaction(plTrans);

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}