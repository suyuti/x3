package tr.com.mkk.ksp.mutualfund;

import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_ISIN_MIC_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_MBR_ID_OID;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_STAT;
import static tr.com.mkk.ksp.common.intface.KSPQueryParameterConstants.QUERY_PARAM_OP_TYPE;

import java.util.ArrayList;
import java.util.List;

import org.apache.commons.lang3.StringUtils;
import org.hibernate.Session;
import org.hibernate.query.Query;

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
import tr.com.mkk.ksp.securities.orm.Isin;

/**
 * @author merden
 */
@Component(name = MksComponent.MutualFund)
public class YF80 {

	/**
	 * <b>Servis adi: </b>YF80_OPEN_MUT_FUND <br>
	 * <b>Amac: </b>Giriş servisi <br>
	 * <b>Spec: </b>YF80
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25428633 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF80_OPEN_MUT_FUND)
	public SP openMutFund(SP spin) throws KSPException {
		
		try {
			Session session = HibernateUtil.getSession();
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			if (!spin.existsKey(MutualFundConstants.LBL_ORDER_INDEX)
					|| spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX).trim().equals(MutualFundConstants.BLANK))
				spin.put(MutualFundConstants.LBL_ORDER_INDEX, 1);
			
			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol edilir.
			// Hata kodu = "MY04”
			// Mesaj Kodu : KB Genel Parametrelerin bakımı, Üye Kodu :ISIN’ı ihrac eden Üye, İşlev :Giriş/İptal
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, spin.getAsString("SENDER_MEMBER"), KSPConstants.YATIRIM_FONU,
					spin.getAsString("PURPOSE"));
			if (authBag.isEmpty()) 
				throw new KSPException(ErrorConstants.MY04_errorCode);
			
			Query<Isin> queryIsin = session.createQuery("select isn from Isin isn where isn.isin=:isin");
			queryIsin.setParameter("isin", spin.getAsString("ISIN"));
			List<Isin> isn = queryIsin.list();
			Isin isin =  isn.get(0);
			
			for (int i = 0; i < spin.getSize(MutualFundConstants.LBL_MEMBERS_LC); i++) {
				String memberId = MutualFundConstants.BLANK;
				if (spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC) != null) 
					memberId = spin.get(MutualFundConstants.LBL_MEMBERS_LC, i, MutualFundConstants.LBL_MEMBERCODE_LC).toString();
				
				SP tmpSP = MutualFundUtil.getMemberById(memberId);
				String mbrIdOid = tmpSP.get(MutualFundConstants.LBL_MBR_OID).toString();

				if (mbrIdOid.equals(MutualFundConstants.BLANK)) 
					throw new KSPException(ErrorConstants.U001_errorCode);
				
				if (MutualFundUtil.isMfundMbrParamEntryListNotEmpty(isin.getIsinsMics().getObjid(), mbrIdOid, MutualFundConstants.OP_KABUL_GIRIS))
					throw new KSPException(ErrorConstants.YF71_errorCode);		

				MfundMbrParams mmp = null;
				if (getMfundMbrParam(spin, i).isEmpty())
					throw new KSPException(ErrorConstants.YF73_errorCode);
				else
					mmp = getMfundMbrParam(spin, i).get(0);

				if (MutualFundUtil.isMfundMbrParamsListNotEmpty(mmp.getIsinMicOid(), mmp.getMbrIdOid(), MutualFundConstants.OP_KABUL_ONAY))
					throw new KSPException(ErrorConstants.YF74_errorCode);
				
				MutualFundUtil.create(mmp.getIsinMicOid(), mmp.getDaysForNotification(), mmp.getMbrIdOid(), mmp.getLatestNotTime(),
						spin.getAsString("MESSAGE_OID"), MutualFundConstants.OP_KABUL_GIRIS, mmp);

				MfundMbrParamEntry rootEntry = null;
				if (!getMfundMbrParamEntryList(mmp.getIsinMicOid(), MutualFundConstants.OP_STAT_ONAY).isEmpty()) {
					rootEntry = getMfundMbrParamEntryList(mmp.getIsinMicOid(), MutualFundConstants.OP_STAT_ONAY).get(0);
					rootEntry.setOpType(MutualFundConstants.OP_TYPE_PASIF);
					rootEntry.setRecordStatus(KSPConstants.STATUS_DELETED);
					EntityUtil.saveOrUpdateEntity(rootEntry);					
				}

			}
			session.flush();
			MutualFundUtil.makeNotification(spin, "1", ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}
	
	@SuppressWarnings("unchecked")
	private static List<MfundMbrParamEntry> getMfundMbrParamEntryList(String isinMicOid, String opStatValue) throws KSPException {
		
		List<MfundMbrParamEntry> list = new ArrayList<>();
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("select mfp ");
			queryBuilder.append("  from MfundMbrParamEntry mfp ");
			queryBuilder.append(" where mfp.isinMicOid=:isinMicOid ");
			queryBuilder.append("   and mfp.opStat=:opStat ");

			Query<MfundMbrParamEntry> query = session.createQuery(queryBuilder.toString());
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, isinMicOid);
			query.setParameter(QUERY_PARAM_OP_STAT, opStatValue);
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}
	
	@SuppressWarnings("unchecked")
	private static List<MfundMbrParams> getMfundMbrParam(SP spin, int index) throws KSPException {
		
		List<MfundMbrParams> list = new ArrayList<>();
		try {
			Session session = HibernateUtil.getSession();
			StringBuilder queryBuilder = new StringBuilder();
			queryBuilder.append("  select mp ");
			queryBuilder.append("    from MfundMbrParams mp ");
			queryBuilder.append("   where mp.objid=:objid ");

			Query<MfundMbrParams> query = session.createQuery(queryBuilder.toString());
			query.setParameter("objid", spin.getAsString(MutualFundConstants.LBL_MEMBERS_LC, index, "OBJID"));
			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return list;
	}

	/**
	 * <b>Servis adi: </b>YF80_DELETE_MUT_FUND <br>
	 * <b>Amac: </b>Silme servisi <br>
	 * <b>Spec: </b>YF80
	 * https://confluence.mkk.com.tr/pages/viewpage.action?pageId=25428633 <br>
	 * <b>Input: </b> <br>
	 * <b>Output:</b>
	 * </ul>
	 * 
	 * @param spin ...
	 * @return ...
	 * @throws KSPException
	 */
	@SuppressWarnings("unchecked")
	@MksService(serviceName = MksServiceEnum.YF80_DELETE_MUT_FUND)
	public SP deleteMutFund(SP spin) throws KSPException {

		try {
			Session session = HibernateUtil.getSession();
			String userCode = spin.getAsString(MutualFundConstants.LBL_SENDER);
			// Mesaj gönderen kullanıcının yetkisi mesaj bazında aşağıdaki parametreler ile KULLANICI MESAJ YETKİ listesinden kontrol
			// edilir. Hata kodu = "MY04” Mesaj Kodu : KB Genel Parametrelerin bakımı, Üye Kodu :ISIN’ı
			// ihrac eden Üye, İşlev :Giriş/İptal
			SP authBag = MutualFundUtil.call_ACCESS_CONTROL_ASK_FOR_PRIVILAGE(userCode, spin.getAsString("SENDER_MEMBER"), KSPConstants.YATIRIM_FONU, spin.getAsString("PURPOSE"));
			if (authBag.isEmpty()) 
				throw new KSPException(ErrorConstants.MY04_errorCode, "Mesajı gönderen kullanıcının, mesaj bazında yetkisi olmalıdır.");
			
			String memberId = spin.get(MutualFundConstants.LBL_MEMBERCODE_LC).toString();
			SP tmpSP = MutualFundUtil.getMemberById(memberId);
			String mbrIdOid = tmpSP.get(MutualFundConstants.LBL_MBR_OID).toString();
			if (mbrIdOid.equals(MutualFundConstants.BLANK))
				throw new KSPException(ErrorConstants.U001_errorCode, "A/S yetkili Üye Kodu tanımlı olmalıdır.");
			
			MfundMbrParams mmp = session.get(MfundMbrParams.class, spin.getAsString(MutualFundConstants.LBL_OBJID));

			if (!StringUtils.equals(mmp.getOpStat(), MutualFundConstants.OP_KABUL_ONAY))
				throw new KSPException(ErrorConstants.VK15_errorCode);
			
			Query<MfundMbrParamEntry> query = session.createQuery("select mmp from MfundMbrParamEntry mmp where mmp.opStat=:opStat and mmp.opType=:opType and mmp.isinMicOid =:isinMicOid and mmp.mbrIdOid=:mbrIdOid ");
			query.setParameter(QUERY_PARAM_OP_STAT, MutualFundConstants.OP_STAT_IPTAL_GIRIS);
			query.setParameter(QUERY_PARAM_OP_TYPE, MutualFundConstants.OP_TYPE_AKTIF);
			query.setParameter(QUERY_PARAM_ISIN_MIC_OID, mmp.getIsinMicOid());
			query.setParameter(QUERY_PARAM_MBR_ID_OID, mbrIdOid);
			if (!query.list().isEmpty())
				throw new KSPException(ErrorConstants.YF75_errorCode, "ISIN kodu ve A/S yetkili üyesi aynı olan silme girş durumunda kayıt olmamalıdır.");

			MutualFundUtil.create(mmp.getIsinMicOid(), mmp.getDaysForNotification(), mmp.getMbrIdOid(), mmp.getLatestNotTime(),	spin.getAsString("MESSAGE_OID"), MutualFundConstants.OP_STAT_IPTAL_GIRIS, mmp);
			session.flush();
			MutualFundUtil.makeNotification(spin, spin.getAsString(MutualFundConstants.LBL_ORDER_INDEX), ErrorConstants._0000_errorCode, KSPConstants.NOTIFY_SUCCESS_MESSAGE);

			Query<MfundMbrParamEntry> queryEntry = session.createQuery("select mfp from MfundMbrParamEntry mfp where  mfp.opStat =:opStat and mfp.isinMicOid=:isinMicOid ");
			queryEntry.setParameter(QUERY_PARAM_OP_STAT, MutualFundConstants.OP_STAT_SILME_ONAY);
			queryEntry.setParameter(QUERY_PARAM_ISIN_MIC_OID, mmp.getIsinMicOid());
			List<MfundMbrParamEntry> listEntry = queryEntry.list();
			MfundMbrParamEntry rootEntry = null;
			if (!listEntry.isEmpty()) {
				rootEntry = queryEntry.list().get(0);
				rootEntry.setOpType(MutualFundConstants.OP_TYPE_PASIF);
				rootEntry.setRecordStatus(KSPConstants.STATUS_DELETED);
				session.update(rootEntry);
				session.flush();
			}

		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}
		return new SP();
	}

}