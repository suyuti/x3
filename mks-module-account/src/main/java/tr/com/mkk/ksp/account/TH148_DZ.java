package tr.com.mkk.ksp.account;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.account.internal.AccountUtil;
import tr.com.mkk.ksp.account.mernis.MaliyeUtil;
import tr.com.mkk.ksp.account.mernis.MernisUtil;
import tr.com.mkk.ksp.account.mernis.TaxIdentityInfo;
import tr.com.mkk.ksp.account.orm.Investor;
import tr.com.mkk.ksp.account.orm.TempInvWithoutAccount;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;

@Component(name = MksComponent.Account)
public class TH148_DZ implements KSPConstants, ErrorConstants {
	/**
	 * ACCOUNT_APPROVE_TAXNO_WO_ACC
	 * 
	 * @param spIn
	 * @return
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_APPROVE_TAXNO_WO_ACC)
	public SP processApprove(SP spIn) throws KSPException {
		Session session = null;
		TaxIdentityInfo maliye = null;
		try {
			session = HibernateUtil.getSession();
			String tempInvWoAccOid = spIn.get("TEMP_INV_WO_ACC_OID").toString();
			boolean opTypeTH22 = "TH22".equals(spIn.getAsString("OP_TYPE"));

			TempInvWithoutAccount tempInvWoAcc = AccountUtil.getTempInvWithoutAccountByOid(tempInvWoAccOid);
			if (opTypeTH22) {
				maliye = MaliyeUtil.maliyeQueryDP(tempInvWoAcc.getTaxNo());

				if (StringUtils.isNotBlank(maliye.getErrDesc())) {
					throw new KSPException(Y065_errorCode, "MALIYE tablosunda böyle bir kayıt yoktur.");
				}

				if (!tempInvWoAcc.getMaliyeStat().equals(MALIYE_RED)) {
					throw new KSPException(TM102_errorCode,
							"Alınan mesajda “Vergi Kimlik No”ile belirtilmiş daha önceden ONAY BEKLEYEN KİMLİK listesine kaydedilmiş, mesajdaki Hesap Numarası ile ilişkilendirilmiş, Kimliğin Maliye Statusu “MR – Maliye Red” olmalıdır.");
				}

			}
			else {
				if (!tempInvWoAcc.getMaliyeStat().equals(MALIYE_SORULACAK)) {
					throw new KSPException(TM835_errorCode,
							"Alınan mesajda “Vergi Kimlik No”ile belirtilmiş daha önceden ONAY BEKLEYEN KİMLİK listesine kaydedilmiş, mesajdaki Hesap Numarası ile ilişkilendirilmiş, Kimliğin Maliye Statusu “MR – Maliye Red” olmalıdır.");
				}
			}

			Investor investor = AccountUtil.getInvestorByTaxNo(tempInvWoAcc.getTaxNo(), "");
			if (investor != null) {
				throw new KSPException(Y155_errorCode, "Vergi Kimlik No INVESTORS Listesinde bulunmamalıdır.");
			}

			tempInvWoAcc.setMaliyeStat(MALIYE_KABUL);
			session.update(tempInvWoAcc);

			if (tempInvWoAcc.getInvStat().equals(MERNIS_KABUL) || tempInvWoAcc.getInvStat().equals(MERNIS_SORULACAK)) {
				tempInvWoAcc.setOpStat(ESLESME_ONAY);
			}
			else {
				tempInvWoAcc.setOpStat(ESLESME_DUZELTILECEK);
			}

			session.update(tempInvWoAcc);
			session.flush();
			if (null == maliye)
				throw new KSPException(Y065_errorCode, "MALIYE tablosunda böyle bir kayıt yoktur.");

			if (tempInvWoAcc.getInvStat().equals(MERNIS_KABUL)) {
				try {
					TH154.createInvestor(tempInvWoAcc);

					MaliyeUtil.insertMaliye(maliye);
				}
				catch (KSPException e) {
					tempInvWoAcc.setInvStat(MERNIS_RED);
					tempInvWoAcc.setMaliyeStat(MALIYE_RED);
					tempInvWoAcc.setMernisStatReason(MernisUtil.getExceptionAsString(e));
					session.update(tempInvWoAcc);
					AccountUtil.makeStateChangeNotification(tempInvWoAcc);
					tempInvWoAcc.setOpStat(ESLESME_DUZELTILECEK);
					session.update(tempInvWoAcc);
					session.flush();
				}
			}

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>ACCOUNT_CANCEL_TAXNO_WO_ACC <br>
	 * <b>Amac: </b>Vergi kimlik no iptal işlemi. <br>
	 * <b>Spect: </b>- <br>
	 * <b>Input: </b>MEMBER_ID, TEMP_INV_OID, ACC_NO <br>
	 * <b>Output:</b>
	 * <ul>
	 * <li>
	 * </ul>
	 * 
	 * @param spBag girdi parametrelerini tutan SP nesnesi
	 * @return Cikti parametrelerini tutan SP nesnesi
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.ACCOUNT_CANCEL_TAXNO_WO_ACC)
	public SP processCancel(SP spIn) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String tempInvwoAccOid = spIn.get("TEMP_INV_WO_ACC_OID").toString();

			TempInvWithoutAccount tempInvWoAcc = AccountUtil.getTempInvWithoutAccountByOid(tempInvwoAccOid);
			tempInvWoAcc.setMaliyeStat(MALIYE_RED);
			session.update(tempInvWoAcc);
			AccountUtil.makeStateChangeNotification(tempInvWoAcc);
			tempInvWoAcc.setOpStat(ESLESME_DUZELTILECEK);
			session.update(tempInvWoAcc);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		finally {

		}
		return new SP();
	}
}