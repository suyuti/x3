package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ARACI_KURUM;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_ISLEM_TIPI;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_MESSAGE_OID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPParameterConstants.PARAM_KEY_PURPOSE;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OBJID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import org.hibernate.Session;
import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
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
import tr.com.mkk.ksp.core.executer.ServiceExecuter;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundConstants;
import tr.com.mkk.ksp.mutualfund.internal.MutualFundUtil;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParamEntry;
import tr.com.mkk.ksp.mutualfund.orm.MfundMbrParams;

/**
 * @author merden
 * @ex-author skilic
 */
@Component(name = MksComponent.MutualFund)
public class YF71 {
	
	private static final String IPTAL = "İPTAL";
	private static final String ONAY  = "ONAY";
	
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.MUTUALFUND_CONFIRM_MFUND_MBR_PRM)
	public SP confirmMfundMbrPrm(SP spIn) throws KSPException {
		SP spOut = new SP();
		try {
			Session session = HibernateUtil.getSession();

			String objid  = spIn.getAsStringNotFound(PARAM_KEY_OBJID);
			String msgOid = spIn.getAsStringNotFound(PARAM_KEY_MESSAGE_OID);

			MfundMbrParamEntry mEntry = session.get(MfundMbrParamEntry.class, objid);
			mEntry.setOpType(MutualFundConstants.OP_TYPE_PASIF);
			mEntry.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(mEntry);

			MfundMbrParamEntry mfundMbrPrmEntry = new MfundMbrParamEntry();
			mfundMbrPrmEntry.setIsinMicOid(mEntry.getIsinMicOid());
			mfundMbrPrmEntry.setMbrIdOid(mEntry.getMbrIdOid());
			mfundMbrPrmEntry.setDaysForNotification(mEntry.getDaysForNotification());
			mfundMbrPrmEntry.setLatestNotTime(mEntry.getLatestNotTime());
			mfundMbrPrmEntry.setOpStat(mEntry.getOpStat().equals(MutualFundConstants.OP_STAT_SILME) ? MutualFundConstants.OP_STAT_SILME_ONAY : MutualFundConstants.OP_STAT_ONAY);
			mfundMbrPrmEntry.setOpType(MutualFundConstants.OP_TYPE_AKTIF);
			mfundMbrPrmEntry.setMsgIdOid(msgOid);
			if (mEntry.getOpStat().equals(MutualFundConstants.OP_STAT_SILME))
				mfundMbrPrmEntry.setMfundParam(mEntry.getMfundParam());
			
			session.save(mfundMbrPrmEntry);

			if (mEntry.getOpStat().equals(MutualFundConstants.OP_STAT_SILME)) {
				MfundMbrParams mParam = mEntry.getMfundParam();

				// On durumundaki ilk entry kaydını pasif yapar
				Query<MfundMbrParamEntry> query = session.createQuery("select bh from MfundMbrParamEntry as bh where bh.mfundParam.objid = :objid and bh.opStat =:opStat ");
				query.setParameter(QUERY_PARAM_OBJID, mParam.getObjid());
				query.setParameter(QUERY_PARAM_OP_STAT, MutualFundConstants.OP_STAT_ONAY);
				MfundMbrParamEntry rootEntry;
				if (!query.list().isEmpty()) {
					rootEntry = query.list().get(0);
					rootEntry.setOpType(MutualFundConstants.OP_TYPE_PASIF);
					rootEntry.setRecordStatus(KSPConstants.STATUS_DELETED);
					session.update(rootEntry);
				}
				
				if (MutualFundConstants.OP_KABUL_ONAY_EKLEME.equals(mParam.getOpStat())) {
					mParam.setOpStat(MutualFundConstants.OP_STAT_SILME_IPTAL);
					session.update(mParam);
					session.flush();
				}
			}
			else {
				MfundMbrParams mParam = new MfundMbrParams();
				mParam.setDaysForNotification(mfundMbrPrmEntry.getDaysForNotification());
				mParam.setIsinMicOid(mfundMbrPrmEntry.getIsinMicOid());
				mParam.setLatestNotTime(mfundMbrPrmEntry.getLatestNotTime());
				mParam.setMbrIdOid(mfundMbrPrmEntry.getMbrIdOid());
				mParam.setOpStat(MutualFundConstants.OP_KABUL_ONAY_EKLEME);
				session.save(mParam);
				
				mfundMbrPrmEntry.setMfundParam(mParam);
				session.update(mfundMbrPrmEntry);
			}
			
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		
		return spOut;
	}

	/**
	 * <b>Servis adi: </b>PARAMETER_CONFIRM_MUT_FUND <br>
	 * <b>Amac: </b>Onay servisi <br>
	 * <b>Spec: </b>YF71 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=5734828 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PARAMETER_CONFIRM_MUT_FUND)
	public SP confirmMutFund(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			if (!spin.existsKey(MutualFundConstants.LBL_ORDER_INDEX)
			        || spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX).trim().equals(MutualFundConstants.BLANK)) {
				spin.put(MutualFundConstants.LBL_ORDER_INDEX, 1);
			}
			
			String exportMember = MutualFundUtil.getSecIsin(spin.getAsString(MutualFundConstants.LBL_ISIN)).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			if (exportMember == null)
				throw new KSPException(MutualFundConstants.IHRACCI_UYE_BULUNAMADI);
			
			String exportMbrId = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);

			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, exportMbrId, KSPConstants.YATIRIM_FONU, spin.getAsString(PARAM_KEY_PURPOSE));
			if (authBag.isEmpty())
				throw new KSPException(ErrorConstants.MY04_errorCode);
			 
			SP tmpSP;
			SP isFon = new SP();
			isFon.put(MutualFundConstants.LBL_ISIN, spin.getAsString(MutualFundConstants.LBL_ISIN));
			if (MutualFundUtil.isIsinFonDefined(isFon).getAsString(MutualFundConstants.LBL_EXIST).equals(MutualFundConstants.VAL_FALSE))
				throw new KSPException(ErrorConstants.H026_errorCode, "");

			String mbrIdOid = "";
			String latestNotTimeStr ="";
			SP confirmMfundMbrParamSP = new SP();
			for (int i = 0; i < spin.getSize(MutualFundConstants.LBL_MEMBERS_LC); i++) {

				String objid = spin.getAsString(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_OBJID);
				MfundMbrParamEntry mEntry = session.get(MfundMbrParamEntry.class, objid);

				if (spin.getAsString(PARAM_KEY_OP_STAT).equals(MutualFundConstants.OP_STAT_GIRIS)) {
					String memberId = MutualFundConstants.BLANK;
					if (spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC) != null)
						memberId = spin.getAsString(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC);
					
					tmpSP = MutualFundUtil.getMemberById(memberId);
					mbrIdOid = tmpSP.getAsString(MutualFundConstants.LBL_MBR_OID);
					latestNotTimeStr = spin.getAsString(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_REQ_LASTTIME);

					if (mbrIdOid.equals(MutualFundConstants.BLANK))
						throw new KSPException(ErrorConstants.U001_errorCode);
					
					// A/S Talep bildirim saati geçerli bir saat olmalıdır. Hata Kodu =”TM183”
					MKKDateTime latestNotTime = new MKKDateTime(latestNotTimeStr);
					MKKDateTime lastTime      = new MKKDateTime(KSPConstants.DEFAULT_INST_END_TIME);
					if (MKKDateTimeUtil.isBeforeTime(lastTime, latestNotTime))
						throw new KSPException(ErrorConstants.TM183_errorCode);

					if (isMbrParamEntryListEmpty(objid, MutualFundConstants.OP_STAT_GIRIS))
						throw new KSPException(ErrorConstants.VK08_errorCode);

					if (mEntry.getMfundParam() != null && mEntry.getMfundParam().getRecordStatus().equals(KSPConstants.ACTIVE))
						throw new KSPException(ErrorConstants.YF74_errorCode);
				}
				else if (spin.getAsString(PARAM_KEY_OP_STAT).equals(MutualFundConstants.OP_STAT_SILME)) {
					if (!(mEntry.getOpStat().equals(MutualFundConstants.OP_STAT_SILME)
					        && mEntry.getOpType().equals(MutualFundConstants.OP_TYPE_AKTIF)))
						throw new KSPException(ErrorConstants.YF72_errorCode);

					if (mEntry.getMfundParam() == null || !mEntry.getMfundParam().getRecordStatus().equals(KSPConstants.STATUS_ACTIVE))
						throw new KSPException(ErrorConstants.VK15_errorCode);
				}

				confirmMfundMbrParamSP.clear();
				confirmMfundMbrParamSP.setServiceName(MksServiceEnum.MUTUALFUND_CONFIRM_MFUND_MBR_PRM);
				confirmMfundMbrParamSP.put(PARAM_KEY_OBJID, objid);
				confirmMfundMbrParamSP.put(PARAM_KEY_MESSAGE_OID, spin.getAsString(PARAM_KEY_MESSAGE_OID));
				ServiceExecuter.execute(confirmMfundMbrParamSP);

				if (spin.getAsString(PARAM_KEY_OP_STAT).equals(MutualFundConstants.OP_STAT_SILME))
					spin.put(PARAM_KEY_ISLEM_TIPI, IPTAL);
				else
					spin.put(PARAM_KEY_ISLEM_TIPI, ONAY);
				
				spin.put(PARAM_KEY_ARACI_KURUM, spin.getAsString(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC));

				MutualFundUtil.makeNotification(spin, String.valueOf(i + 1), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();
	}

	/**
	 * <b>Servis adi: </b>PARAMETER_CANCEL_MUT_FUND <br>
	 * <b>Amac: </b>İptal servisi <br>
	 * <b>Spec: </b>YF71 https://confluence.mkk.com.tr/pages/viewpage.action?pageId=5734939 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@MksService(serviceName = MksServiceEnum.PARAMETER_CANCEL_MUT_FUND)
	public SP cancelMutFund(SP spin) throws KSPException {
		try {
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			String exportMember = MutualFundUtil.getSecIsin(spin.getAsString(MutualFundConstants.LBL_ISIN)).getAsString(MutualFundConstants.LBL_MBR_ID_OID);
			if (exportMember == null)
				throw new KSPException(MutualFundConstants.IHRACCI_UYE_BULUNAMADI);
			
			String exportMbrId = MutualFundUtil.getMemberByOid(exportMember).getAsString(MutualFundConstants.LBL_MBR_ID);
	
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, exportMbrId, KSPConstants.YATIRIM_FONU, spin.getAsString(PARAM_KEY_PURPOSE));
			if (authBag.isEmpty())
				throw new KSPException(ErrorConstants.MY04_errorCode);

			SP isFon = new SP();
			isFon.put(MutualFundConstants.LBL_ISIN, spin.getAsString(MutualFundConstants.LBL_ISIN));
			if (MutualFundUtil.isIsinFonDefined(isFon).getAsString(MutualFundConstants.LBL_EXIST).equals(MutualFundConstants.VAL_FALSE))
				throw new KSPException(ErrorConstants.H026_errorCode, "");

			String objid = spin.getAsString(MutualFundConstants.LBL_OBJID);
			if (isMbrParamEntryListEmpty(objid, spin.getAsString(PARAM_KEY_OP_STAT))) {
				if (spin.getAsString(PARAM_KEY_OP_STAT).equals(MutualFundConstants.OP_STAT_GIRIS))
					throw new KSPException(ErrorConstants.VK08_errorCode);
				else
					throw new KSPException(ErrorConstants.YF72_errorCode);
			}

			cancel(spin.getAsString(MutualFundConstants.LBL_OBJID), spin.getAsString(PARAM_KEY_MESSAGE_OID));
			MutualFundUtil.makeNotification(spin, spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
		
		return new SP();
	}

	private static final void cancel(String mfundPrmEntryOid, String msgOid) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();
			
			MfundMbrParamEntry mEntry = session.get(MfundMbrParamEntry.class, mfundPrmEntryOid);
			mEntry.setOpType(MutualFundConstants.OP_TYPE_PASIF);
			mEntry.setRecordStatus(KSPConstants.STATUS_DELETED);
			session.update(mEntry);

			MfundMbrParamEntry mfundMbrPrmEntry = new MfundMbrParamEntry();
			mfundMbrPrmEntry.setIsinMicOid(mEntry.getIsinMicOid());
			mfundMbrPrmEntry.setMbrIdOid(mEntry.getMbrIdOid());
			mfundMbrPrmEntry.setDaysForNotification(mEntry.getDaysForNotification());
			mfundMbrPrmEntry.setLatestNotTime(mEntry.getLatestNotTime());
			mfundMbrPrmEntry.setOpStat(MutualFundConstants.OP_STAT_IPTAL);
			mfundMbrPrmEntry.setOpType(MutualFundConstants.OP_TYPE_AKTIF);
			mfundMbrPrmEntry.setMsgIdOid(msgOid);
			if (mEntry.getOpStat().equals(MutualFundConstants.OP_STAT_SILME))
				mfundMbrPrmEntry.setMfundParam(mEntry.getMfundParam());
			
			session.save(mfundMbrPrmEntry);
			session.flush();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		} 
	}
	
	private static boolean isMbrParamEntryListEmpty(String objid, String opStat) throws KSPException {
		try {
			Session session = HibernateUtil.getSession();

			Query<?> query = session.createQuery("select mf from MfundMbrParamEntry mf where mf.objid=:objid and mf.opStat=:opStat and mf.opType=:opType ");
			query.setParameter(QUERY_PARAM_OBJID, objid);
			query.setParameter(QUERY_PARAM_OP_STAT, opStat);
			query.setParameter(QUERY_PARAM_OP_TYPE, MutualFundConstants.OP_TYPE_AKTIF);
			return query.list().isEmpty();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return false;
	}
}