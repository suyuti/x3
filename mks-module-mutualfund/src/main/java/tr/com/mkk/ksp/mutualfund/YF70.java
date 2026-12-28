package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import java.math.BigDecimal;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.EntityUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.date.MKKDateTime;
import tr.com.mkk.ksp.common.date.MKKDateTimeUtil;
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
public class YF70 {
	
	private static final void create(String isinMicOid, BigDecimal daysForNotif, String mbrIdOid, String latestNotTime, String msgOid,
			MfundMbrParams mfundParams) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			MfundMbrParamEntry mfundMbrPrmEntry = new MfundMbrParamEntry();
			mfundMbrPrmEntry.setIsinMicOid(isinMicOid);
			mfundMbrPrmEntry.setMbrIdOid(mbrIdOid);
			mfundMbrPrmEntry.setDaysForNotification(daysForNotif);
			mfundMbrPrmEntry.setLatestNotTime(latestNotTime);
			mfundMbrPrmEntry.setOpStat(MutualFundConstants.OP_STAT_GIRIS);
			mfundMbrPrmEntry.setOpType(MutualFundConstants.OP_TYPE_AKTIF);
			mfundMbrPrmEntry.setMsgIdOid(msgOid);
			mfundMbrPrmEntry.setMfundParam(mfundParams);
			EntityUtil.saveOrUpdateEntity(mfundMbrPrmEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
	}

	/**
	 * <b>Servis adi: </b>PARAMETER_OPEN_MUT_FUND <br>
	 * <b>Amac: </b>Yeni kayıt <br>
	 * <b>Spec: </b>YF70
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=5734828 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.PARAMETER_OPEN_MUT_FUND)
	public SP openMutFund(SP spin) throws KSPException {
		Session session = null;

		try {
			session = HibernateUtil.getSession();
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			if (!spin.existsKey(MutualFundConstants.LBL_ORDER_INDEX)
					|| spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX).trim().equals(MutualFundConstants.BLANK)) {
				spin.put(MutualFundConstants.LBL_ORDER_INDEX, 1);
			}
			String exportMember = MutualFundUtil.getSecIsin(spin.get(MutualFundConstants.LBL_ISIN).toString()).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			if (exportMember == null) {
				throw new KSPException(MutualFundConstants.IHRACCI_UYE_BULUNAMADI);
			}
			String exportMbrId = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);
			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			// parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			// edilir. Hata kodu = "MY04”
			// Mesaj Kodu : KB Genel Parametrelerin bakımı, Üye Kodu :ISIN’ı
			// ihrac eden Üye, İşlev :Giriş/İptal
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, exportMbrId, KSPConstants.YATIRIM_FONU, spin.getAsString(PARAM_KEY_PURPOSE));
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode);
			}
			String isin = spin.get(MutualFundConstants.LBL_ISIN).toString();
			String mic = spin.get(MutualFundConstants.LBL_MIC).toString();
			SP tmpSP = MutualFundUtil.getSecurityByIsinMic(isin, mic);
			String isinMicOid = tmpSP.get(MutualFundConstants.LBL_ISIN_MIC_OID).toString();
			SP isFon = new SP();
			isFon.put(MutualFundConstants.LBL_ISIN, spin.get(MutualFundConstants.LBL_ISIN).toString());
			if (MutualFundUtil.isIsinFonDefined(isFon).getAsString(MutualFundConstants.LBL_EXIST).equals(MutualFundConstants.VAL_FALSE)) {
				throw new KSPException(ErrorConstants.H026_errorCode, "");
			}

			String mbrIdOid ="";
			String latestNotTimeStr = "";
			for (int i = 0; i < spin.getSize(MutualFundConstants.LBL_MEMBERS_LC); i++) {
				String memberId = MutualFundConstants.BLANK;
				if (spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC) != null) {
					memberId = spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC).toString();
				}
				tmpSP = MutualFundUtil.getMemberById(memberId);
				mbrIdOid = tmpSP.get(MutualFundConstants.LBL_MBR_OID).toString();
				latestNotTimeStr = spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_REQ_LASTTIME).toString();

				if (mbrIdOid.equals(MutualFundConstants.BLANK)) {
					throw new KSPException(ErrorConstants.U001_errorCode);
				}
				// A/S Talep bildirim saati geçerli bir saat olmalıdır. Hata Kodu =”TM183”
				MKKDateTime latestNotTime = new MKKDateTime(latestNotTimeStr);
				MKKDateTime lastTime = new MKKDateTime(KSPConstants.DEFAULT_INST_END_TIME);
				if (MKKDateTimeUtil.isBeforeTime(lastTime, latestNotTime)) {
					throw new KSPException(ErrorConstants.TM183_errorCode);
				}

				if (isMfundMbrParamEntryListNotEmpty(isinMicOid, mbrIdOid)) {
					throw new KSPException(ErrorConstants.YF71_errorCode);
				}
				if (isMfundMbrParamsListNotEmpty(isinMicOid, mbrIdOid)) {
					throw new KSPException(ErrorConstants.YF74_errorCode);
				}

				String daysForNotif = spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_DAYS_FOR_NOTIFICATION).toString();
				create(isinMicOid, new BigDecimal(daysForNotif), mbrIdOid, latestNotTime.toString(), spin.getAsString(PARAM_KEY_MESSAGE_OID), null);
			}
			MutualFundUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		return new SP();
	}
	
	private static boolean isMfundMbrParamsListNotEmpty(String isinMicOid, String mbrIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mp ");
			queryBuilder.append("  from MfundMbrParams mp ");
			queryBuilder.append(" where mp.isinMicOid=:isinMicOid ");
			queryBuilder.append("   and mp.mbrIdOid=:mbrIdOid ");
			queryBuilder.append("   and mp.opStat!=:opStat  ");
			
			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_OP_STAT, MutualFundConstants.OP_STAT_SILME_IPTAL);
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return false;
	}

	private static boolean isMfundMbrParamEntryListNotEmpty(String isinMicOid, String mbrIdOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mf ");
			queryBuilder.append("  from MfundMbrParamEntry mf ");
			queryBuilder.append(" where mf.isinMicOid=:isinMicOid ");
			queryBuilder.append("   and mf.mbrIdOid=:mbrIdOid ");
			queryBuilder.append("   and mf.opStat=:opStat ");
			queryBuilder.append("   and mf.opType=:opType ");

			Query<?> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			query.setParameter(QUERY_PARAM_OP_STAT, MutualFundConstants.OP_STAT_GIRIS);
			query.setParameter(QUERY_PARAM_OP_TYPE, MutualFundConstants.OP_TYPE_AKTIF);
			return !query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}

	/**
	 * <b>Servis adi: </b>PARAMETER_DELETE_MUT_FUND <br>
	 * <b>Amac: </b>Silme <br>
	 * <b>Spec: </b>YF70
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=5734828 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.PARAMETER_DELETE_MUT_FUND)
	public SP deleteMutFund(SP spin) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String exportMember = MutualFundUtil.getSecIsin(spin.get(MutualFundConstants.LBL_ISIN).toString()).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			if (exportMember == null) {
				throw new KSPException(MutualFundConstants.IHRACCI_UYE_BULUNAMADI);
			}
			String exportMbrId = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);
			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki
			// parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			// edilir. Hata kodu = "MY04”
			// Mesaj Kodu : KB Genel Parametrelerin bakımı, Üye Kodu :ISIN’ı
			// ihrac eden Üye, İşlev :Giriş/İptal
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, exportMbrId, KSPConstants.YATIRIM_FONU,
					spin.getAsString(PARAM_KEY_PURPOSE));
			if (authBag.isEmpty()) {
				throw new KSPException(ErrorConstants.MY04_errorCode);
			}

			MfundMbrParams mfundMbrPrm = session.get(MfundMbrParams.class, spin.getAsString(MutualFundConstants.LBL_OBJID));
			if (mfundMbrPrm == null || !mfundMbrPrm.getRecordStatus().equals(KSPConstants.STATUS_ACTIVE))
				throw new KSPException(ErrorConstants.VK15_errorCode);

			Query<MfundMbrParamEntry> query = session.createQuery("select mf from MfundMbrParamEntry mf where mf.isinMicOid=:isinMicOid and mf.mbrIdOid=:mbrIdOid and mf.opStat=:opStat and mf.opType=:opType ");
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, mfundMbrPrm.getIsinMicOid());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mfundMbrPrm.getMbrIdOid());
			query.setParameter(QUERY_PARAM_OP_STAT, MutualFundConstants.OP_STAT_SILME);
			query.setParameter(QUERY_PARAM_OP_TYPE, MutualFundConstants.OP_TYPE_AKTIF);
			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.YF75_errorCode);
			delete(spin.getAsString(MutualFundConstants.LBL_OBJID), spin.getAsString(PARAM_KEY_MESSAGE_OID));
			MutualFundUtil.makeNotification(spin, spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX), ErrorConstants._0000_errorCode,
					KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

	/**
	 * @throws Exception
	 */
	@SuppressWarnings("unchecked")
	private static final void delete(String mfundPrmOid, String msgOid) throws KSPException {
		Session session = null;
		try {
			session = HibernateUtil.getSession();

			MfundMbrParams mfundMbrPrm = session.get(MfundMbrParams.class, mfundPrmOid);

			Query<MfundMbrParamEntry> query = session.createQuery("select re from MfundMbrParamEntry as re where re.mfundParam.objid=:objid and re.opType=:opType ");
			query.setParameter(QUERY_PARAM_OBJID, mfundPrmOid);
			query.setParameter(QUERY_PARAM_OP_TYPE, MutualFundConstants.OP_TYPE_AKTIF);

			MfundMbrParamEntry mOldEntry = query.list().get(0);

			MfundMbrParamEntry mNewEntry = new MfundMbrParamEntry();
			mNewEntry.setDaysForNotification(mOldEntry.getDaysForNotification());
			mNewEntry.setIsinMicOid(mOldEntry.getIsinMicOid());
			mNewEntry.setLatestNotTime(mOldEntry.getLatestNotTime());
			mNewEntry.setMbrIdOid(mOldEntry.getMbrIdOid());
			mNewEntry.setMfundParam(mfundMbrPrm);
			mNewEntry.setMsgIdOid(msgOid);
			mNewEntry.setOpStat(MutualFundConstants.OP_STAT_SILME);
			mNewEntry.setOpType(MutualFundConstants.OP_TYPE_AKTIF);
			session.save(mNewEntry);

			session.flush();

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
	}
}