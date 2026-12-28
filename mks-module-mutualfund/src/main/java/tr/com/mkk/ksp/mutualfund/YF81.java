package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParamEntry;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams;

/**
 * @author merden
 */
@Component(name = MksComponent.MutualFund)
public class YF81 {

	/**
	 * <b>Servis adi: </b>YF81_CONFIRM_MUT_FUND <br>
	 * <b>Amac: </b>Onay servisi <br>
	 * <b>Spec: </b>YF81
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25428633 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YF81_CONFIRM_MUT_FUND)
	public SP confirmMutFund(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			if (!spin.existsKey(MutualFundConstants.LBL_ORDER_INDEX)
					|| spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX).trim().equals(MutualFundConstants.BLANK)) {
				spin.put(MutualFundConstants.LBL_ORDER_INDEX, 1);
			}

			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER),
					KSPConstants.YATIRIM_FONU, spin.getAsString("PURPOSE"));
			if (authBag.isEmpty()) 
				throw new KSPException(ErrorConstants.MY04_errorCode);
						
			for (int i = 0; i < spin.getSize(MutualFundConstants.LBL_MEMBERS_LC); i++) {

				String objid = spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_OBJID).toString();
				MfundMbrParamEntry mmpe = session.get(MfundMbrParamEntry.class, objid);

				String memberId = MutualFundConstants.BLANK;
				if (spin.existsAndNotEmpty(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC))
					memberId = spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC).toString();
				
				SP tmpSP = MutualFundUtil.getMemberById(memberId);
				String mbrIdOid = tmpSP.get(MutualFundConstants.LBL_MBR_OID).toString();
				if (mbrIdOid.equals(MutualFundConstants.BLANK))
					throw new KSPException(ErrorConstants.U001_errorCode);
				
				if (spin.getAsString(PARAM_KEY_OP_STAT).equals(MutualFundConstants.OP_KABUL_GIRIS)) {
					if (!StringUtils.equals(mmpe.getOpStat(), MutualFundConstants.OP_KABUL_GIRIS))
						throw new KSPException(ErrorConstants.VK08_errorCode);
					
					if (MutualFundUtil.isMfundMbrParamsListNotEmpty(mmpe.getIsinMicOid(), mmpe.getMbrIdOid(), MutualFundConstants.OP_KABUL_ONAY))
						throw new KSPException(ErrorConstants.YF74_errorCode);

					MfundMbrParams mParam = mmpe.getMfundParam();
					MutualFundUtil.create(mmpe.getIsinMicOid(), mmpe.getDaysForNotification(), mmpe.getMbrIdOid(), mmpe.getLatestNotTime(),
							spin.getAsString(PARAM_KEY_MESSAGE_OID), MutualFundConstants.OP_KABUL_ONAY, mParam);
					mParam.setOpStat(MutualFundConstants.OP_KABUL_ONAY);
					
					EntityUtil.saveOrUpdateEntity(mmpe);
					mmpe.setOpType(MutualFundConstants.OP_TYPE_PASIF);
					mmpe.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(mmpe);
					

				}
				else if (spin.getAsString(PARAM_KEY_OP_STAT).equals(MutualFundConstants.OP_STAT_SILME)) {
					if (StringUtils.equals(mmpe.getOpStat(), MutualFundConstants.OP_STAT_SILME))
						throw new KSPException(ErrorConstants.YF72_errorCode);
					MfundMbrParams mParam = mmpe.getMfundParam();
					mParam.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(mParam);
					MutualFundUtil.create(mmpe.getIsinMicOid(), mmpe.getDaysForNotification(), mmpe.getMbrIdOid(), mmpe.getLatestNotTime(),
							spin.getAsString(PARAM_KEY_MESSAGE_OID), MutualFundConstants.OP_STAT_IPTAL_ONAY, mParam);
					
					mmpe.setOpType(MutualFundConstants.OP_TYPE_PASIF);
					mmpe.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(mmpe);
					
				}
				session.flush();
				if (spin.getAsString(PARAM_KEY_OP_STAT).equals(MutualFundConstants.OP_STAT_SILME)) {
					spin.put("ISLEM_TIPI", "İPTAL");
				}
				else {
					spin.put("ISLEM_TIPI", "ONAY");
				}
				spin.put("IHRACCI_UYE", spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, "FOUNDER").toString());

				MutualFundUtil.makeNotification(spin, String.valueOf(i + 1), ErrorConstants._0000_errorCode,
						KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * <b>Servis adi: </b>YF81_CANCEL_MUT_FUND <br>
	 * <b>Amac: </b>İptal servisi <br>
	 * <b>Spec: </b>YF81
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25428633 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.YF81_CANCEL_MUT_FUND)
	public SP cancelMutFund(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			// parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			// edilir. Hata kodu = "MY04”
			// Mesaj Kodu : KB Genel Parametrelerin bakımı, Üye Kodu :ISIN’ı
			// ihrac eden Üye, İşlev :Giriş/İptal
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, spin.getAsString(MutualFundConstants.LBL_SENDER_MEMBER),
					KSPConstants.YATIRIM_FONU, spin.getAsString("PURPOSE"));
			if (authBag.isEmpty())
				throw new KSPException(ErrorConstants.MY04_errorCode);
			
			MfundMbrParamEntry mmpe = session.get(MfundMbrParamEntry.class, spin.getAsString(MutualFundConstants.LBL_OBJID));
			if (spin.getAsString(PARAM_KEY_OP_STAT).equals(MutualFundConstants.OP_KABUL_GIRIS)) {
				if (!StringUtils.equals(mmpe.getOpStat(), MutualFundConstants.OP_KABUL_GIRIS))
					throw new KSPException(ErrorConstants.VK08_errorCode);
				MutualFundUtil.create(mmpe.getIsinMicOid(), mmpe.getDaysForNotification(), mmpe.getMbrIdOid(), mmpe.getLatestNotTime(),
						spin.getAsString(PARAM_KEY_MESSAGE_OID), MutualFundConstants.OP_GIRIS_IPTAL, null);
			}
			else {
				if (!StringUtils.equals(mmpe.getOpStat(), MutualFundConstants.OP_STAT_IPTAL_GIRIS))
					throw new KSPException(ErrorConstants.YF72_errorCode);
				MutualFundUtil.create(mmpe.getIsinMicOid(), mmpe.getDaysForNotification(), mmpe.getMbrIdOid(), mmpe.getLatestNotTime(),
						spin.getAsString(PARAM_KEY_MESSAGE_OID), MutualFundConstants.OP_SILME_IPTAL, null);
			}
			
			mmpe.setOpType(KSPConstants.PASSIVE);
			mmpe.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.saveOrUpdate(mmpe);
			session.flush();
			MutualFundUtil.makeNotification(spin, spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX), ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}