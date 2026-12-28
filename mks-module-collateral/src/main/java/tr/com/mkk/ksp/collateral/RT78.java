package tr.com.mkk.ksp.collateral;

import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.GIRIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.PL_TYPE_ALT_CIKIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.PL_TYPE_ART_CIKIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_CIKIS;
import static tr.com.mkk.ksp.collateral.internal.CollateralConstants.RT_GIRIS;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.collateral.internal.CollateralConstants;
import tr.com.mkk.ksp.collateral.internal.CollateralUtil;
import tr.com.mkk.ksp.collateral.orm.PlBalance;
import tr.com.mkk.ksp.collateral.orm.PlEntry;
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
public class RT78 implements  ErrorConstants {

	/**
	 * <b>Servis adi: </b>SERVICE_MKK_RT78_ALT_ART_REHIN_CIKIS <br>
	 * <b>Amac: </b>Alt Art Rehin çıkış işlemleri yapılır. <br>
	 * <b>Spec: </b>https://confluence.mkk.com.tr/display/MKS/RT76 <br>
	 * <b>Input:</b> <br>
	 * <b>Output:</b>
	 * 
	 * @param spIn girdi parametrelerini tutan SP nesnesi
	 * @return spOut cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.RT78_ALT_ART_REHIN_CIKIS)
	public SP process(SP spIn) throws KSPException {

		Session session = null;
		SP spOut = new SP();
		PlEntry pleGiris = null;
		PlEntry pleCikis = null;
		PlTransaction plTrans = null;
		Member mbr = null;
		String senderMember = "";

		try {
			session = HibernateUtil.getSession();
			PlTransaction plTransaction = session.get(PlTransaction.class, spIn.getAsString("PL_TRANSACTIONS_OID"));
			PlBalance plBalance = session.get(PlBalance.class, plTransaction.getPlBalanceOid());

			if (true == CollateralUtil.findRelatedPlTransaction(plTransaction)) {
				throw new KSPException(ErrorConstants.RT58_errorCode, "Aynı özelliklerde Giriş, Onay ve Kabul Giriş durumunda kayıt olmamalıdır.");
			}

			String altArtFlag = plBalance.getAltArtFlag();
			String plSdrSubAccNo = spIn.getAsString("PL_SDR_SUB_ACC_NO");
			String plAmount = spIn.getAsString("PL_AMOUNT");
			String plComment = spIn.getAsString("PL_COMMENT");
			String msgIdOid = spIn.getAsString("MESSAGE_OID");
			String orderRowNo = spIn.getAsString("ORDER_NO");

			if (altArtFlag.equals(CollateralConstants.ALT_FLAG)) {

				pleCikis = CollateralUtil.createNewPlEntry(msgIdOid, orderRowNo, new MKKDateTime(true).toDateString(), RT_CIKIS,
						plTransaction.getPlContractNo(), plTransaction.getPlReason(), plTransaction.getSdrMbrIdOid(),
						plTransaction.getSdrAccIdOid(), plTransaction.getSdrSubAccNoOid(), plTransaction.getRcvMbrIdOid(),
						plTransaction.getRcvAccIdOid(), plTransaction.getRcvSubAccNoOid(), plAmount, plBalance.getIsinsMicOid(),
						plBalance.getSecAdditionalDefOid(), GIRIS, plComment, plTransaction.getRcvAccIdOid(), PL_TYPE_ALT_CIKIS);

				pleGiris = CollateralUtil.createNewPlEntry(msgIdOid, orderRowNo, new MKKDateTime(true).toDateString(), RT_GIRIS,
						plTransaction.getRelatedPlContractNo(), plTransaction.getRelatedPlReason(), plTransaction.getPlOwnerMbrIdOid(),
						plTransaction.getPlOwnerAccIdOid(), plTransaction.getPlOwnerSubAccNoOid(), plTransaction.getSdrMbrIdOid(),
						plTransaction.getSdrAccIdOid(), plTransaction.getSdrSubAccNoOid(), plAmount, plBalance.getIsinsMicOid(),
						plBalance.getSecAdditionalDefOid(), GIRIS, plComment, plTransaction.getSdrAccIdOid(), PL_TYPE_ALT_CIKIS);

				plTrans = CollateralUtil.createNewPlTransaction(CollateralConstants.ALT_FLAG, msgIdOid, GIRIS,
						plTransaction.getPlBalanceOid(), plTransaction.getPlContractNo(), plTransaction.getPlOwnerAccIdOid(),
						plTransaction.getPlOwnerMbrIdOid(), plTransaction.getPlOwnerSubAccNoOid(), plTransaction.getPlReason(),
						RT_CIKIS, plTransaction.getRcvAccIdOid(), plTransaction.getRcvMbrIdOid(), plTransaction.getRcvSubAccNoOid(),
						plTransaction.getRelatedPlContractNo(), plTransaction.getRelatedPlReason(), plTransaction.getObjid(),
						plTransaction.getSdrAccIdOid(), plTransaction.getSdrMbrIdOid(), plTransaction.getSdrSubAccNoOid());

			}
			else if (altArtFlag.equals(CollateralConstants.ART_FLAG)) {

				pleCikis = CollateralUtil.createNewPlEntry(msgIdOid, orderRowNo, new MKKDateTime(true).toDateString(), RT_CIKIS,
						plTransaction.getPlContractNo(), plTransaction.getPlReason(), plTransaction.getPlOwnerMbrIdOid(),
						plTransaction.getPlOwnerAccIdOid(), plTransaction.getPlOwnerSubAccNoOid(), plTransaction.getSdrMbrIdOid(),
						plSdrSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) ? plTransaction.getSdrAccIdOid()
								: plTransaction.getPlOwnerAccIdOid(),
						plTransaction.getSdrSubAccNoOid(), plAmount, plBalance.getIsinsMicOid(), plBalance.getSecAdditionalDefOid(),
						GIRIS, plComment, plTransaction.getSdrAccIdOid(), PL_TYPE_ART_CIKIS);

				pleGiris = CollateralUtil.createNewPlEntry(msgIdOid, orderRowNo, new MKKDateTime(true).toDateString(), RT_GIRIS,
						plTransaction.getPlContractNo(), plTransaction.getPlReason(), plTransaction.getPlOwnerMbrIdOid(),
						plTransaction.getPlOwnerAccIdOid(),
						plTransaction.getPlOwnerSubAccNoOid(), plTransaction.getRcvMbrIdOid(),
						plSdrSubAccNo.equals(KSPConstants.REHIN_ALINAN_KIYMETLER) ? plTransaction.getRcvAccIdOid()
								: plTransaction.getPlOwnerAccIdOid(),
						plTransaction.getRcvSubAccNoOid(), plAmount, plBalance.getIsinsMicOid(),
						plBalance.getSecAdditionalDefOid(), GIRIS, plComment, plTransaction.getSdrAccIdOid(), PL_TYPE_ART_CIKIS);

				plTrans = CollateralUtil.createNewPlTransaction(CollateralConstants.ART_FLAG, msgIdOid, GIRIS,
						plTransaction.getPlBalanceOid(), plTransaction.getPlContractNo(), plTransaction.getPlOwnerAccIdOid(),
						plTransaction.getPlOwnerMbrIdOid(), plTransaction.getPlOwnerSubAccNoOid(), plTransaction.getPlReason(),
						RT_CIKIS, plTransaction.getRcvAccIdOid(), plTransaction.getRcvMbrIdOid(), plTransaction.getRcvSubAccNoOid(),
						plTransaction.getRelatedPlContractNo(), plTransaction.getRelatedPlReason(), plTransaction.getObjid(),
						plTransaction.getSdrAccIdOid(), plTransaction.getSdrMbrIdOid(), plTransaction.getSdrSubAccNoOid());
			}
			if (null != plTrans) {
				if (StringUtils.equals(plTrans.getAltArtFlag(), CollateralConstants.ALT_FLAG))
					mbr = session.get(Member.class, plTrans.getRcvMbrIdOid());
				else if (StringUtils.equals(plTrans.getAltArtFlag(), CollateralConstants.ART_FLAG))
					mbr = session.get(Member.class, plTrans.getSdrMbrIdOid());
			}
			if (null != mbr)
				senderMember = mbr.getMbrId();
			SP tempSp = new SP();
			tempSp.setServiceName(MksServiceEnum.ACCESS_CONTROL_ASK_FOR_PRIVILAGE);
			tempSp.put("USER_CODE", spIn.getAsString("SENDER"));
			tempSp.put("MBR_ID", senderMember);
			tempSp.put("MSG_TYPE", KSPConstants.REHIN_TEMINAT);
			tempSp.put("MSG_PURPOSE", CollateralConstants.PURPOSE_RT80_ALT_ART_REHIN_CIKIS_ONAY);
			tempSp = ServiceExecuter.execute(tempSp);
			if (!tempSp.isEmpty()) {
				tempSp = new SP();
				tempSp.setServiceName(MksServiceEnum.RT80_ALT_ART_REHIN_CIKIS_ONAY);
				tempSp.put("PL_ENTRY_OID", pleGiris.getObjid());
				tempSp.put("PL_ENTRY_CIKIS_OID", pleCikis.getObjid());
				tempSp.put("PL_TRANSACTIONS_OID", plTrans.getObjid());
				tempSp.put("ALT_ART_FLAG", altArtFlag);
				tempSp.put("PL_SDR_SUB_ACC_NO", plSdrSubAccNo);
				tempSp.put("SENDER", spIn.getAsString("SENDER"));
				tempSp.put("SENDER_MEMBER", spIn.getAsString("SENDER_MEMBER"));

				ServiceExecuter.execute(tempSp);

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