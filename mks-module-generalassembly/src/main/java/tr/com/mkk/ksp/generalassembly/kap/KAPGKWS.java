package tr.com.mkk.ksp.generalassembly.kap;

import java.util.List;

import org.hibernate.query.Query;

import tr.com.mkk.dao.util.HibernateUtil;
import tr.com.mkk.ksp.common.base.KSPException;
import tr.com.mkk.ksp.common.base.SP;
import tr.com.mkk.ksp.common.intface.ErrorConstants;
import tr.com.mkk.ksp.common.intface.KSPConstants;
import tr.com.mkk.ksp.core.annotations.MksService;
import tr.com.mkk.ksp.core.annotations.Component;
import tr.com.mkk.ksp.core.cache.CacheHelper;
import tr.com.mkk.ksp.core.cache.CacheUtil;
import tr.com.mkk.ksp.core.constants.MksComponent;
import tr.com.mkk.ksp.core.constants.MksServiceEnum;
import tr.com.mkk.ksp.core.handler.ExceptionHandler;
import tr.com.mkk.ksp.generalassembly.internal.GKUtil;
import tr.com.mkk.ksp.generalassembly.orm.GkInfo;
import tr.com.mkk.ksp.member.orm.Member;

@Component(name = MksComponent.GeneralAssembly)
public class KAPGKWS {

	@MksService(serviceName = MksServiceEnum.KAP4_GK_WS_HANDLER)
	public SP dispatcher(SP spIn) throws KSPException {
		try {
			String isinListKey = "GK_ISIN_LIST";
			if ("IM".equals(spIn.getAsString("GEN_ASSL_TYPE")))
				isinListKey = "UNDERLYING_ISIN_LIST";

			// Check member has permission
			if (spIn.getSize(isinListKey) > 0)
				checkMemberPermission(spIn.get(isinListKey, 0, KSPConstants.KAP_GENERAL_FIELD_ISIN).toString());
			else
				throw new KSPException(ErrorConstants.GK044_errorCode, "İşlem yapılacak isin bilgisi bulunamadı.");

			String kapEventId = spIn.getAsString(KSPConstants.KAP_GENERAL_FIELD_EVENT_ID);

			cancelGKInfos(spIn, kapEventId);

			if (!spIn.get(KSPConstants.KAP_IS_CANCEL_PROCESS).toBoolean()) {

				// Insert new gkInfos..
				if (spIn.getSize(isinListKey) > 0) {
					for (int i = 0; i < spIn.getSize(isinListKey); i++) {
						spIn.put(KSPConstants.KAP_GENERAL_FIELD_ISIN, spIn.get(isinListKey, i, KSPConstants.KAP_GENERAL_FIELD_ISIN));
						KAPGKAddProcessWS.addProcess(KAPGKMapper.mapForAddSP(spIn));
					}
				}
			}
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return new SP();

	}

	@SuppressWarnings("unchecked")
	private static List<GkInfo> getGKInfoListByEventId(String kapEventId) throws KSPException {
		try {
			Query<GkInfo> query = HibernateUtil.getSession().createQuery("select gkInfo from GkInfo as gkInfo where gkInfo.kapEventId = :kapEventId and gkInfo.status = :status");
			query.setParameter("kapEventId", kapEventId);
			query.setParameter("status", KSPConstants.ONAY);

			return query.list();
		}
		catch (Exception e) {
			ExceptionHandler.throwException(e);
		}

		return null;
	}

	private static void checkMemberPermission(String isin) throws KSPException {
		SP spIsin = GKUtil.getIsin(isin, "");
		Member issuerMember = CacheHelper.getCacheByOid(spIsin.getAsString("MBR_ID_OID"), Member.class);

		String issuerMbrID = issuerMember.getMbrId();

		String[] memberList = CacheUtil.getGeneralParamValue("GK10_MEMBER_LIST", "").split(",");
		boolean memberExists = false;
		for (int i = 0; i < memberList.length; i++) {
			if (issuerMbrID.equals(memberList[i].trim())) {
				memberExists = true;
				break;
			}
		}

		if (!memberExists)
			throw new KSPException(ErrorConstants.GK043_errorCode, "Bu ekran işlem yapmanıza kapalıdır.");
	}

	private static void cancelGKInfos(SP spIn, String kapEventId) throws KSPException {
		// Cancel current records...
		List<GkInfo> gkList = getGKInfoListByEventId(kapEventId);
		if (gkList != null && gkList.size() > 0) {
			for (GkInfo gkInfo : gkList)
				KAPGKCancelProcessWS.cancelProcess(KAPGKMapper.mapForCancelSP(spIn, gkInfo));
		}
	}
}